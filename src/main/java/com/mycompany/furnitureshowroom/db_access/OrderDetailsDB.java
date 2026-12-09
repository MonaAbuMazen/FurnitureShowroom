
package com.mycompany.furnitureshowroom.db_access;

import com.mycompany.furnitureshowroom.classes.OrderDetailsClass;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.sql.ResultSet;

public class OrderDetailsDB {
    
    public boolean insertOrderDetails(OrderDetailsClass orderDetails){
        
        String qry = "INSERT INTO ORDER_DETAILS "
                   + "(furniture_id , order_id , ordered_color , ordered_size , ordered_quantity ) " 
                   + "VALUES (?, ?, ?, ?, ?)";
        
        try (Connection con = JDBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(qry)) {

            ps.setInt(1, orderDetails.getFurnitureId());
            ps.setInt(2, orderDetails.getOrderId());
            ps.setString(3, orderDetails.getOrderedColor());
            ps.setString(4, orderDetails.getOrderedSize());
            ps.setInt(5, orderDetails.getOrderedQuantity());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected == 1;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
         
    }
    
    public ArrayList<OrderDetailsClass> getOrderDetailsByOrderId(int orderId) {

    ArrayList<OrderDetailsClass> orderDetailsList = new ArrayList<>();

    String qry = "SELECT * FROM ORDER_DETAILS WHERE order_id = ?";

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

                orderDetailsList.add(orderDetails);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return orderDetailsList;   //we'll use isEmpty() later to check if it's empty ->this ordred doesn't have any furniture actually(no order.)
}
    
 public boolean deleteOrderDetails(OrderDetailsClass orderDetails) {

    String qry = "DELETE FROM ORDER_DETAILS "
            + "WHERE furniture_id = ? "   //these four together are primary key.
            + "AND order_id = ? "
            + "AND ordered_color = ? "
            + "AND ordered_size = ?";

    try (Connection con = JDBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(qry)) {

        ps.setInt(1, orderDetails.getFurnitureId());
        ps.setInt(2, orderDetails.getOrderId());
        ps.setString(3, orderDetails.getOrderedColor());
        ps.setString(4, orderDetails.getOrderedSize());

        int rowsAffected = ps.executeUpdate();

        return rowsAffected == 1;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}   
    
}
        
        
    
    

