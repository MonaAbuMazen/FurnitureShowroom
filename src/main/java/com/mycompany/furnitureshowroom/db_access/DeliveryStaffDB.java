
package com.mycompany.furnitureshowroom.db_access;

import com.mycompany.furnitureshowroom.classes.DeliveryStaffClass;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;

public class DeliveryStaffDB {

    // Get teams that have fewer than two deliveries
    // on the selected date.
    public ArrayList<String> getAvailableTeams(LocalDate deliveryDate) {

        ArrayList<String> teams = new ArrayList<>();

        if (deliveryDate == null) {
            return teams;
        }

        String qry =
                "SELECT ds.delivery_van_license "
                + "FROM DELIVERY_STAFF ds "
                + "LEFT JOIN DELIVERY d "
                + "ON ds.employee_id = d.employee_id "
                + "AND d.delivery_date = ? "
                + "GROUP BY ds.delivery_van_license "
                + "HAVING COUNT(DISTINCT ds.employee_id) = 3 "
                + "AND COUNT(DISTINCT d.delivery_id) < 2 "
                + "ORDER BY ds.delivery_van_license";

        try (Connection con = JDBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(qry)) {

            ps.setDate(1, java.sql.Date.valueOf(deliveryDate));

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    teams.add(rs.getString("delivery_van_license"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return teams;
    }

    // Get the employees belonging to a selected team.
    public ArrayList<DeliveryStaffClass> getTeamMembers(
            String vanLicense) {

        ArrayList<DeliveryStaffClass> members = new ArrayList<>();

        String qry =
                "SELECT delivery_staff_role, employee_id, "
                + "delivery_van_license "
                + "FROM DELIVERY_STAFF "
                + "WHERE delivery_van_license = ? "
                + "ORDER BY delivery_staff_role, employee_id";

        try (Connection con = JDBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(qry)) {

            ps.setString(1, vanLicense);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    DeliveryStaffClass staff = new DeliveryStaffClass();

                    staff.setDeliveryStaffRole(
                            rs.getString("delivery_staff_role"));

                    staff.setEmployeeId(
                            rs.getInt("employee_id"));

                    staff.setDeliveryVanLicense(
                            rs.getString("delivery_van_license"));

                    members.add(staff);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return members;
    }
}
