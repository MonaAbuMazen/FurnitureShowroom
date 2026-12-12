/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.classes;

import java.sql.SQLException;

/**
 *
 * @author Home
 */
public class Validator {
    
     public static void checkLength(String value, int max, String name){

        if(value.length() > max)
            throw new IllegalArgumentException(name + " is too long (maximum " + max + " characters)");

        // بنستعديه بالسيتر بعد ما فحص النل والماتشينغ وطبعا بالبانل تمسكه كاتش وممكن نضيف في كاتش الاس كيو ال انه 
        // if ("22001".equals(ex.getSQLState()))
                //JOptionPane.showMessageDialog(this, "A value is too long", "Failure", JOptionPane.ERROR_MESSAGE);
            
        
    }
    
}