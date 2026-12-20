
package com.mycompany.furnitureshowroom.gui;

import com.mycompany.furnitureshowroom.jdbc.JDBConnection;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Component;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

public class OrdersDashboardPanel extends JPanel {

    // Shared colors from UITheme
private static final Color DARK_BROWN = UITheme.DARK_BROWN; //final cuz we want these exact colors for all panels.
private static final Color BACKGROUND = UITheme.BACKGROUND;
private static final Color TEXT_COLOR = UITheme.TEXT_COLOR;

// CardLayout for dashboard navigation
private final CardLayout cardLayout = new CardLayout();  //final cuz we need only one cardlayout in our dashboard.
private final JPanel pagesContainer = new JPanel(cardLayout); //which contains the 3 panels./It's final cuz we need the same one for everything.
private OrdersPanel ordersPanel;
private OrderFormPanel orderFormPanel;

// Page title
private final JLabel pageTitle = new JLabel("Orders");

private Runnable onLogout;

// Sidebar buttons
private JButton ordersButton;  //we chose them not final cuz we wanna add them an a method later.
private JButton installmentsButton;
private JButton deliveriesButton;
private JButton invoiceButton;
private JButton activeButton;

  public OrdersDashboardPanel() {

    setLayout(new BorderLayout());
    setBackground(BACKGROUND);

    add(createSideBar(), BorderLayout.WEST);
    add(createContentArea(), BorderLayout.CENTER);
}
  
private JPanel createSideBar() {

    JPanel sidebar = new JPanel();
    sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

    sidebar.setPreferredSize(new Dimension(240, 0));
    sidebar.setBackground(DARK_BROWN);

    sidebar.setBorder(
        BorderFactory.createEmptyBorder(45, 12, 25, 12)
    );

    // Logo
    JLabel logo = new JLabel("Furniture Showroom");
    logo.setForeground(Color.WHITE);
    logo.setFont(new Font("serif", Font.PLAIN, 23));
    logo.setAlignmentX(Component.LEFT_ALIGNMENT);

    sidebar.add(logo);
    sidebar.add(Box.createVerticalStrut(35));

    // Separator
    JPanel separator = new JPanel();
    separator.setBackground(UITheme.LIGHT_BEIGE);
    separator.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
    separator.setAlignmentX(Component.LEFT_ALIGNMENT);

    sidebar.add(separator);
    sidebar.add(Box.createVerticalStrut(35));

    // Navigation buttons
    ordersButton = createMenuButton("Orders");
    installmentsButton = createMenuButton("Installments");
    deliveriesButton = createMenuButton("Deliveries");

    sidebar.add(ordersButton);
    sidebar.add(Box.createVerticalStrut(10));

    sidebar.add(installmentsButton);
    sidebar.add(Box.createVerticalStrut(10));

    sidebar.add(deliveriesButton);
    sidebar.add(Box.createVerticalStrut(10));
    
    invoiceButton = createMenuButton("Print Invoice");
    sidebar.add(invoiceButton);
    
    sidebar.add(Box.createVerticalGlue());
    
    JButton logoutButton = createMenuButton("Log out");
        logoutButton.addActionListener(e -> {
            if (onLogout != null)
                onLogout.run();
        });
        sidebar.add(logoutButton);
    
    // Button actions
    ordersButton.addActionListener(e ->
        showCard("orders", "Orders")
    );

    installmentsButton.addActionListener(e ->
        showCard("installments", "Installments")
    );

    deliveriesButton.addActionListener(e ->
        showCard("deliveries", "Deliveries")
    );

    invoiceButton.addActionListener(e -> showOrderInvoice());
    setActiveButton(ordersButton);

    return sidebar;
}

private JButton createMenuButton(String text) {

    JButton button = new JButton(text);

    button.setFont(new Font("serif", Font.BOLD, 19));
    button.setForeground(Color.WHITE);
    button.setBackground(DARK_BROWN);

    button.setFocusPainted(false);
    button.setBorderPainted(false);
    button.setContentAreaFilled(true);

    button.setHorizontalAlignment(SwingConstants.LEFT);

    button.setBorder(
        BorderFactory.createEmptyBorder(12, 22, 12, 10)
    );

    button.setPreferredSize(new Dimension(215, 58));
    button.setMaximumSize(new Dimension(215, 58));

    button.setAlignmentX(Component.LEFT_ALIGNMENT);

    return button;
}

private void setActiveButton(JButton selectedButton) { 

    if (activeButton != null) {                 //if there is a selected button already -> display it.

        activeButton.setBackground(DARK_BROWN);
        activeButton.setForeground(Color.WHITE);

    }

    activeButton = selectedButton;              //make this selected button as the active one.

    activeButton.setBackground(BACKGROUND);
    activeButton.setForeground(TEXT_COLOR);

}

private JPanel createContentArea() {

    JPanel contentArea = new JPanel(new BorderLayout(0, 15));
    contentArea.setBackground(BACKGROUND);

    contentArea.setBorder(
        BorderFactory.createEmptyBorder(20, 25, 20, 25)
    );

    // Page title
    pageTitle.setFont(new Font("serif", Font.BOLD, 34));
    pageTitle.setForeground(TEXT_COLOR);

    contentArea.add(pageTitle, BorderLayout.NORTH);

    // Pages container
    pagesContainer.setBackground(BACKGROUND);

  // Create the Orders page
ordersPanel = new OrdersPanel(
        () -> openOrderForm(OrderFormPanel.Mode.ADD, null),

        orderId -> openOrderForm(
                OrderFormPanel.Mode.VIEW, orderId),

        orderId -> openOrderForm(
                OrderFormPanel.Mode.EDIT, orderId)
);

// Register the Orders page
pagesContainer.add(ordersPanel, "orders");

    pagesContainer.add(
        new InstallmentsPanel(),
        "installments"
);

    pagesContainer.add(
    new DeliveriesPanel(),
    "deliveries"
);

    contentArea.add(pagesContainer, BorderLayout.CENTER);

    return contentArea;
}

private void openOrderForm(
        OrderFormPanel.Mode mode,
        Integer selectedOrderId) {

    if (orderFormPanel != null) {
        pagesContainer.remove(orderFormPanel);
    }

    String title;

    if (mode == OrderFormPanel.Mode.ADD) {
        title = "New Order";

    } else if (mode == OrderFormPanel.Mode.VIEW) {
        title = "Order Details";

    } else {
        title = "Edit Order";
    }

    orderFormPanel = new OrderFormPanel(
            mode,
            selectedOrderId,
            () -> showCard("orders", "Orders")
    );

    pagesContainer.add(orderFormPanel, "orderForm");

    pagesContainer.revalidate();
    pagesContainer.repaint();

    showCard("orderForm", title);
}

private JPanel createPlaceholderPage(String pageName) {

    JPanel panel = new JPanel(new BorderLayout());

    UITheme.styleCard(panel);

    JLabel label = new JLabel(pageName, SwingConstants.CENTER);
    UITheme.styleLabel(label);

    panel.add(label, BorderLayout.CENTER);

    return panel;
}

private void showCard(String cardName, String title) {

    cardLayout.show(pagesContainer, cardName);

    pageTitle.setText(title);

    if (cardName.equals("orders")) {
        setActiveButton(ordersButton);
    }

    else if (cardName.equals("installments")) {
        setActiveButton(installmentsButton);
    }

    else if (cardName.equals("deliveries")) {
        setActiveButton(deliveriesButton);
    }
    
}

public void setOnLogout(Runnable onLogout){
        this.onLogout = onLogout;
    
}

private void showOrderInvoice() {
    String input = JOptionPane.showInputDialog(this, "Enter Order ID:");
    if (input == null || input.isBlank()) {
        return;
    }

    final int orderId;
    try {
        orderId = Integer.parseInt(input.trim());
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Invalid Order ID.");
        return;
    }

    invoiceButton.setEnabled(false);

    new SwingWorker<JasperPrint, Void>() {
        @Override
        protected JasperPrint doInBackground() throws Exception {
            try (InputStream is = getClass().getResourceAsStream("/reports/order_invoice.jrxml")) {
                if (is == null) {
                    throw new IllegalStateException("Missing /reports/order_invoice.jrxml");
                }
                JasperReport report = JasperCompileManager.compileReport(is);
                try (Connection conn = JDBConnection.getConnection())  {
                    Map<String, Object> params = new HashMap<>();
                    params.put("order_id", orderId);
                    return JasperFillManager.fillReport(report, params, conn);
                }
            }
        }

        @Override
        protected void done() {
            invoiceButton.setEnabled(true);
            try {
                JasperPrint print = get();
                JasperViewer viewer = new JasperViewer(print, false);
                viewer.setTitle("Invoice #" + orderId);
                viewer.setVisible(true);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(
                        OrdersDashboardPanel.this,
                        "Invoice error:\n" + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }.execute();
}

}