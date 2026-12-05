/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.jdbc;

/**
 *
 * @author Home
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class JDBConnection {
 
    private static final String URL = "jdbc:postgresql://localhost:5432/showroom";
    private static final String USER = "showroom_user";
    private static final String PASSWORD = "1234";
    
    public static Connection getConnection()throws Exception{
            
            return DriverManager.getConnection(URL, USER, PASSWORD);

    }
    
}
