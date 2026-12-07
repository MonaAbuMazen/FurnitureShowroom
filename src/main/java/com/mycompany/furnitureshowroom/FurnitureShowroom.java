/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.furnitureshowroom;

/**
 *
 * @author Home
 */

import com.mycompany.furnitureshowroom.gui.MainFrame;
import com.mycompany.furnitureshowroom.db_access.SupplierDB;
import com.mycompany.furnitureshowroom.classes.SupplierClass;


import javax.swing.SwingUtilities;

public class FurnitureShowroom {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));

        /*try{
        for(SupplierClass s : SupplierDB.getAllSuppliers())
            System.out.println(s.getSupplierId() + " " + s.getSupplierName());
    
        }
        
        catch(Exception ex){
            ex.printStackTrace();
        }*/
        
    }
}
