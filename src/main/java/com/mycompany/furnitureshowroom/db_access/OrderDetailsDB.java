package com.mycompany.furnitureshowroom.db_access;

import com.mycompany.furnitureshowroom.classes.OrderDetailsClass;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class OrderDetailsDB {

    // Standalone insertion method. It also uses a transaction so the stock
    // check and the insert are protected by the same connection.
    public boolean insertOrderDetails(OrderDetailsClass orderDetails) {

        try (Connection con = JDBConnection.getConnection()) {
            boolean oldAutoCommit = con.getAutoCommit();
            con.setAutoCommit(false);

            try {
                boolean inserted = insertOrderDetails(con, orderDetails);
                if (inserted) {
                    con.commit();
                } else {
                    con.rollback();
                }
                return inserted;

            } catch (Exception e) {
                con.rollback();
                throw e;

            } finally {
                con.setAutoCommit(oldAutoCommit);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Transaction-aware insertion method.
    // Rechecks and locks the stock source before inserting the order detail.
    public boolean insertOrderDetails(Connection con,
                                       OrderDetailsClass orderDetails)
            throws SQLException {

        validateAvailableStock(con, orderDetails);

        String qry = "INSERT INTO ORDER_DETAILS "
                + "(furniture_id, order_id, ordered_color, ordered_size, "
                + "ordered_quantity, warehouse_id) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(qry)) {

            ps.setInt(1, orderDetails.getFurnitureId());
            ps.setInt(2, orderDetails.getOrderId());
            ps.setString(3, orderDetails.getOrderedColor());
            ps.setString(4, orderDetails.getOrderedSize());
            ps.setInt(5, orderDetails.getOrderedQuantity());
            ps.setInt(6, orderDetails.getWarehouseId());

            return ps.executeUpdate() == 1;
        }
    }

    // Locks matching supplyment rows and then checks the remaining quantity.
    // Since the caller uses one transaction, two simultaneous orders cannot
    // both consume the same available stock quantity.
    private void validateAvailableStock(Connection con,
                                        OrderDetailsClass detail)
            throws SQLException {

        String lockQry = "SELECT supplyment_id FROM SUPPLYMENT "
                + "WHERE furniture_id = ? AND warehouse_id = ? "
                + "AND supplied_color = ? AND supplied_size = ? "
                + "ORDER BY supplyment_id FOR UPDATE";

        int lockedRows = 0;

        try (PreparedStatement lockPs = con.prepareStatement(lockQry)) {
            lockPs.setInt(1, detail.getFurnitureId());
            lockPs.setInt(2, detail.getWarehouseId());
            lockPs.setString(3, detail.getOrderedColor());
            lockPs.setString(4, detail.getOrderedSize());

            try (ResultSet rs = lockPs.executeQuery()) {
                while (rs.next()) {
                    lockedRows++;
                }
            }
        }

        if (lockedRows == 0) {
            throw new SQLException("No matching supplyment stock was found for the selected item and warehouse.");
        }

        String stockQry = "SELECT "
                + "COALESCE((SELECT SUM(supplied_quantity) FROM SUPPLYMENT "
                + "WHERE furniture_id = ? AND warehouse_id = ? "
                + "AND supplied_color = ? AND supplied_size = ?), 0) "
                + "- COALESCE((SELECT SUM(ordered_quantity) FROM ORDER_DETAILS "
                + "WHERE furniture_id = ? AND warehouse_id = ? "
                + "AND ordered_color = ? AND ordered_size = ?), 0) "
                + "AS available_quantity";

        try (PreparedStatement stockPs = con.prepareStatement(stockQry)) {
            stockPs.setInt(1, detail.getFurnitureId());
            stockPs.setInt(2, detail.getWarehouseId());
            stockPs.setString(3, detail.getOrderedColor());
            stockPs.setString(4, detail.getOrderedSize());

            stockPs.setInt(5, detail.getFurnitureId());
            stockPs.setInt(6, detail.getWarehouseId());
            stockPs.setString(7, detail.getOrderedColor());
            stockPs.setString(8, detail.getOrderedSize());

            try (ResultSet rs = stockPs.executeQuery()) {
                if (!rs.next()) {
                    throw new SQLException("Could not verify available stock.");
                }

                int available = rs.getInt("available_quantity");
                if (detail.getOrderedQuantity() <= 0
                        || available < detail.getOrderedQuantity()) {
                    throw new SQLException(
                            "Insufficient stock. Available quantity: " + available
                            + ", requested quantity: " + detail.getOrderedQuantity());
                }
            }
        }
    }

    public ArrayList<OrderDetailsClass> getOrderDetailsByOrderId(int orderId) {

        ArrayList<OrderDetailsClass> orderDetailsList = new ArrayList<>();

        String qry = "SELECT furniture_id, order_id, ordered_color, "
                + "ordered_size, ordered_quantity, warehouse_id "
                + "FROM ORDER_DETAILS WHERE order_id = ?";

        try (Connection con = JDBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(qry)) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    OrderDetailsClass orderDetails = new OrderDetailsClass();
                    orderDetails.setFurnitureId(rs.getInt("furniture_id"));
                    orderDetails.setOrderId(rs.getInt("order_id"));
                    orderDetails.setOrderedColor(rs.getString("ordered_color"));
                    orderDetails.setOrderedSize(rs.getString("ordered_size"));
                    orderDetails.setOrderedQuantity(rs.getInt("ordered_quantity"));
                    orderDetails.setWarehouseId(rs.getInt("warehouse_id"));
                    orderDetailsList.add(orderDetails);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orderDetailsList;
    }

    public boolean deleteOrderDetails(OrderDetailsClass orderDetails) {

        String qry = "DELETE FROM ORDER_DETAILS "
                + "WHERE furniture_id = ? "
                + "AND order_id = ? "
                + "AND ordered_color = ? "
                + "AND ordered_size = ?";

        try (Connection con = JDBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(qry)) {

            ps.setInt(1, orderDetails.getFurnitureId());
            ps.setInt(2, orderDetails.getOrderId());
            ps.setString(3, orderDetails.getOrderedColor());
            ps.setString(4, orderDetails.getOrderedSize());

            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
