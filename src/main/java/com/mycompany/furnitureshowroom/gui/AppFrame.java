package com.mycompany.furnitureshowroom.gui;

import com.mycompany.furnitureshowroom.classes.EmployeeClass;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class AppFrame extends JFrame {

    public AppFrame() {
        setTitle("Furniture Showroom");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1200, 700));
        setExtendedState(MAXIMIZED_BOTH);
        showLogin();
    }

    public void showLogin(){
        setContentPane(new LoginPanel(this::onLogin));
        revalidate();
        repaint();
    }

    private void onLogin(EmployeeClass e){

        javax.swing.JPanel dashboard;

        if ("Manager".equals(e.getEmployeeType())) {
            dashboard = new ManagerDashboardPanel(this::showLogin);
        }
        else if ("Supplyment Accountant".equals(e.getExtra1())) {
            PurchasingDashboardPanel p = new PurchasingDashboardPanel();
            p.setOnLogout(this::showLogin);
            dashboard = p;
        }
        else if ("Customer Accountant".equals(e.getExtra1())) {
            OrdersDashboardPanel o = new OrdersDashboardPanel();      // داشبورد صاحبتك (عدّلي الاسم إذا مختلف)
            o.setOnLogout(this::showLogin);
            dashboard = o;
            
        }
        else {
            JOptionPane.showMessageDialog(this, "This account has no dashboard", "Failure", JOptionPane.ERROR_MESSAGE);
            return;
        }

        setContentPane(dashboard);
        revalidate();
        repaint();
    }
}