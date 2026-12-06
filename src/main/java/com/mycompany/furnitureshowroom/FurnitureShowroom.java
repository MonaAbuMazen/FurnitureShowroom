/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.furnitureshowroom;

/**
 *
 * @author Home
 */

import com.mycompany.furnitureshowroom.gui.MainFrame;
import javax.swing.SwingUtilities;

public class FurnitureShowroom {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));

    }
}
