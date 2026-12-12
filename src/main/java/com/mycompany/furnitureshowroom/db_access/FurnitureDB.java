/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.db_access;
import com.mycompany.furnitureshowroom.classes.FurnitureClass;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Home
 */
public class FurnitureDB {
 
    public List<FurnitureClass> getAllFurniture() throws Exception{
        
        String sql = "SELECT * FROM FURNITURE ORDER BY furniture_id";
        List<FurnitureClass> list = new ArrayList<>();
        
        try(Connection c = new JDBConnection().getConnection();
                PreparedStatement ps = c.prepareStatement(sql);
                ResultSet result = ps.executeQuery();){            
            
            while(result.next()){
                
            FurnitureClass f = new FurnitureClass(result.getInt("furniture_id")
                                                , result.getString("furniture_category")
                                                , result.getString("furniture_section"));               
                
            list.add(f);
            
            }
                        
        }
        
        return list;
                
    }
    
    public void addFurniture(FurnitureClass f) throws Exception, SQLException{
        
        String sql = "INSERT INTO FURNITURE (furniture_category, furniture_section) values(?, ?)";
        
        try(Connection c = new JDBConnection().getConnection();
                PreparedStatement ps = c.prepareStatement(sql)){
            
            ps.setString(1, f.getFurnitureCategory());
            ps.setString(2, f.getFurnitureSection());
            
            ps.executeUpdate();
            
        }
        
    }
    
}
