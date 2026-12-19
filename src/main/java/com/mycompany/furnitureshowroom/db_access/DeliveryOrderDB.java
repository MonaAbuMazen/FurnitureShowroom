
package com.mycompany.furnitureshowroom.db_access;

import com.mycompany.furnitureshowroom.classes.DeliveryOrderClass;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DeliveryOrderDB {

    // Standalone insertion method.
    public int insertDeliveryOrder(DeliveryOrderClass deliveryOrder) {

        try (Connection con = JDBConnection.getConnection()) {
            return insertDeliveryOrder(con, deliveryOrder);

        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    // Transaction-aware insertion method.
    public int insertDeliveryOrder(
            Connection con,
            DeliveryOrderClass deliveryOrder) throws SQLException {

        String qry = "INSERT INTO DELIVERY_ORDER (order_id) VALUES (?)";

        try (PreparedStatement ps = con.prepareStatement(
                qry, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, deliveryOrder.getOrderId());

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected != 1) {
                throw new SQLException("Failed to insert delivery order.");
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {

                    int deliveryId = rs.getInt(1);

                    deliveryOrder.setDeliveryId(deliveryId);

                    return deliveryId;
                }
            }

            throw new SQLException(
                    "Failed to retrieve generated delivery ID.");
        }
    }
}
