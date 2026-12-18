package com.mycompany.furnitureshowroom.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Dimension;
import java.awt.Color;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import com.toedter.calendar.JDateChooser;



public class OrdersPanel extends JPanel {
    
private final Runnable onNewOrder; //now the new order buttom can go to the new order page not using the ordersPanel.
    
private static final Color TEXT_COLOR = UITheme.TEXT_COLOR;
// Search
private final JTextField searchField = new JTextField(12);

// Date chooser
private final JDateChooser dateChooser = new JDateChooser();

// Quick date filters
private final JButton last7DaysButton = new JButton("Last 7 Days");
private final JButton last30DaysButton = new JButton("Last 30 Days");
private final JButton todayButton = new JButton("Today");

// Selected filter
private JButton activeDateFilterButton;

// New Order
private final JButton newOrderButton = new JButton("New Order");

// Orders table
private final String[] columnNames = {
    "Order ID",
    "Customer",
    "Order Date",
    "Payment Type",
    "Receiving Type",
    "Actions"
};

private final DefaultTableModel tableModel =
    new DefaultTableModel(columnNames, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

private final JTable ordersTable = new JTable(tableModel);

public OrdersPanel() {
    this(() -> {});
}

public OrdersPanel(Runnable onNewOrder) {

    this.onNewOrder = onNewOrder;

    setLayout(new BorderLayout(0, 15));

    UITheme.stylePanel(this);

    add(createTopPanel(), BorderLayout.NORTH);
    add(createTableArea(), BorderLayout.CENTER);
}


//this top panel contains 3 other panels for the search, filters and new order buttons.
//and the table area (panel)will be under this panel.

private JPanel createTopPanel() {

    JPanel topPanel = new JPanel(new BorderLayout());
    topPanel.setOpaque(false);

    // Main toolbar card
    JPanel toolbarCard = new JPanel(new BorderLayout(0, 12));
    UITheme.styleCard(toolbarCard);

    // First row: Search, Date and New Order
    JPanel firstRow = new JPanel(new BorderLayout(12, 0));
    firstRow.setOpaque(false);

    JPanel searchPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 8, 0)
    );
    searchPanel.setOpaque(false);

    JLabel searchLabel = new JLabel("Order ID:");
    UITheme.styleLabel(searchLabel);

    UITheme.styleTextField(searchField);
    searchField.setPreferredSize(new Dimension(130, 38));

    JLabel dateLabel = new JLabel("Specific Date:");
    UITheme.styleLabel(dateLabel);

    dateChooser.setDateFormatString("dd/MM/yyyy");
    dateChooser.setPreferredSize(new Dimension(145, 38));

    // Style the date chooser text field
    java.awt.Component dateEditor =
            dateChooser.getDateEditor().getUiComponent();

    if (dateEditor instanceof JTextField) {
        UITheme.styleTextField((JTextField) dateEditor);
    }

    searchPanel.add(searchLabel);
    searchPanel.add(searchField);
    searchPanel.add(dateLabel);
    searchPanel.add(dateChooser);

    // New Order button
   UITheme.styleButton(newOrderButton);

newOrderButton.setOpaque(false);
newOrderButton.setBorderPainted(true);

newOrderButton.putClientProperty(
        "JButton.buttonType", "roundRect"
);

newOrderButton.putClientProperty(
        "FlatLaf.style", "arc: 999"
);

newOrderButton.setMargin(
        new java.awt.Insets(9, 22, 9, 22)
);

newOrderButton.setText("+ New Order");

    // Navigate to New Order page
    newOrderButton.addActionListener(e -> onNewOrder.run());

    JPanel newOrderPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 0, 0)
    );
    newOrderPanel.setOpaque(false);
    newOrderPanel.add(newOrderButton);

    firstRow.add(searchPanel, BorderLayout.WEST);
    firstRow.add(newOrderPanel, BorderLayout.EAST);

    // Second row: Date filters
    JPanel filtersPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 8, 0)
    );
    filtersPanel.setOpaque(false);

    last7DaysButton.setText("Last 7 Days");
    last30DaysButton.setText("Last 30 Days");
    todayButton.setText("Today");

    styleFilterButton(last7DaysButton);
    styleFilterButton(last30DaysButton);
    styleFilterButton(todayButton);

    setActiveDateFilter(last7DaysButton);

    filtersPanel.add(last7DaysButton);
    filtersPanel.add(last30DaysButton);
    filtersPanel.add(todayButton);

    // Filter actions
    last7DaysButton.addActionListener(e -> {
        dateChooser.setDate(null);
        setActiveDateFilter(last7DaysButton);
    });

    last30DaysButton.addActionListener(e -> {
        dateChooser.setDate(null);
        setActiveDateFilter(last30DaysButton);
    });

    todayButton.addActionListener(e -> {
        dateChooser.setDate(null);
        setActiveDateFilter(todayButton);
    });

    dateChooser.addPropertyChangeListener("date", e -> {
        if (dateChooser.getDate() != null) {
            setActiveDateFilter(null);
        }
    });

    toolbarCard.add(firstRow, BorderLayout.NORTH);
    toolbarCard.add(filtersPanel, BorderLayout.CENTER);

    topPanel.add(toolbarCard, BorderLayout.NORTH);

    return topPanel;
}

private void styleFilterButton(JButton button) {

    button.setFont(UITheme.BUTTON_FONT);
    button.setForeground(TEXT_COLOR);
    button.setBackground(UITheme.FIELD_BACKGROUND);

    button.setFocusPainted(false);
    button.setBorderPainted(true);
    button.setOpaque(false);

    button.putClientProperty(
            "JButton.buttonType", "roundRect"
    );

    button.putClientProperty(
            "FlatLaf.style", "arc: 999"
    );

    button.setMargin(
            new java.awt.Insets(8, 15, 8, 15)
    );

    button.setCursor(
            new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
    );
}

private JPanel createTableArea() {

    JPanel tableArea = new JPanel(new BorderLayout());
    tableArea.setOpaque(false);

    UITheme.styleTable(ordersTable);

    ordersTable.setRowHeight(30);
    ordersTable.setFont(UITheme.TABLE_FONT);

    JScrollPane scrollPane = new JScrollPane(ordersTable);

    scrollPane.setBorder(
            BorderFactory.createLineBorder(UITheme.LIGHT_BEIGE)
    );

    scrollPane.getViewport().setBackground(
            UITheme.FIELD_BACKGROUND
    );

    // Limit the visible table height
    scrollPane.setPreferredSize(new Dimension(1000, 380));

    // Keep the table at the top instead of stretching vertically
    tableArea.add(scrollPane, BorderLayout.NORTH);

    return tableArea;
}

private void setActiveDateFilter(JButton selectedButton) {

    if (activeDateFilterButton != null) {
        activeDateFilterButton.setBackground(
                UITheme.FIELD_BACKGROUND
        );
        activeDateFilterButton.setForeground(TEXT_COLOR);
    }

    activeDateFilterButton = selectedButton;

    if (activeDateFilterButton != null) {
        activeDateFilterButton.setBackground(
                UITheme.ACTIVE_BROWN
        );
        activeDateFilterButton.setForeground(Color.WHITE);
    }
}

}
