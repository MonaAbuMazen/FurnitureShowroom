package com.mycompany.furnitureshowroom.gui;

import java.awt.CardLayout;
import javax.swing.*;

public class MainFrame extends JFrame {

    private final CardLayout cards = new CardLayout();
    private final JPanel container = new JPanel(cards);
    private final LoginPanel loginPanel;

    public MainFrame() {
        setTitle("Furniture Showroom");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1400, 800);
        setLocationRelativeTo(null);

        loginPanel = new LoginPanel(this::handleLogin);
        container.add(loginPanel, "login");
        container.add(new PurchasingDashboardPanel(), "purchasing");
        // container.add(new OrdersDashboardPanel(), "sales");   // لما زميلتك تحوّلها

        setContentPane(container);
        cards.show(container, "login");
    }

    private void handleLogin(String username, String password) {
        // مؤقتاً (قبل جدول الموظفين): أسماء ثابتة للتجربة
        /*if (username.equals("purchasing") && password.equals("1234")) {
            cards.show(container, "purchasing");
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password",
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
        }*/
         
       
        
    }
}