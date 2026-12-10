
package com.mycompany.furnitureshowroom.gui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Component;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class OrdersDashboardFrame extends JFrame {

    // Colors
    private final Color DARK_BROWN = new Color(80, 58, 43);
    private final Color ACTIVE_BROWN = new Color(145, 108, 75);
    private final Color BACKGROUND = new Color(247, 244, 237);
    private final Color TEXT_COLOR = new Color(65, 49, 37);

    // CardLayout for switching between pages
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel cardsPanel = new JPanel(cardLayout);

    // Page title
    private final JLabel pageTitle = new JLabel("Orders");

    // Currently selected navigation button
    private JButton activeButton;

    public OrdersDashboardFrame() {

        setTitle("Furniture Showroom");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(1200, 750);
        setMinimumSize(new Dimension(1000, 650));
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND);

        setContentPane(mainPanel);

        mainPanel.add(createSidebar(), BorderLayout.WEST);
        mainPanel.add(createMainArea(), BorderLayout.CENTER);

        showPage("orders", "Orders", activeButton);
    }

    // Creates the left sidebar
    private JPanel createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(DARK_BROWN);

        sidebar.setBorder(
            new EmptyBorder(28, 18, 24, 18)
        );

        JLabel logo = new JLabel("FURNITURE");
        logo.setFont(new Font("SansSerif", Font.BOLD, 22));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(45));

        // Orders button
        JButton ordersButton = createNavButton("Orders");
        activeButton = ordersButton;
        sidebar.add(ordersButton);

        ordersButton.addActionListener(e ->
            showPage("orders", "Orders", ordersButton)
        );

        // Installments button
        JButton installmentsButton = createNavButton("Installments");
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(installmentsButton);

        installmentsButton.addActionListener(e ->
            showPage("installments", "Installments", installmentsButton)
        );

        // Deliveries button
        JButton deliveriesButton = createNavButton("Deliveries");
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(deliveriesButton);

        deliveriesButton.addActionListener(e ->
            showPage("deliveries", "Deliveries", deliveriesButton)
        );

        return sidebar;
    }

    // Creates a navigation button
    private JButton createNavButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("SansSerif", Font.PLAIN, 15));
        button.setForeground(Color.WHITE);
        button.setBackground(DARK_BROWN);

        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        button.setPreferredSize(new Dimension(194, 48));

        button.setBorder(new EmptyBorder(12, 14, 12, 14));
        button.setFocusPainted(false);
        button.setOpaque(true);

        return button;
    }

    // Creates the main content area
    private JPanel createMainArea() {

        JPanel mainArea = new JPanel(new BorderLayout());
        mainArea.setBackground(BACKGROUND);

        // Top header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BACKGROUND);
        header.setBorder(
            new EmptyBorder(28, 35, 15, 35)
        );

        pageTitle.setFont(new Font("SansSerif", Font.BOLD, 26));
        pageTitle.setForeground(TEXT_COLOR);

        header.add(pageTitle, BorderLayout.WEST);

        // Pages container
        cardsPanel.setBackground(BACKGROUND);

       cardsPanel.add( new OrdersPanel(),"orders");

        cardsPanel.add(
            createPlaceholderPage("Installments page"),
            "installments"
        );

        cardsPanel.add(
            createPlaceholderPage("Deliveries page"),
            "deliveries"
        );

        JPanel contentWrapper = new JPanel(new BorderLayout());
        contentWrapper.setBackground(BACKGROUND);
        contentWrapper.setBorder(
            new EmptyBorder(10, 35, 30, 35)
        );

        contentWrapper.add(cardsPanel, BorderLayout.CENTER);

        mainArea.add(header, BorderLayout.NORTH);
        mainArea.add(contentWrapper, BorderLayout.CENTER);

        return mainArea;
    }

    // Temporary page until we build its actual contents
    private JPanel createPlaceholderPage(String pageName) {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(
            new LineBorder(new Color(226, 218, 206), 1)
        );

        JLabel label = new JLabel(pageName, SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.PLAIN, 20));
        label.setForeground(TEXT_COLOR);

        panel.add(label, BorderLayout.CENTER);

        return panel;
    }

    // Switches between pages
    private void showPage(
        String cardName,
        String title,
        JButton selectedButton
    ) {

        cardLayout.show(cardsPanel, cardName);

        pageTitle.setText(title);

        if (activeButton != null) {
            activeButton.setBackground(DARK_BROWN);
        }

        selectedButton.setBackground(ACTIVE_BROWN);
        activeButton = selectedButton;
    }

    // Temporary main method for testing this window
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new OrdersDashboardFrame().setVisible(true);
        });
    }
}
