package com.mycompany.furnitureshowroom.db_access;

import com.mycompany.furnitureshowroom.classes.InstallmentPaymentClass;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.time.LocalDate;


public class InstallmentPaymentDB {

    // =========================================
    // INSERT PAYMENT
    // =========================================

    public boolean insertInstallmentPayment(
            InstallmentPaymentClass payment) {

        try (Connection con = JDBConnection.getConnection()) {

            return insertInstallmentPayment(con, payment);

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    // Transaction-aware insertion method.

    public boolean insertInstallmentPayment(
            Connection con,
            InstallmentPaymentClass payment) throws SQLException {

        if (payment.getPaymentDate() == null) {

            throw new SQLException(
                    "Payment date cannot be null."
            );
        }

        String qry =
                "INSERT INTO INSTALLMENT_PAYMENT "
                + "(installment_id, installment_payment_number, payment_date) "
                + "VALUES (?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(qry)) {

            ps.setInt(
                    1,
                    payment.getInstallmentId()
            );

            ps.setInt(
                    2,
                    payment.getInstallmentPaymentNumber()
            );

            ps.setDate(
                    3,
                    java.sql.Date.valueOf(
                            payment.getPaymentDate()
                    )
            );

            return ps.executeUpdate() == 1;
        }
    }


    // =========================================
    // GET PAYMENTS BY INSTALLMENT ID
    // =========================================

    public ArrayList<InstallmentPaymentClass>
            getPaymentsByInstallmentId(int installmentId) {

        ArrayList<InstallmentPaymentClass> payments =
                new ArrayList<>();

        String qry =
                "SELECT * FROM INSTALLMENT_PAYMENT "
                + "WHERE installment_id = ? "
                + "ORDER BY installment_payment_number";

        try (Connection con = JDBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(qry)) {

            ps.setInt(1, installmentId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    InstallmentPaymentClass payment =
                            new InstallmentPaymentClass();

                    payment.setInstallmentId(
                            rs.getInt("installment_id")
                    );

                    payment.setInstallmentPaymentNumber(
                            rs.getInt("installment_payment_number")
                    );

                    java.sql.Date sqlDate =
                            rs.getDate("payment_date");

                    if (sqlDate != null) {

                        payment.setPaymentDate(
                                sqlDate.toLocalDate()
                        );
                    }

                    payments.add(payment);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return payments;
    }


    // =========================================
    // UPDATE PAYMENT DATE
    // =========================================

    public boolean updateInstallmentPayment(
            int installmentId,
            int paymentNumber,
            LocalDate paymentDate) {

        if (paymentDate == null) {
            return false;
        }

        String qry =
                "UPDATE INSTALLMENT_PAYMENT "
                + "SET payment_date = ? "
                + "WHERE installment_id = ? "
                + "AND installment_payment_number = ?";

        try (Connection con = JDBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(qry)) {

            ps.setDate(
                    1,
                    java.sql.Date.valueOf(paymentDate)
            );

            ps.setInt(2, installmentId);
            ps.setInt(3, paymentNumber);

            return ps.executeUpdate() == 1;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    // =========================================
    // DELETE PAYMENT
    // =========================================

    public boolean deleteInstallmentPayment(
            int installmentId,
            int paymentNumber) {

        String qry =
                "DELETE FROM INSTALLMENT_PAYMENT "
                + "WHERE installment_id = ? "
                + "AND installment_payment_number = ?";

        try (Connection con = JDBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(qry)) {

            ps.setInt(1, installmentId);
            ps.setInt(2, paymentNumber);

            return ps.executeUpdate() == 1;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

}