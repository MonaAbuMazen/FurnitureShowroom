
package com.mycompany.furnitureshowroom.jdbc;


import java.sql.Connection;
import java.sql.DriverManager;

public class JDBConnection {
 
    private static final String URL = "jdbc:postgresql://localhost:5432/showroom";
    private static final String USER = "showroom_user";
    private static final String PASSWORD = "1234";
    
    public static Connection getConnection()throws Exception{
            
            return DriverManager.getConnection(URL, USER, PASSWORD);

    }
    
}
