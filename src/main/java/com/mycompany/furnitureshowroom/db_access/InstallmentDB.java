
package com.mycompany.furnitureshowroom.db_access;

import com.mycompany.furnitureshowroom.classes.InstallmentClass;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;

import java.math.BigDecimal;
import java.math.RoundingMode;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

import java.time.LocalDate;

import java.util.ArrayList;


public class InstallmentDB {

    // =========================================
    // INSERT INSTALLMENT
    // =========================================

    // Standalone insertion method.
    public int insertInstallment(InstallmentClass installment) {

        try (Connection con = JDBConnection.getConnection()) {

            return insertInstallment(con, installment);

        } catch (Exception e) {

            e.printStackTrace();
            return -1;
        }
    }


    // Transaction-aware insertion method.
    public int insertInstallment(
            Connection con,
            InstallmentClass installment) throws SQLException {

        if (installment.getFinalDateDue() == null) {

            throw new SQLException(
                    "Final due date cannot be null."
            );
        }

        String qry =
                "INSERT INTO INSTALLMENT "
                + "(total_installments, down_payment, "
                + "installment_status, final_date_due, order_id) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(
                qry,
                Statement.RETURN_GENERATED_KEYS
        )) {

            ps.setInt(1, installment.getTotalInstallments());
            ps.setInt(2, installment.getDownPayment());
            ps.setString(3, installment.getInstallmentStatus());

            ps.setDate(
                    4,
                    java.sql.Date.valueOf(
                            installment.getFinalDateDue()
                    )
            );

            ps.setInt(5, installment.getOrderId());

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected != 1) {

                throw new SQLException(
                        "Failed to insert installment."
                );
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {

                    int installmentId = rs.getInt(1);

                    installment.setInstallmentId(
                            installmentId
                    );

                    return installmentId;
                }
            }

            throw new SQLException(
                    "Failed to retrieve generated installment ID."
            );
        }
    }


    // =========================================
    // GET INSTALLMENT PLANS
    // =========================================

    // Retrieves installment plans with customer information.
    // Supports status filtering and searching.
    // Calculates monthly payment without storing it in the database.

    public ArrayList<Object[]> getInstallmentRows(
            String statusFilter,
            String searchText) throws SQLException {

        ArrayList<Object[]> rows = new ArrayList<>();

        StringBuilder qry = new StringBuilder(

                "SELECT "
                + "i.installment_id, "
                + "i.order_id, "

                + "CONCAT_WS(' ', "
                + "c.customer_first_name, "
                + "c.customer_middle_name, "
                + "c.customer_last_name) AS customer_name, "

                + "i.total_installments, "
                + "i.down_payment, "
                + "i.final_date_due, "
                + "i.installment_status, "

                + "COALESCE(( "
                + "SELECT SUM(od.ordered_quantity * inv.inventory_selling_price) "
                + "FROM ORDER_DETAILS od "
                + "JOIN INVENTORY inv "
                + "ON inv.furniture_id = od.furniture_id "
                + "AND inv.warehouse_id = od.warehouse_id "
                + "AND inv.inventory_color = od.ordered_color "
                + "AND inv.inventory_size = od.ordered_size "
                + "WHERE od.order_id = o.order_id "
                + "), 0) AS subtotal, "

                + "COALESCE(o.discount_rate, 0) AS discount_rate, "

                + "o.order_receiving_type "

                + "FROM INSTALLMENT i "
                + "JOIN ORDERS o ON o.order_id = i.order_id "
                + "JOIN CUSTOMER c ON c.customer_id = o.customer_id "

                + "WHERE 1 = 1 "
        );

        // Status filter.
        if (statusFilter != null) {

            qry.append(
                    "AND i.installment_status = ? "
            );
        }

        // Search by installment ID or customer name.
        if (searchText != null
                && !searchText.trim().isEmpty()) {

            qry.append(
                    "AND (CAST(i.installment_id AS VARCHAR) ILIKE ? "
                    + "OR CONCAT_WS(' ', "
                    + "c.customer_first_name, "
                    + "c.customer_middle_name, "
                    + "c.customer_last_name) ILIKE ?) "
            );
        }

        // Nearest due date first.
        qry.append(
                "ORDER BY i.final_date_due ASC, i.installment_id ASC"
        );

        try (Connection con = JDBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(qry.toString())) {

            int parameter = 1;

            if (statusFilter != null) {

                ps.setString(
                        parameter++,
                        statusFilter
                );
            }

            if (searchText != null
                    && !searchText.trim().isEmpty()) {

                String search =
                        "%" + searchText.trim() + "%";

                ps.setString(parameter++, search);
                ps.setString(parameter, search);
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    int installmentId =
                            rs.getInt("installment_id");

                    int orderId =
                            rs.getInt("order_id");

                    String customer =
                            rs.getString("customer_name");

                    int months =
                            rs.getInt("total_installments");

                    int downPayment =
                            rs.getInt("down_payment");

                    BigDecimal subtotal =
                            rs.getBigDecimal("subtotal");

                    BigDecimal discountRate =
                            rs.getBigDecimal("discount_rate");

                    // Calculate order total after discount.
                    BigDecimal total = subtotal.multiply(
                            BigDecimal.ONE.subtract(discountRate)
                    ).setScale(2, RoundingMode.HALF_UP);

                    // Add delivery fee when applicable.
                    if ("Delivery".equalsIgnoreCase(
                            rs.getString("order_receiving_type"))) {

                        total = total.add(
                                new BigDecimal("150.00")
                        );
                    }

                    // Amount remaining after down payment.
                    BigDecimal remaining = total.subtract(
                            BigDecimal.valueOf(downPayment)
                    );

                    String monthly = "—";

                    // Calculate estimated monthly payment.
                    if (months > 0
                            && remaining.signum() >= 0) {

                        BigDecimal monthlyAmount =
                                remaining.divide(
                                        BigDecimal.valueOf(months),
                                        2,
                                        RoundingMode.HALF_UP
                                );

                        monthly = "₪" + monthlyAmount;
                    }

                    java.sql.Date dueDate =
                            rs.getDate("final_date_due");

                    // Add retrieved data to the table row.
                    rows.add(new Object[]{

                        installmentId,
                        orderId,
                        customer,
                        months,
                        downPayment,
                        monthly,

                        dueDate == null
                                ? ""
                                : dueDate.toLocalDate(),

                        rs.getString("installment_status")
                    });
                }
            }

        } catch (Exception ex) {

            throw new SQLException(
                    "Could not retrieve installment plans.",
                    ex
            );
        }

        return rows;
    }


    // =========================================
    // UPDATE INSTALLMENT
    // =========================================

    // Updates plan details.
    // The total installments cannot be less than
    // the number of payments already recorded.

    public boolean updateInstallment(
            int installmentId,
            int totalInstallments,
            int downPayment,
            LocalDate finalDateDue) {

        if (totalInstallments <= 0
                || downPayment < 0
                || finalDateDue == null) {

            return false;
        }

        String qry =
                "UPDATE INSTALLMENT i "
                + "SET total_installments = ?, "
                + "down_payment = ?, "
                + "final_date_due = ? "
                + "WHERE i.installment_id = ? "
                + "AND ? >= ( "
                + "SELECT COUNT(*) "
                + "FROM INSTALLMENT_PAYMENT p "
                + "WHERE p.installment_id = i.installment_id "
                + ")";

        try (Connection con = JDBConnection.getConnection()) {

            boolean oldAutoCommit = con.getAutoCommit();

            con.setAutoCommit(false);

            try {

                int rowsAffected;

                try (PreparedStatement ps =
                             con.prepareStatement(qry)) {

                    ps.setInt(1, totalInstallments);
                    ps.setInt(2, downPayment);

                    ps.setDate(
                            3,
                            java.sql.Date.valueOf(finalDateDue)
                    );

                    ps.setInt(4, installmentId);
                    ps.setInt(5, totalInstallments);

                    rowsAffected = ps.executeUpdate();
                }

                if (rowsAffected != 1) {

                    con.rollback();
                    return false;
                }

                // Recalculate the plan status in the same transaction.
                refreshInstallmentStatuses(con);

                con.commit();

                return true;

            } catch (Exception ex) {

                con.rollback();
                throw ex;

            } finally {

                con.setAutoCommit(oldAutoCommit);
            }

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    // =========================================
    // DELETE INSTALLMENT
    // =========================================

    // A plan can only be deleted if it has no recorded payments.

    public boolean deleteInstallment(int installmentId) {

        String qry =
                "DELETE FROM INSTALLMENT i "
                + "WHERE i.installment_id = ? "
                + "AND NOT EXISTS ( "
                + "SELECT 1 "
                + "FROM INSTALLMENT_PAYMENT p "
                + "WHERE p.installment_id = i.installment_id "
                + ")";

        try (Connection con = JDBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(qry)) {

            ps.setInt(1, installmentId);

            return ps.executeUpdate() == 1;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    // =========================================
    // GET ORDERS WITHOUT INSTALLMENT PLANS
    // =========================================

    // Retrieves Installment orders that do not have a plan yet.
    // Each row contains order ID and customer name.

    public ArrayList<Object[]> getOrdersWithoutInstallment() {

        ArrayList<Object[]> orders = new ArrayList<>();

        String qry =
                "SELECT o.order_id, "
                + "CONCAT_WS(' ', "
                + "c.customer_first_name, "
                + "c.customer_middle_name, "
                + "c.customer_last_name) AS customer_name "
                + "FROM ORDERS o "
                + "JOIN CUSTOMER c "
                + "ON c.customer_id = o.customer_id "
                + "WHERE o.order_payment_type = 'Installment' "
                + "AND NOT EXISTS ( "
                + "SELECT 1 "
                + "FROM INSTALLMENT i "
                + "WHERE i.order_id = o.order_id "
                + ") "
                + "ORDER BY o.order_id";

        try (Connection con = JDBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(qry);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                orders.add(new Object[]{
                    rs.getInt("order_id"),
                    rs.getString("customer_name")
                });
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return orders;
    }


    // =========================================
    // REFRESH INSTALLMENT STATUSES
    // =========================================

    // Completed: all required payments have been recorded.
    // Overdue: final due date has passed and payments are incomplete.
    // Active: neither condition applies.

   public void refreshInstallmentStatuses() throws SQLException {

    try (Connection con = JDBConnection.getConnection()) {

        refreshInstallmentStatuses(con);

    } catch (Exception e) {

        throw new SQLException(
                "Could not refresh installment statuses.",
                e
        );
    }
}

    // Transaction-aware status update.
    private void refreshInstallmentStatuses(
            Connection con) throws SQLException {

        String qry =
                "UPDATE INSTALLMENT i "
                + "SET installment_status = CASE "

                + "WHEN i.total_installments > 0 "
                + "AND ( "
                + "SELECT COUNT(*) "
                + "FROM INSTALLMENT_PAYMENT p "
                + "WHERE p.installment_id = i.installment_id "
                + ") >= i.total_installments "
                + "THEN 'Completed' "

                + "WHEN CURRENT_DATE > i.final_date_due "
                + "THEN 'Overdue' "

                + "ELSE 'Active' "
                + "END";

        try (PreparedStatement ps = con.prepareStatement(qry)) {

            ps.executeUpdate();
        }
    }

}
