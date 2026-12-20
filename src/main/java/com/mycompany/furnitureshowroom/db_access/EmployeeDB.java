/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.db_access;

/**
 *
 * @author Home
 */

import com.mycompany.furnitureshowroom.classes.*;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDB {

   /* private static final String BASE =
        "SELECT e.*, "
      + "CASE WHEN ds.employee_id IS NOT NULL THEN 'Delivery Staff' "
      + "     WHEN wk.employee_id IS NOT NULL THEN 'Warehouse Keeper' "
      + "     WHEN sa.employee_id IS NOT NULL THEN 'Sales Assistant' "
      + "     WHEN ac.employee_id IS NOT NULL THEN 'Accountant' "
      + "     WHEN m.employee_id  IS NOT NULL THEN 'Manager' END AS employee_type, "
      + "COALESCE(ds.delivery_staff_role, sa.sales_assistant_section, ac.accountant_role, "
      + "         m.manager_office_number::text, wk.warehouse_keeper_number::text) AS extra1, "
      + "ds.delivery_van_license AS extra2 "
      + "FROM EMPLOYEE e "
      + "LEFT JOIN DELIVERY_STAFF ds ON ds.employee_id = e.employee_id "
      + "LEFT JOIN WAREHOUSE_KEEPER wk ON wk.employee_id = e.employee_id "
      + "LEFT JOIN SALES_ASSISTANT sa ON sa.employee_id = e.employee_id "
      + "LEFT JOIN ACCOUNTANT ac ON ac.employee_id = e.employee_id "
      + "LEFT JOIN MANAGER m ON m.employee_id = e.employee_id";
*/
    private static final String BASE =   //i changed the order because it wasn't able to enter when i sign in.
    "SELECT e.*, " +

    "CASE WHEN m.employee_id IS NOT NULL THEN 'Manager' " +
    "WHEN ac.employee_id IS NOT NULL THEN 'Accountant' " +
    "WHEN sa.employee_id IS NOT NULL THEN 'Sales Assistant' " +
    "WHEN wk.employee_id IS NOT NULL THEN 'Warehouse Keeper' " +
    "WHEN ds.employee_id IS NOT NULL THEN 'Delivery Staff' " +
    "END AS employee_type, " +

    "COALESCE(m.manager_office_number::text, " +
    "ac.accountant_role, " +
    "sa.sales_assistant_section, " +
    "wk.warehouse_keeper_number::text, " +
    "ds.delivery_staff_role) AS extra1, " +

    "ds.delivery_van_license AS extra2 " +

    "FROM EMPLOYEE e " +

    "LEFT JOIN DELIVERY_STAFF ds ON ds.employee_id=e.employee_id " +
    "LEFT JOIN WAREHOUSE_KEEPER wk ON wk.employee_id=e.employee_id " +
    "LEFT JOIN SALES_ASSISTANT sa ON sa.employee_id=e.employee_id " +
    "LEFT JOIN ACCOUNTANT ac ON ac.employee_id=e.employee_id " +
    "LEFT JOIN MANAGER m ON m.employee_id=e.employee_id ";
    
    
    private static EmployeeClass map(ResultSet r) throws SQLException {

        EmployeeClass e = new EmployeeClass(
            r.getInt("employee_id"),
            r.getString("employee_first_name"), r.getString("employee_middle_name"), r.getString("employee_last_name"),
            r.getString("employee_city"), r.getString("employee_street"), r.getInt("employee_building_no"),
            r.getString("employee_email_address"),
            r.getDate("employee_birth_date") == null ? null : r.getDate("employee_birth_date").toLocalDate(),
            r.getDate("employee_hire_date") == null ? null : r.getDate("employee_hire_date").toLocalDate(),
            r.getString("employee_phone"),
            r.getInt("employee_worked_hours"), r.getInt("employee_hourly_rate"),
            r.getString("username"), r.getString("password"));

        e.setEmployeeType(r.getString("employee_type"));
        e.setExtra1(r.getString("extra1"));
        e.setExtra2(r.getString("extra2"));
        return e;
    }

    public List<EmployeeClass> getAllEmployees() throws Exception, SQLException {

        List<EmployeeClass> list = new ArrayList<>();

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement("SELECT * FROM (" + BASE + ") t ORDER BY employee_id");
            ResultSet r = ps.executeQuery()){

            while(r.next())
                list.add(map(r));
        }
        return list;
    }

    public EmployeeClass getEmployeeById(int id) throws Exception, SQLException {

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(BASE + " WHERE e.employee_id = ?")){

            ps.setInt(1, id);
            try(ResultSet r = ps.executeQuery()){
                return r.next() ? map(r) : null;
            }
        }
    }

    public List<EmployeeClass> searchEmployees(int id, String first, String last, String city,
                                               String phone, String type) throws Exception, SQLException {

        String sql = "SELECT * FROM (" + BASE + ") t WHERE "
                   + "(? = 0 OR employee_id = ?) AND "
                   + "(? = '' OR employee_first_name ILIKE '%' || ? || '%') AND "
                   + "(? = '' OR employee_last_name ILIKE '%' || ? || '%') AND "
                   + "(? = '' OR employee_city ILIKE '%' || ? || '%') AND "
                   + "(? = '' OR employee_phone = ?) AND "
                   + "(? = '' OR employee_type = ?) "
                   + "ORDER BY employee_id";

        List<EmployeeClass> list = new ArrayList<>();

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){

            ps.setInt(1, id);      ps.setInt(2, id);
            ps.setString(3, first); ps.setString(4, first);
            ps.setString(5, last);  ps.setString(6, last);
            ps.setString(7, city);  ps.setString(8, city);
            ps.setString(9, phone); ps.setString(10, phone);
            ps.setString(11, type); ps.setString(12, type);

            try(ResultSet r = ps.executeQuery()){
                while(r.next())
                    list.add(map(r));
            }
        }
        return list;
    }

    public void insertEmployee(EmployeeClass e) throws Exception, SQLException {

        String sql = "INSERT INTO EMPLOYEE (employee_first_name, employee_middle_name, employee_last_name, "
                   + "employee_city, employee_street, employee_building_No, employee_email_address, "
                   + "employee_birth_date, employee_hire_date, employee_phone, employee_worked_hours, "
                   + "employee_hourly_rate, username, password) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING employee_id";

        try(Connection c = new JDBConnection().getConnection()){

            c.setAutoCommit(false);

            try(PreparedStatement ps = c.prepareStatement(sql)){

                bindEmployee(ps, e);

                int id;
                try(ResultSet r = ps.executeQuery()){
                    r.next();
                    id = r.getInt(1);
                }

                insertChild(c, e, id);
                c.commit();
            }
            catch(SQLException | RuntimeException ex){
                c.rollback();
                throw ex;
            }
        }
    }

    public int updateEmployee(EmployeeClass e) throws Exception, SQLException {

        String sql = "UPDATE EMPLOYEE SET employee_first_name = ?, employee_middle_name = ?, employee_last_name = ?, "
                   + "employee_city = ?, employee_street = ?, employee_building_No = ?, employee_email_address = ?, "
                   + "employee_birth_date = ?, employee_hire_date = ?, employee_phone = ?, employee_worked_hours = ?, "
                   + "employee_hourly_rate = ?, username = ?, password = ? WHERE employee_id = ?";

        try(Connection c = new JDBConnection().getConnection()){

            c.setAutoCommit(false);

            try(PreparedStatement ps = c.prepareStatement(sql)){

                bindEmployee(ps, e);
                ps.setInt(15, e.getEmployeeId());

                int rows = ps.executeUpdate();
                if(rows > 0)
                    updateChild(c, e);

                c.commit();
                return rows;
            }
            catch(SQLException | RuntimeException ex){
                c.rollback();
                throw ex;
            }
        }
    }

    public int deleteEmployee(int id) throws Exception, SQLException {

        String[] children = {"DELIVERY_STAFF", "WAREHOUSE_KEEPER", "SALES_ASSISTANT", "ACCOUNTANT", "MANAGER"};

        try(Connection c = new JDBConnection().getConnection()){

            c.setAutoCommit(false);

            try{
                for(String table : children)
                    try(PreparedStatement ps = c.prepareStatement("DELETE FROM " + table + " WHERE employee_id = ?")){
                        ps.setInt(1, id);
                        ps.executeUpdate();
                    }

                int rows;
                try(PreparedStatement ps = c.prepareStatement("DELETE FROM EMPLOYEE WHERE employee_id = ?")){
                    ps.setInt(1, id);
                    rows = ps.executeUpdate();
                }

                c.commit();
                return rows;
            }
            catch(SQLException | RuntimeException ex){
                c.rollback();
                throw ex;
            }
        }
    }

    private void bindEmployee(PreparedStatement ps, EmployeeClass e) throws SQLException {

        ps.setString(1, e.getEmployeeFirstName());
        ps.setString(2, e.getEmployeeMiddleName());
        ps.setString(3, e.getEmployeeLastName());
        ps.setString(4, e.getEmployeeCity());
        ps.setString(5, e.getEmployeeStreet());
        ps.setInt(6, e.getEmployeeBuildingNo());
        ps.setString(7, e.getEmployeeEmailAddress());
        setDate(ps, 8, e.getEmployeeBirthDate());
        setDate(ps, 9, e.getEmployeeHireDate());
        ps.setString(10, e.getEmployeePhone());
        ps.setInt(11, e.getEmployeeWorkedHours());
        ps.setInt(12, e.getEmployeeHourlyRate());
        setNullableString(ps, 13, e.getUsername());
        setNullableString(ps, 14, e.getPassword());
    }

    private void setDate(PreparedStatement ps, int index, LocalDate d) throws SQLException {
        if(d == null) ps.setNull(index, Types.DATE);
        else ps.setDate(index, java.sql.Date.valueOf(d));
    }

    private void setNullableString(PreparedStatement ps, int index, String s) throws SQLException {
        if(s == null) ps.setNull(index, Types.VARCHAR);
        else ps.setString(index, s);
    }

    private void insertChild(Connection c, EmployeeClass e, int id) throws SQLException {

        String sql;

        if(e instanceof DeliveryStaffClass d){
            sql = "INSERT INTO DELIVERY_STAFF (delivery_staff_role, employee_id, delivery_van_license) VALUES (?, ?, ?)";
            try(PreparedStatement ps = c.prepareStatement(sql)){
                ps.setString(1, d.getDeliveryStaffRole());
                ps.setInt(2, id);
                ps.setString(3, d.getDeliveryVanLicense());
                ps.executeUpdate();
            }
        }
        else if(e instanceof WarehouseKeeperClass){
            sql = "INSERT INTO WAREHOUSE_KEEPER (employee_id) VALUES (?)";
            try(PreparedStatement ps = c.prepareStatement(sql)){
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        }
        else if(e instanceof SalesAssistantClass s){
            sql = "INSERT INTO SALES_ASSISTANT (sales_assistant_section, employee_id) VALUES (?, ?)";
            try(PreparedStatement ps = c.prepareStatement(sql)){
                ps.setString(1, s.getSalesAssistantSection());
                ps.setInt(2, id);
                ps.executeUpdate();
            }
        }
        else if(e instanceof AccountantClass a){
            sql = "INSERT INTO ACCOUNTANT (accountant_role, employee_id) VALUES (?, ?)";
            try(PreparedStatement ps = c.prepareStatement(sql)){
                ps.setString(1, a.getAccountantRole());
                ps.setInt(2, id);
                ps.executeUpdate();
            }
        }
        else if(e instanceof ManagerClass m){
            sql = "INSERT INTO MANAGER (manager_office_number, employee_id) VALUES (?, ?)";
            try(PreparedStatement ps = c.prepareStatement(sql)){
                ps.setInt(1, m.getManagerOfficeNumber());
                ps.setInt(2, id);
                ps.executeUpdate();
            }
        }
        else
            throw new IllegalArgumentException("Employee type is required");
    }

    private void updateChild(Connection c, EmployeeClass e) throws SQLException {

        String sql;
        int id = e.getEmployeeId();

        if(e instanceof DeliveryStaffClass d){
            sql = "UPDATE DELIVERY_STAFF SET delivery_staff_role = ?, delivery_van_license = ? WHERE employee_id = ?";
            try(PreparedStatement ps = c.prepareStatement(sql)){
                ps.setString(1, d.getDeliveryStaffRole());
                ps.setString(2, d.getDeliveryVanLicense());
                ps.setInt(3, id);
                ps.executeUpdate();
            }
        }
        else if(e instanceof SalesAssistantClass s){
            sql = "UPDATE SALES_ASSISTANT SET sales_assistant_section = ? WHERE employee_id = ?";
            try(PreparedStatement ps = c.prepareStatement(sql)){
                ps.setString(1, s.getSalesAssistantSection());
                ps.setInt(2, id);
                ps.executeUpdate();
            }
        }
        else if(e instanceof AccountantClass a){
            sql = "UPDATE ACCOUNTANT SET accountant_role = ? WHERE employee_id = ?";
            try(PreparedStatement ps = c.prepareStatement(sql)){
                ps.setString(1, a.getAccountantRole());
                ps.setInt(2, id);
                ps.executeUpdate();
            }
        }
        else if(e instanceof ManagerClass m){
            sql = "UPDATE MANAGER SET manager_office_number = ? WHERE employee_id = ?";
            try(PreparedStatement ps = c.prepareStatement(sql)){
                ps.setInt(1, m.getManagerOfficeNumber());
                ps.setInt(2, id);
                ps.executeUpdate();
            }
        }
    }
    
    public EmployeeClass login(String username, String password) throws Exception, SQLException {

        try(Connection c = new JDBConnection().getConnection();
            
                PreparedStatement ps = c.prepareStatement(BASE + " WHERE e.username = ? AND e.password = ?")){

            ps.setString(1, username);
            ps.setString(2, password);

            try(ResultSet r = ps.executeQuery()){
                
                return r.next() ? map(r) : null;
            
            }
        
        }
    
    }
    
}