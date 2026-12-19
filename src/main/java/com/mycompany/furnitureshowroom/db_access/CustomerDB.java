
package com.mycompany.furnitureshowroom.db_access;

import com.mycompany.furnitureshowroom.classes.CustomerClass;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class CustomerDB {

    public boolean insertCustomer(CustomerClass customer) {

        String qry = "INSERT INTO CUSTOMER "
                   + "(customer_first_name, customer_middle_name, "
                   + "customer_last_name, customer_primary_phone, "
                   + "customer_secondary_phone) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = JDBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(qry)) {

            ps.setString(1, customer.getCustomerFirstName());
            ps.setString(2, customer.getCustomerMiddleName());
            ps.setString(3, customer.getCustomerLastName());
            ps.setString(4, customer.getCustomerPrimaryPhone());
            ps.setString(5, customer.getCustomerSecondaryPhone());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected == 1;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Transaction-aware insertion method.
// Returns the generated customer ID without closing the shared connection.
public int insertCustomer(Connection con, CustomerClass customer)
        throws SQLException {

    String qry = "INSERT INTO CUSTOMER "
            + "(customer_first_name, customer_middle_name, "
            + "customer_last_name, customer_primary_phone, "
            + "customer_secondary_phone) "
            + "VALUES (?, ?, ?, ?, ?)";

    try (PreparedStatement ps = con.prepareStatement(
            qry, Statement.RETURN_GENERATED_KEYS)) {

        ps.setString(1, customer.getCustomerFirstName());
        ps.setString(2, customer.getCustomerMiddleName());
        ps.setString(3, customer.getCustomerLastName());
        ps.setString(4, customer.getCustomerPrimaryPhone());
        ps.setString(5, customer.getCustomerSecondaryPhone());

        int rowsAffected = ps.executeUpdate();

        if (rowsAffected != 1) {
            throw new SQLException("Failed to insert customer.");
        }

        try (ResultSet rs = ps.getGeneratedKeys()) {

            if (rs.next()) {
                int customerId = rs.getInt(1);

                customer.setCustomerId(customerId);

                return customerId;
            }
        }

        throw new SQLException("Failed to retrieve generated customer ID.");
    }
}
    
public java.util.ArrayList<CustomerClass> getAllCustomers() {

    java.util.ArrayList<CustomerClass> customers =
            new java.util.ArrayList<>();

    String qry = "SELECT * FROM customer";

    try (Connection con = JDBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(qry);
         java.sql.ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            CustomerClass customer = new CustomerClass();

            customer.setCustomerId(rs.getInt("customer_id"));
            customer.setCustomerFirstName(
                    rs.getString("customer_first_name"));

            customer.setCustomerMiddleName(
                    rs.getString("customer_middle_name"));

            customer.setCustomerLastName(
                    rs.getString("customer_last_name"));

            customer.setCustomerPrimaryPhone(
                    rs.getString("customer_primary_phone"));

            customer.setCustomerSecondaryPhone(
                    rs.getString("customer_secondary_phone"));

            customers.add(customer);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return customers;
}

public CustomerClass getCustomerById(int customerId) {

    String qry = "SELECT * FROM customer WHERE customer_id = ?";

    try (Connection con = JDBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(qry)) {

        ps.setInt(1, customerId);

        try (java.sql.ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                CustomerClass customer = new CustomerClass();

                customer.setCustomerId(rs.getInt("customer_id"));

                customer.setCustomerFirstName(
                        rs.getString("customer_first_name"));

                customer.setCustomerMiddleName(
                        rs.getString("customer_middle_name"));

                customer.setCustomerLastName(
                        rs.getString("customer_last_name"));

                customer.setCustomerPrimaryPhone(
                        rs.getString("customer_primary_phone"));

                customer.setCustomerSecondaryPhone(
                        rs.getString("customer_secondary_phone"));

                return customer;
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}

public boolean updateCustomer(CustomerClass customer) {

    String qry = "UPDATE CUSTOMER SET "
            + "customer_first_name = ?, "
            + "customer_middle_name = ?, "
            + "customer_last_name = ?, "
            + "customer_primary_phone = ?, "
            + "customer_secondary_phone = ? "
            + "WHERE customer_id = ?";

    try (Connection con = JDBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(qry)) {

        ps.setString(1, customer.getCustomerFirstName());
        ps.setString(2, customer.getCustomerMiddleName());
        ps.setString(3, customer.getCustomerLastName());
        ps.setString(4, customer.getCustomerPrimaryPhone());
        ps.setString(5, customer.getCustomerSecondaryPhone());
        ps.setInt(6, customer.getCustomerId());

        int rowsAffected = ps.executeUpdate();

        return rowsAffected == 1;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

public boolean deleteCustomer(int customerId) {

    String qry = "DELETE FROM CUSTOMER WHERE customer_id = ?";

    try (Connection con = JDBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(qry)) {

        ps.setInt(1, customerId);

        int rowsAffected = ps.executeUpdate();

        return rowsAffected == 1;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
        
    }
}


}


