
package com.mycompany.furnitureshowroom.db_access;

import com.mycompany.furnitureshowroom.classes.DeliveryClass;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.time.format.DateTimeFormatter;

public class DeliveryDB {

    // Standalone insertion method.
    public boolean insertDelivery(DeliveryClass delivery) {

        try (Connection con = JDBConnection.getConnection()) {
            return insertDelivery(con, delivery);

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Transaction-aware insertion method.
    // Inserts one employee's delivery record using the shared connection.
    public boolean insertDelivery(
            Connection con,
            DeliveryClass delivery) throws SQLException {

        if (delivery.getDeliveryDate() == null) {
            throw new SQLException("Delivery date cannot be null.");
        }

        String qry = "INSERT INTO DELIVERY "
                + "(delivery_id, employee_id, delivery_date, "
                + "delivery_city, delivery_street, "
                + "delivery_building_No, delivery_floor_No, delivery_status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(qry)) {

            ps.setInt(1, delivery.getDeliveryId());
            ps.setInt(2, delivery.getEmployeeId());
            ps.setDate(3,
                    java.sql.Date.valueOf(delivery.getDeliveryDate()));
            ps.setString(4, delivery.getDeliveryCity());
            ps.setString(5, delivery.getDeliveryStreet());
            ps.setInt(6, delivery.getDeliveryBuildingNo());
            ps.setInt(7, delivery.getDeliveryFloorNo());
            ps.setString(8, delivery.getDeliveryStatus());

            return ps.executeUpdate() == 1;
        }
    }
    // Retrieves all deliveries with their related order and customer information.
public ArrayList<Object[]> getAllDeliveryRows() {

    ArrayList<Object[]> rows = new ArrayList<>();

    String qry =
            "SELECT DISTINCT "
            + "d.delivery_id, "
            + "o.order_id, "
            + "CONCAT_WS(' ', "
            + "c.customer_first_name, "
            + "NULLIF(c.customer_middle_name, ''), "
            + "c.customer_last_name) AS customer_name, "
            + "c.customer_primary_phone, "
            + "d.delivery_date, "
            + "d.delivery_city, "
            + "d.delivery_street, "
            + "d.delivery_building_no, "
            + "d.delivery_floor_no, "
            + "(SELECT MAX(ds.delivery_van_license) "
            + " FROM DELIVERY d2 "
            + " JOIN DELIVERY_STAFF ds "
            + " ON ds.employee_id = d2.employee_id "
            + " WHERE d2.delivery_id = d.delivery_id) AS delivery_team, "
            + "d.delivery_status "
            + "FROM DELIVERY_ORDER dord "
            + "JOIN ORDERS o ON o.order_id = dord.order_id "
            + "JOIN CUSTOMER c ON c.customer_id = o.customer_id "
            + "JOIN DELIVERY d ON d.delivery_id = dord.delivery_id "
            + "ORDER BY d.delivery_date DESC, d.delivery_id DESC";

    try (Connection con = JDBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(qry);
         ResultSet rs = ps.executeQuery()) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        while (rs.next()) {

            java.sql.Date sqlDate =
                    rs.getDate("delivery_date");

            String deliveryDate = sqlDate == null
                    ? ""
                    : sqlDate.toLocalDate().format(formatter);

            Object[] row = {
                rs.getInt("delivery_id"),
                rs.getInt("order_id"),
                rs.getString("customer_name"),
                rs.getString("customer_primary_phone"),
                deliveryDate,
                rs.getString("delivery_city"),
                rs.getString("delivery_street"),
                rs.getString("delivery_building_no"),
                rs.getString("delivery_floor_no"),
                rs.getString("delivery_team"),
                "Delivered".equalsIgnoreCase(
        rs.getString("delivery_status")
) ? "Delivered" : "Not Delivered"
            };

            rows.add(row);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return rows;
}
// Updates the status of all employee records belonging to one delivery.
public boolean updateDeliveryStatus(
        int deliveryId,
        String newStatus) {

    if (!"Pending".equals(newStatus)
            && !"Delivered".equals(newStatus)) {
        return false;
    }

    String qry =
            "UPDATE DELIVERY "
            + "SET delivery_status = ? "
            + "WHERE delivery_id = ?";

    try (Connection con = JDBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(qry)) {

        ps.setString(1, newStatus);
        ps.setInt(2, deliveryId);

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
}