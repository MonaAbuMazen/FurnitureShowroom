/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.furnitureshowroom;

/**
 *
 * @author Home
 */

import com.mycompany.furnitureshowroom.gui.PurchasingDashboardPanel;
import com.mycompany.furnitureshowroom.db_access.SupplierDB;
import com.mycompany.furnitureshowroom.classes.SupplierClass;
import com.mycompany.furnitureshowroom.gui.AppFrame;
import com.mycompany.furnitureshowroom.gui.OrdersDashboardPanel;
import com.mycompany.furnitureshowroom.gui.UITheme;


import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class FurnitureShowroom {

    public static void main(String[] args) {
        
        com.formdev.flatlaf.FlatLightLaf.setup();
         
        UIManager.put("Button.arc", 8);       
        UIManager.put("Component.arc", 8);
        UIManager.put("TextComponent.arc", 8);
        UIManager.put("ScrollBar.thumbArc", 999);
        UIManager.put("ScrollBar.thumbInsets", new java.awt.Insets(2, 2, 2, 2));
        UIManager.put("Component.focusColor", UITheme.ACTIVE_BROWN);
        UIManager.put("Component.focusedBorderColor", UITheme.DARK_BROWN);
        UIManager.put("Button.default.background", UITheme.DARK_BROWN);
        UIManager.put("Component.borderColor", UITheme.ACTIVE_BROWN);

        
       java.awt.EventQueue.invokeLater(() -> new AppFrame().setVisible(true));
        
    }
}
