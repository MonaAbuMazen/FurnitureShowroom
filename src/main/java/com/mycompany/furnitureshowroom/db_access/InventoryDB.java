package com.mycompany.furnitureshowroom.db_access;

import com.mycompany.furnitureshowroom.classes.InventoryClass;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InventoryDB {

    private static final String BASE = "SELECT i.inventory_id, i.furniture_id, f.furniture_category, f.furniture_section, i.warehouse_id, "
      + "i.inventory_color, i.inventory_size, i.inventory_selling_price, "
      + "COALESCE((SELECT SUM(s.supplied_quantity) FROM SUPPLYMENT s "
      + "           WHERE s.furniture_id = i.furniture_id AND s.warehouse_id = i.warehouse_id "
      + "             AND s.supplied_color = i.inventory_color AND s.supplied_size = i.inventory_size), 0) "
      + "- COALESCE((SELECT SUM(o.ordered_quantity) FROM ORDER_DETAILS o "
      + "           WHERE o.furniture_id = i.furniture_id AND o.warehouse_id = i.warehouse_id "
      + "             AND o.ordered_color = i.inventory_color AND o.ordered_size = i.inventory_size), 0) "
      + "AS current_quantity "
      + "FROM INVENTORY i JOIN FURNITURE f ON f.furniture_id = i.furniture_id ";

    private static InventoryClass map(ResultSet r) throws SQLException {
        
        return new InventoryClass(
            r.getInt("inventory_id"), r.getInt("furniture_id"),
            r.getString("furniture_category"), r.getString("furniture_section"),
            r.getInt("warehouse_id"), r.getString("inventory_color"), r.getString("inventory_size"),
            r.getBigDecimal("inventory_selling_price"), r.getInt("current_quantity"));
    
    }

    public List<InventoryClass> getAllInventory() throws Exception, SQLException {

        List<InventoryClass> list = new ArrayList<>();

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(BASE + "ORDER BY i.inventory_id");
            ResultSet r = ps.executeQuery()){

            while(r.next())
                list.add(map(r));
        }
        return list;
    
    }

    public List<InventoryClass> searchInventory(int supplymentId, int furnitureId, int warehouseId,
                                                String color, String size) throws Exception, SQLException {

        String sql = BASE + "WHERE "
            + "(? = 0 OR EXISTS (SELECT 1 FROM SUPPLYMENT sp WHERE sp.supplyment_id = ? "
            + "                  AND sp.furniture_id = i.furniture_id AND sp.warehouse_id = i.warehouse_id "
            + "                  AND sp.supplied_color = i.inventory_color AND sp.supplied_size = i.inventory_size)) AND "
            + "(? = 0 OR i.furniture_id = ?) AND "
            + "(? = 0 OR i.warehouse_id = ?) AND "
            + "(? = '' OR i.inventory_color = ?) AND "
            + "(? = '' OR i.inventory_size = ?) "
            + "ORDER BY i.inventory_id";

        List<InventoryClass> list = new ArrayList<>();

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){

            ps.setInt(1, supplymentId);
            ps.setInt(2, supplymentId);
            ps.setInt(3, furnitureId);
            ps.setInt(4, furnitureId);
            ps.setInt(5, warehouseId);
            ps.setInt(6, warehouseId);
            ps.setString(7, color);
            ps.setString(8, color);
            ps.setString(9, size);
            ps.setString(10, size);

            try(ResultSet r = ps.executeQuery()){
                
                while(r.next())
                    list.add(map(r));
            
            }
        }
        
        return list;
    
    }

    public int updateSellingPrice(int inventoryId, int price) throws Exception, SQLException {

        String sql = "UPDATE INVENTORY SET inventory_selling_price = ? WHERE inventory_id = ?";

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){

            ps.setInt(1, price);
            ps.setInt(2, inventoryId);
            return ps.executeUpdate();
        }
    }

    // قيم الكومبوهات
    public List<Integer> getSupplymentIds() throws Exception, SQLException {
        List<Integer> list = new ArrayList<>();
        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement("SELECT supplyment_id FROM SUPPLYMENT ORDER BY supplyment_id");
            ResultSet r = ps.executeQuery()){
            while(r.next()) list.add(r.getInt(1));
        }
        return list;
    }

    public List<String> getColors() throws Exception, SQLException {
        return distinct("SELECT DISTINCT inventory_color FROM INVENTORY ORDER BY inventory_color");
    }

    public List<String> getSizes() throws Exception, SQLException {
        return distinct("SELECT DISTINCT inventory_size FROM INVENTORY ORDER BY inventory_size");
    }

    private List<String> distinct(String sql) throws Exception, SQLException {
        List<String> list = new ArrayList<>();
        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet r = ps.executeQuery()){
            while(r.next()) list.add(r.getString(1));
        }
        return list;
    }
}