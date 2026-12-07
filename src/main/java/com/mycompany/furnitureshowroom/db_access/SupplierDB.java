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
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;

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
    
    public void getAllSuppliers(SupplierClass s){
    
        
        
    }
    
    public void searchSuppliers(SupplierDB s){
        
        
        
    }
    
    public void updateSupplier(SupplierDB s){
        
        
        
    }
    
    public void deleteSupplier(SupplierDB s){
        
        
        
    }
    
}
