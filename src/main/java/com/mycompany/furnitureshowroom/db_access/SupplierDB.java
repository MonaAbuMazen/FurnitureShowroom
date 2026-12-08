/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.db_access;

/**
 *
 * @author Home
 */

import com.mycompany.furnitureshowroom.classes.SupplierClass;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;
import java.util.List;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class SupplierDB {
    
    public static void insertSupplier(SupplierClass s) throws Exception, SQLException{
        
        String sql = "INSERT INTO SUPPLIER (supplier_name, supplier_phone, supplier_email_address, "
                   + "supplier_city, supplier_street, supplier_tax_number) "
                   + "VALUES(?, ?, ?, ?, ?, ?)";
        
        try(Connection c = new JDBConnection().getConnection()){
            
            PreparedStatement prepSt = c.prepareStatement(sql);
                        
            prepSt.setString(1, s.getSupplierName());
            prepSt.setString(2, s.getSupplierPhone());
            prepSt.setString(3, s.getSupplierEmailAddress());
            prepSt.setString(4, s.getSupplierCity());
            prepSt.setString(5, s.getSupplierStreet());
            prepSt.setString(6, s.getSupplierTaxNumber());
            
            prepSt.executeUpdate();
            
        } 
        
    }
    
    public static List<SupplierClass> getAllSuppliers() throws Exception, SQLException{
    
        List<SupplierClass> list = new ArrayList<>();
        
        String sql = "SELECT * FROM SUPPLIER ORDER BY supplier_id asc";
        
        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet result = ps.executeQuery();){
            
            while(result.next()){
                
                SupplierClass s = new SupplierClass(result.getInt("supplier_id"), result.getString("supplier_name")
                , result.getString("supplier_phone"), result.getString("supplier_email_address")
                , result.getString("supplier_city"), result.getString("supplier_street"), result.getString("supplier_tax_number"));
                
                list.add(s);
                
            }
            
        }
        
        return list;
    }
    
    public List<SupplierClass> searchSuppliers(SupplierClass s) throws Exception, SQLException{
        
        List<SupplierClass> list = new ArrayList<>();
        
        String sql = "SELECT * FROM SUPPLIER WHERE "
                      + "(? = 0 OR supplier_id = ?) AND "
                      + "(? = '' OR supplier_name ILIKE '%' || ? || '%') AND "
                      + "(? = '' OR supplier_phone = ?) AND "
                      + "(? = '' OR supplier_email_address ILIKE '%' || ? || '%') AND "
                      + "(? = '' OR supplier_city ILIKE '%' || ? || '%') AND "
                      + "(? = '' OR supplier_street ILIKE '%' || ? || '%') AND "
                      + "(? = '' OR supplier_tax_number = ?) "
                      + "ORDER BY supplier_id asc";
         
        try(Connection c = new JDBConnection().getConnection();
                PreparedStatement ps = c.prepareStatement(sql);){
            
            ps.setInt(1, s.getSupplierId());
            ps.setInt(2, s.getSupplierId());
            
            String[] columns = {s.getSupplierName(), s.getSupplierPhone(), s.getSupplierEmailAddress()
                              , s.getSupplierCity(), s.getSupplierStreet(), s.getSupplierTaxNumber()};
            
            for(int i = 0; i < columns.length; i++){
                
                ps.setString(3 + 2*i, columns[i]);
                ps.setString(4 + 2*i, columns[i]);
                
            }
            
            ResultSet result = ps.executeQuery();
            
            while(result.next()){
                
                SupplierClass sup = new SupplierClass();
                sup.setSupplierId(result.getInt("supplier_id"));
                sup.setSupplierName(result.getString("supplier_name"));
                sup.setSupplierPhone(result.getString("supplier_phone"));
                sup.setSupplierEmailAddress(result.getString("supplier_email_address"));
                sup.setSupplierCity(result.getString("supplier_city"));
                sup.setSupplierStreet(result.getString("supplier_street"));
                sup.setSupplierTaxNumber(result.getString("supplier_tax_number"));
                
                list.add(sup);
                
            }
            
            return list;
            
        }
        
    }
    
    public void updateSupplier(SupplierClass s) throws Exception, SQLException{
        
        String sql = "UPDATE SUPPLIER SET supplier_name = ?, supplier_phone = ?, supplier_email_address = ?"
                   + ", supplier_city = ?, supplier_street = ?, supplier_tax_number = ? WHERE supplier_id = ?";
        
        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){
            
            ps.setString(1, s.getSupplierName());
            ps.setString(2, s.getSupplierPhone());
            ps.setString(3, s.getSupplierEmailAddress());
            ps.setString(4, s.getSupplierCity());
            ps.setString(5, s.getSupplierStreet());
            ps.setString(6, s.getSupplierTaxNumber());
            ps.setInt(7, s.getSupplierId());
            
            ps.executeUpdate();
            
        }
        
    }
    
    public void deleteSupplier(int id) throws SQLException, Exception{
        
        String sql = "DELETE FROM SUPPLIER WHERE supplier_id = ?";
        
        try(Connection c = new JDBConnection().getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            
            ps.setInt(1, id);
            ps.executeUpdate();
            
        }
        
    }
    
}
