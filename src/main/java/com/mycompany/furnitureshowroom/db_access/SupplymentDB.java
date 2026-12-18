package com.mycompany.furnitureshowroom.db_access;

import com.mycompany.furnitureshowroom.classes.SupplymentClass;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;
import java.util.List;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class SupplymentDB {

    private static SupplymentClass map(ResultSet r) throws SQLException {
        return new SupplymentClass(
            r.getInt("supplyment_id"), r.getInt("supplier_id"),
            r.getInt("furniture_id"), r.getInt("warehouse_id"),
            r.getDate("request_date") == null ? null : r.getDate("request_date").toLocalDate(),
            r.getDate("supply_date") == null ? null : r.getDate("supply_date").toLocalDate(),
            r.getString("supplied_color"), r.getString("supplied_size"),
            r.getInt("supplied_quantity"), r.getBigDecimal("furniture_purchase_price"));
    }

    public static void insertSupplyment(SupplymentClass s) throws Exception, SQLException{

        String sql = "INSERT INTO SUPPLYMENT (supplier_id, furniture_id, warehouse_id, "
                   + "request_date, supply_date, supplied_color, supplied_size, supplied_quantity, furniture_purchase_price) "
                   + "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){

            ps.setInt(1, s.getSupplierId());
            ps.setInt(2, s.getFurnitureId());
            ps.setInt(3, s.getWarehouseId());
            if(s.getRequestDate() == null)
                ps.setNull(4, java.sql.Types.DATE);
            else ps.setDate(4, java.sql.Date.valueOf(s.getRequestDate()));
            if(s.getSupplyDate() == null)
                ps.setNull(5, java.sql.Types.DATE);
            else ps.setDate(5, java.sql.Date.valueOf(s.getSupplyDate()));
            ps.setString(6, s.getSuppliedColor());
            ps.setString(7, s.getSuppliedSize());
            ps.setInt(8, s.getSuppliedQuantity());
            ps.setBigDecimal(9, s.getFurniturePurchasePrice());

            ps.executeUpdate();
        }
    }

    public static List<SupplymentClass> getAllSupplyments() throws Exception, SQLException{

        List<SupplymentClass> list = new ArrayList<>();
        String sql = "SELECT * FROM SUPPLYMENT ORDER BY supplyment_id ASC";

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet result = ps.executeQuery()){

            while(result.next())
                list.add(map(result));
        }
        return list;
    }

    public List<SupplymentClass> searchSupplyments(SupplymentClass s) throws Exception, SQLException{

        List<SupplymentClass> list = new ArrayList<>();

        String sql = "SELECT * FROM SUPPLYMENT WHERE "
                   + "(? = 0 OR supplyment_id = ?) AND "
                   + "(? = 0 OR supplier_id = ?) AND "
                   + "(? = 0 OR furniture_id = ?) AND "
                   + "(? = 0 OR warehouse_id = ?) AND "
                   + "(?::date IS NULL OR request_date = ?::date) AND "
                   + "(?::date IS NULL OR supply_date = ?::date) AND "
                   + "(? = '' OR supplied_color ILIKE '%' || ? || '%') AND "
                   + "(? = '' OR supplied_size ILIKE '%' || ? || '%') AND "
                   + "(? = 0 OR supplied_quantity = ?) AND "
                   + "(?::numeric IS NULL OR furniture_purchase_price = ?::numeric) "
                   + "ORDER BY supplyment_id ASC";

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){

            ps.setInt(1, s.getSupplymentId());
            ps.setInt(2, s.getSupplymentId());
            ps.setInt(3, s.getSupplierId());
            ps.setInt(4, s.getSupplierId());
            ps.setInt(5, s.getFurnitureId());
            ps.setInt(6, s.getFurnitureId());
            ps.setInt(7, s.getWarehouseId());
            ps.setInt(8, s.getWarehouseId());

            if(s.getRequestDate() == null){
                ps.setNull(9, java.sql.Types.DATE);
                ps.setNull(10, java.sql.Types.DATE);
            } else {
                ps.setDate(9, java.sql.Date.valueOf(s.getRequestDate()));
                ps.setDate(10, java.sql.Date.valueOf(s.getRequestDate()));
            }
            if(s.getSupplyDate() == null){
                ps.setNull(11, java.sql.Types.DATE);
                ps.setNull(12, java.sql.Types.DATE);
            } else {
                ps.setDate(11, java.sql.Date.valueOf(s.getSupplyDate()));
                ps.setDate(12, java.sql.Date.valueOf(s.getSupplyDate()));
            }

            ps.setString(13, s.getSuppliedColor());
            ps.setString(14, s.getSuppliedColor());
            ps.setString(15, s.getSuppliedSize());
            ps.setString(16, s.getSuppliedSize());
            ps.setInt(17, s.getSuppliedQuantity());
            ps.setInt(18, s.getSuppliedQuantity());
            ps.setBigDecimal(19, s.getFurniturePurchasePrice());
            ps.setBigDecimal(20, s.getFurniturePurchasePrice());

            try(ResultSet result = ps.executeQuery()){
                while(result.next())
                    list.add(map(result));
            }
        }
        return list;
    }

    public int updateSupplyment(SupplymentClass s) throws Exception, SQLException{

        String sql = "UPDATE SUPPLYMENT SET supplier_id = ?, furniture_id = ?, warehouse_id = ?, request_date = ?, "
                   + "supply_date = ?, supplied_color = ?, supplied_size = ?, supplied_quantity = ?, "
                   + "furniture_purchase_price = ? WHERE supplyment_id = ?";

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){

            ps.setInt(1, s.getSupplierId());
            ps.setInt(2, s.getFurnitureId());
            ps.setInt(3, s.getWarehouseId());
            if(s.getRequestDate() == null)
                ps.setNull(4, java.sql.Types.DATE);
            else ps.setDate(4, java.sql.Date.valueOf(s.getRequestDate()));
            if(s.getSupplyDate() == null)
                ps.setNull(5, java.sql.Types.DATE);
            else ps.setDate(5, java.sql.Date.valueOf(s.getSupplyDate()));
            ps.setString(6, s.getSuppliedColor());
            ps.setString(7, s.getSuppliedSize());
            ps.setInt(8, s.getSuppliedQuantity());
            ps.setBigDecimal(9, s.getFurniturePurchasePrice());
            ps.setInt(10, s.getSupplymentId());

            return ps.executeUpdate();
        }
    }

    public int deleteSupplyment(int id) throws SQLException, Exception{

        String sql = "DELETE FROM SUPPLYMENT WHERE supplyment_id = ?";

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){

            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }
}