package com.mycompany.furnitureshowroom.db_access;

import com.mycompany.furnitureshowroom.classes.WarehouseClass;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;
import java.util.List;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class WarehouseDB {

    private static WarehouseClass map(ResultSet r) throws SQLException {
        return new WarehouseClass(
            r.getInt("warehouse_id"),
            r.getString("warehouse_city"),
            r.getString("warehouse_street"),
            r.getInt("warehouse_building_no"),
            r.getString("warehouse_phone"));
    }

    public void insertWarehouse(WarehouseClass w) throws Exception, SQLException{

        String sql = "INSERT INTO WAREHOUSE (warehouse_city, warehouse_street, warehouse_building_no, warehouse_phone) "
                   + "VALUES (?, ?, ?, ?)";

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){

            ps.setString(1, w.getWarehouseCity());
            ps.setString(2, w.getWarehouseStreet());
            ps.setInt(3, w.getWarehouseBuildingNo());
            ps.setString(4, w.getWarehousePhone());

            ps.executeUpdate();
        }
    }

    public List<WarehouseClass> getAllWarehouses() throws Exception, SQLException{

        String sql = "SELECT * FROM WAREHOUSE ORDER BY warehouse_id";
        List<WarehouseClass> list = new ArrayList<>();

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet result = ps.executeQuery()){

            while(result.next())
                list.add(map(result));
        }
        return list;
    }

    public List<WarehouseClass> searchWarehouse(WarehouseClass w) throws Exception, SQLException{

        String sql = "SELECT * FROM WAREHOUSE WHERE "
                   + "(? = 0 OR warehouse_id = ?) AND "
                   + "(? = '' OR warehouse_city ILIKE '%' || ? || '%') AND "
                   + "(? = '' OR warehouse_street ILIKE '%' || ? || '%') AND "
                   + "(? = 0 OR warehouse_building_no = ?) AND "
                   + "(? = '' OR warehouse_phone = ?) "
                   + "ORDER BY warehouse_id";

        List<WarehouseClass> list = new ArrayList<>();

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){

            ps.setInt(1, w.getWarehouseId());
            ps.setInt(2, w.getWarehouseId());
            ps.setString(3, w.getWarehouseCity());
            ps.setString(4, w.getWarehouseCity());
            ps.setString(5, w.getWarehouseStreet());
            ps.setString(6, w.getWarehouseStreet());
            ps.setInt(7, w.getWarehouseBuildingNo());
            ps.setInt(8, w.getWarehouseBuildingNo());
            ps.setString(9, w.getWarehousePhone());
            ps.setString(10, w.getWarehousePhone());

            try(ResultSet result = ps.executeQuery()){
                while(result.next())
                    list.add(map(result));
            }
        }
        return list;
    }

    public int updateWarehouse(WarehouseClass w) throws Exception, SQLException{

        String sql = "UPDATE WAREHOUSE SET warehouse_city = ?, warehouse_street = ?, "
                   + "warehouse_building_no = ?, warehouse_phone = ? WHERE warehouse_id = ?";

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){

            ps.setString(1, w.getWarehouseCity());
            ps.setString(2, w.getWarehouseStreet());
            ps.setInt(3, w.getWarehouseBuildingNo());
            ps.setString(4, w.getWarehousePhone());
            ps.setInt(5, w.getWarehouseId());

            return ps.executeUpdate();
        }
    }

    public int deleteWarehouse(int id) throws Exception, SQLException{

        String sql = "DELETE FROM WAREHOUSE WHERE warehouse_id = ?";

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){

            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }
}