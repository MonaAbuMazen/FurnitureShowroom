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
                
                SupplierClass s = new SupplierClass();
                s.setSupplierId(result.getInt("supplier_id"));
                s.setSupplierName(result.getString("supplier_name"));
                s.setSupplierPhone(result.getString("supplier_phone"));
                s.setSupplierEmailAddress(result.getString("supplier_email_address"));
                s.setSupplierCity(result.getString("supplier_city"));
                s.setSupplierStreet(result.getString("supplier_street"));
                s.setSupplierTaxNumber(result.getString("supplier_tax_number"));
                
                list.add(s);
                
            }
            
        }
        
        return list;
    }
    
    public void searchSuppliers(SupplierDB s){
        
        
        
    }
    
    public void updateSupplier(SupplierDB s){
        
        
        
    }
    
    public void deleteSupplier(SupplierDB s){
        
        
        
    }
    
}
