/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.db_access;

/**
 *
 * @author Home
 */

import com.mycompany.furnitureshowroom.classes.SupplymentClass;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;
import java.util.List;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.math.BigDecimal;


public class SupplymentDB {
    
    public static void insertSupplyment(SupplymentClass s) throws Exception, SQLException{
        
        String sql = "INSERT INTO SUPPLYMENT (supplier_id, furniture_id, "
                   + "request_date, supply_date, supplied_color, supplied_size, supplied_quantity, furniture_purchase_price) "
                   + "VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
        
        try(Connection c = new JDBConnection().getConnection();
                PreparedStatement ps = c.prepareStatement(sql);){
            
                        
            ps.setInt(1, s.getSupplierId());
            ps.setInt(2, s.getFurnitureId());
            if(s.getRequestDate() == null)
                ps.setNull(3, java.sql.Types.DATE);
            else ps.setDate(3, java.sql.Date.valueOf(s.getRequestDate()));
            if(s.getSupplyDate() == null)
                ps.setNull(4, java.sql.Types.DATE);
            else ps.setDate(4, java.sql.Date.valueOf(s.getSupplyDate()));            
            ps.setString(5, s.getSuppliedColor());
            ps.setString(6, s.getSuppliedSize());
            ps.setInt(7, s.getSuppliedQuantity());
            ps.setBigDecimal(8, s.getFurniturePurchasePrice());
            
            ps.executeUpdate();
            
        }
        
    }
        
    public static List<SupplymentClass> getAllSupplyments() throws Exception, SQLException{

        List<SupplymentClass> list = new ArrayList<>();

        String sql = "SELECT * FROM SUPPLYMENT ORDER BY supplyment_id asc";

        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet result = ps.executeQuery();){

            while(result.next()){

                SupplymentClass s = new SupplymentClass(
                  result.getInt("supplyment_id"), result.getInt("supplier_id"), result.getInt("furniture_id")
                , result.getDate("request_date") == null ? null : result.getDate("request_date").toLocalDate()
                , result.getDate("supply_date") == null ? null : result.getDate("supply_date").toLocalDate()
                , result.getString("supplied_color"), result.getString("supplied_size"), result.getInt("supplied_quantity")
                , result.getBigDecimal("furniture_purchase_price"));

                list.add(s);

            }

        }

        return list;
        
    }
        
    public List<SupplymentClass> searchSupplyments(SupplymentClass s) throws Exception, SQLException{
        
        List<SupplymentClass> list = new ArrayList<>();
        
        String sql = "SELECT * FROM SUPPLYMENT WHERE "
                      + "(? = 0 OR supplyment_id = ?) AND "
                      + "(? = 0 OR supplier_id = ?) AND "
                      + "(? = 0 OR furniture_id = ?) AND "
                      + "(?::date IS NULL OR request_date = ?::date) AND "
                      + "(?::date IS NULL OR supply_date = ?::date) AND "
                      + "(? = '' OR supplied_color ILIKE '%' || ? || '%') AND "
                      + "(? = '' OR supplied_size ILIKE '%' || ? || '%') AND "                
                      + "(? = 0 OR supplied_quantity = ?) AND "
                      + "(?::numeric IS NULL OR furniture_purchase_price = ?::numeric) "                
                      + "ORDER BY supplyment_id asc";
         
        try(Connection c = new JDBConnection().getConnection();
                PreparedStatement ps = c.prepareStatement(sql);){
            
            ps.setInt(1, s.getSupplymentId());
            ps.setInt(2, s.getSupplymentId());
            ps.setInt(3, s.getSupplierId());
            ps.setInt(4, s.getSupplierId());
            ps.setInt(5, s.getFurnitureId());
            ps.setInt(6, s.getFurnitureId());
            if(s.getRequestDate() == null){
                
                ps.setNull(7, java.sql.Types.DATE);
                ps.setNull(8, java.sql.Types.DATE);    
            
            }
            else{ 
                
                ps.setDate(7, java.sql.Date.valueOf(s.getRequestDate()));
                ps.setDate(8, java.sql.Date.valueOf(s.getRequestDate()));
            
            }
            if(s.getSupplyDate() == null){
            
                ps.setNull(9, java.sql.Types.DATE);
                ps.setNull(10, java.sql.Types.DATE);
            
            }

            else{ 
            
                ps.setDate(9, java.sql.Date.valueOf(s.getSupplyDate()));
                ps.setDate(10, java.sql.Date.valueOf(s.getSupplyDate()));
            
            }
            ps.setString(11, s.getSuppliedColor());
            ps.setString(12, s.getSuppliedColor());
            ps.setString(13, s.getSuppliedSize());
            ps.setString(14, s.getSuppliedSize());
            ps.setInt(15, s.getSuppliedQuantity());
            ps.setInt(16, s.getSuppliedQuantity());
            ps.setBigDecimal(17, s.getFurniturePurchasePrice());
            ps.setBigDecimal(18, s.getFurniturePurchasePrice());
            
            ResultSet result = ps.executeQuery();
            
            while(result.next()){
                
                SupplymentClass sup = new SupplymentClass(result.getInt("supplyment_id"), result.getInt("supplier_id")
                    , result.getInt("furniture_id"), result.getDate("request_date") == null ? null : result.getDate("request_date").toLocalDate()
                    , result.getDate("supply_date") == null ? null : result.getDate("supply_date").toLocalDate()
                    , result.getString("supplied_color"), result.getString("supplied_size")
                    , result.getInt("supplied_quantity"), result.getBigDecimal("furniture_purchase_price"));
                
                list.add(sup);
                
            }
            
            return list;
            
        }
        
    }  
    
    public int updateSupplyment(SupplymentClass s) throws Exception, SQLException{
        
        String sql = "UPDATE SUPPLYMENT SET supplier_id = ?, furniture_id = ?, request_date = ?"
                   + ", supply_date = ?, supplied_color = ?, supplied_size = ?, supplied_quantity = ?"
                   + ", furniture_purchase_price = ? WHERE supplyment_id = ?";
        
        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){
            
            ps.setInt(1, s.getSupplierId());
            ps.setInt(2, s.getFurnitureId());
            if(s.getRequestDate() == null)
                ps.setNull(3, java.sql.Types.DATE);
            else ps.setDate(3, java.sql.Date.valueOf(s.getRequestDate()));
            if(s.getSupplyDate() == null)
                ps.setNull(4, java.sql.Types.DATE);
            else ps.setDate(4, java.sql.Date.valueOf(s.getSupplyDate()));
            ps.setString(5, s.getSuppliedColor());
            ps.setString(6, s.getSuppliedSize());
            ps.setInt(7, s.getSuppliedQuantity());
            ps.setBigDecimal(8, s.getFurniturePurchasePrice());
            ps.setInt(9, s.getSupplymentId());
            
            int foundrow = ps.executeUpdate();
            return foundrow;
        }
        
    }
    
    public int deleteSupplyment(int id) throws SQLException, Exception{
        
        String sql = "DELETE FROM SUPPLYMENT WHERE supplyment_id = ?";
        
        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            
            ps.setInt(1, id);
            int foundrow = ps.executeUpdate();
            return foundrow;
            
        }
        
    }
        
}
