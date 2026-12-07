
package com.mycompany.furnitureshowroom.db_access;

import com.mycompany.furnitureshowroom.classes.OrderClass;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;

public class OrderDB {

    public int insertOrder(OrderClass order) {

        String qry = "INSERT INTO ORDERS "
                + "(customer_id, order_date, order_payment_type, "
                + "order_receiving_type, discount_rate) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = JDBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     qry, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, order.getCustomerId());

            if (order.getOrderDate() == null) {
                ps.setNull(2, Types.DATE);
            } else {
                ps.setDate(2, java.sql.Date.valueOf(order.getOrderDate()));   //getOrderDate():returns a date of type local date,
            }                                                                 //but in postegresql we should insert java.sql.Date type,
                                                                              //so we convert the local type into java.sql.Date type.
            ps.setString(3, order.getOrderPaymentType());                     // <in the order class we have the date type of localDate type>.
            ps.setString(4, order.getOrderReceivingType());
            ps.setBigDecimal(5, order.getDiscountRate());

            int rowsAffected = ps.executeUpdate();        

            if (rowsAffected == 1) {    //we wanna return the order ID to use it later.

                try (ResultSet rs = ps.getGeneratedKeys()) {   //getGeneratedKeys() -> it returns a resultSet type containing 
                                                               //the keys generated for the used prepared statement (here for ps). 
                    if (rs.next()) {
                        int generatedOrderId = rs.getInt(1);

                        order.setOrderId(generatedOrderId);

                        return generatedOrderId;
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }
    
    
public OrderClass getOrderById(int orderId) {

    String qry = "SELECT * FROM ORDERS WHERE order_id = ?";

    try (Connection con = JDBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(qry)) {

        ps.setInt(1, orderId);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                OrderClass order = new OrderClass();

                order.setOrderId(rs.getInt("order_id"));
                order.setCustomerId(rs.getInt("customer_id"));

                java.sql.Date sqlDate = rs.getDate("order_date"); //we store the resulted type which is java.sql.Date type into a var of the
                                                                  //same type to convert in later to localdate type to store in the object.
                if (sqlDate != null) {                          //first we check it isn't null, to not cause a nullPointer Exception.
                    order.setOrderDate(sqlDate.toLocalDate());  //toLocalDate() -> it is a method used to convert dates into localDate type.
                }

                order.setOrderPaymentType(
                        rs.getString("order_payment_type"));

                order.setOrderReceivingType(
                        rs.getString("order_receiving_type"));

                order.setDiscountRate(
                        rs.getBigDecimal("discount_rate"));

                return order;
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}


public ArrayList<OrderClass> getAllOrders() {

    ArrayList<OrderClass> orders = new ArrayList<>();

    String qry = "SELECT * FROM ORDERS";

    try (Connection con = JDBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(qry);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            OrderClass order = new OrderClass();

            order.setOrderId(rs.getInt("order_id"));
            order.setCustomerId(rs.getInt("customer_id"));

            java.sql.Date sqlDate = rs.getDate("order_date");

            if (sqlDate != null) {
                order.setOrderDate(sqlDate.toLocalDate());
            }

            order.setOrderPaymentType(
                    rs.getString("order_payment_type"));

            order.setOrderReceivingType(
                    rs.getString("order_receiving_type"));

            order.setDiscountRate(
                    rs.getBigDecimal("discount_rate"));

            orders.add(order);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return orders;
}


public boolean updateOrder(OrderClass order) {

    String qry = "UPDATE ORDERS SET "
            + "customer_id = ?, "
            + "order_date = ?, "
            + "order_payment_type = ?, "
            + "order_receiving_type = ?, "
            + "discount_rate = ? "
            + "WHERE order_id = ?";

    try (Connection con = JDBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(qry)) {

        ps.setInt(1, order.getCustomerId());

        if (order.getOrderDate() == null) {
            ps.setNull(2, Types.DATE);
        } else {
            ps.setDate(2, java.sql.Date.valueOf(order.getOrderDate()));
        }

        ps.setString(3, order.getOrderPaymentType());
        ps.setString(4, order.getOrderReceivingType());
        ps.setBigDecimal(5, order.getDiscountRate());

        ps.setInt(6, order.getOrderId());  //becausr the ? for the orderId is the sixth one.

        int rowsAffected = ps.executeUpdate();

        return rowsAffected == 1;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
 
public boolean deleteOrder(int orderId) {

    String qry = "DELETE FROM ORDERS WHERE order_id = ?";

    try (Connection con = JDBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(qry)) {

        ps.setInt(1, orderId);

        int rowsAffected = ps.executeUpdate();

        return rowsAffected == 1;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

}
