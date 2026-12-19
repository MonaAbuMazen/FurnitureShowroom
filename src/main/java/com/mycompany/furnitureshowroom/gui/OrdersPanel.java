package com.mycompany.furnitureshowroom.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Dimension;
import java.awt.Color;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import com.toedter.calendar.JDateChooser;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import com.mycompany.furnitureshowroom.classes.OrderClass;
import com.mycompany.furnitureshowroom.classes.CustomerClass;
import com.mycompany.furnitureshowroom.db_access.OrderDB;
import com.mycompany.furnitureshowroom.db_access.CustomerDB;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import java.util.function.IntConsumer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Component;

import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.table.TableCellRenderer;


public class OrdersPanel extends JPanel {
    
    private JButton activeDateFilterButton;
    private final IntConsumer onViewOrder;
private final IntConsumer onEditOrder;
    
    private enum DateFilter {
    LAST_7_DAYS,
    LAST_30_DAYS,
    TODAY,
    SPECIFIC_DATE
}

private DateFilter selectedDateFilter = DateFilter.LAST_7_DAYS;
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
    this(() -> {}, id -> {}, id -> {});
}

public OrdersPanel(Runnable onNewOrder) {
    this(onNewOrder, id -> {}, id -> {});
}

public OrdersPanel(
        Runnable onNewOrder,
        IntConsumer onViewOrder,
        IntConsumer onEditOrder) {

    this.onNewOrder = onNewOrder;
    this.onViewOrder = onViewOrder;
    this.onEditOrder = onEditOrder;

    setLayout(new BorderLayout(0, 15));

    UITheme.stylePanel(this);

    add(createTopPanel(), BorderLayout.NORTH);
    add(createTableArea(), BorderLayout.CENTER);

    refreshOrders();

    addComponentListener(new ComponentAdapter() {
        @Override
        public void componentShown(ComponentEvent e) {
            refreshOrders();
        }
    });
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
    refreshOrders();
});

last30DaysButton.addActionListener(e -> {
    dateChooser.setDate(null);
    setActiveDateFilter(last30DaysButton);
    refreshOrders();
});

todayButton.addActionListener(e -> {
    dateChooser.setDate(null);
    setActiveDateFilter(todayButton);
    refreshOrders();
});

dateChooser.addPropertyChangeListener("date", e -> {

    if (dateChooser.getDate() != null) {
        setActiveDateFilter(null);
        refreshOrders();
    }
});

searchField.getDocument().addDocumentListener(
        new DocumentListener() {

    @Override
    public void insertUpdate(DocumentEvent e) {
        refreshOrders();
    }

    @Override
    public void removeUpdate(DocumentEvent e) {
        refreshOrders();
    }

    @Override
    public void changedUpdate(DocumentEvent e) {
        refreshOrders();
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

    // Display View and Edit buttons in the Actions column.
ordersTable.getColumnModel()
        .getColumn(5)
        .setCellRenderer(new ActionsRenderer());

// Handle clicks on View and Edit.
ordersTable.addMouseListener(new MouseAdapter() {

    @Override
    public void mouseClicked(MouseEvent e) {

        int viewRow = ordersTable.rowAtPoint(e.getPoint());
        int viewColumn = ordersTable.columnAtPoint(e.getPoint());

        if (viewRow < 0 || viewColumn != 5) {
            return;
        }

        Rectangle cellRect = ordersTable.getCellRect(
                viewRow, viewColumn, false);

        int clickX = e.getX() - cellRect.x;

        int modelRow =
                ordersTable.convertRowIndexToModel(viewRow);

        int orderId = ((Number)
                tableModel.getValueAt(modelRow, 0)).intValue();

        // Left half = View, Right half = Edit.
        if (clickX < cellRect.width / 2) {

            onViewOrder.accept(orderId);

        } else {

            onEditOrder.accept(orderId);
        }
    }
});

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

    if (selectedButton == last7DaysButton) {
        selectedDateFilter = DateFilter.LAST_7_DAYS;

    } else if (selectedButton == last30DaysButton) {
        selectedDateFilter = DateFilter.LAST_30_DAYS;

    } else if (selectedButton == todayButton) {
        selectedDateFilter = DateFilter.TODAY;

    } else {
        selectedDateFilter = DateFilter.SPECIFIC_DATE;
    }

    if (activeDateFilterButton != null) {
        activeDateFilterButton.setBackground(
                UITheme.ACTIVE_BROWN
        );
        activeDateFilterButton.setForeground(Color.WHITE);
    }
}

public void refreshOrders() {

    tableModel.setRowCount(0);

    ArrayList<OrderClass> orders =
            new OrderDB().getAllOrders();

    ArrayList<CustomerClass> customers =
            new CustomerDB().getAllCustomers();

    Map<Integer, String> customerNames = new HashMap<>();

    for (CustomerClass customer : customers) {

        String name = (
                customer.getCustomerFirstName() + " " +
                (customer.getCustomerMiddleName() == null
                        ? "" : customer.getCustomerMiddleName() + " ") +
                customer.getCustomerLastName()
        ).trim();

        customerNames.put(customer.getCustomerId(), name);
    }

    // Newest orders first.
    orders.sort((a, b) -> {

        LocalDate dateA = a.getOrderDate();
        LocalDate dateB = b.getOrderDate();

        if (dateA == null && dateB == null) {
            return Integer.compare(b.getOrderId(), a.getOrderId());
        }

        if (dateA == null) return 1;
        if (dateB == null) return -1;

        int result = dateB.compareTo(dateA);

        if (result == 0) {
            return Integer.compare(b.getOrderId(), a.getOrderId());
        }

        return result;
    });

    String searchText = searchField.getText().trim();

    DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    for (OrderClass order : orders) {

        // Search by Order ID.
        if (!String.valueOf(order.getOrderId()).contains(searchText)) {
            continue;
        }

        // Apply selected date filter.
        if (!matchesDateFilter(order.getOrderDate())) {
            continue;
        }

        String customerName =
                customerNames.get(order.getCustomerId());

        if (customerName == null || customerName.isEmpty()) {
            customerName = "Customer #" + order.getCustomerId();
        }

        String orderDate = order.getOrderDate() == null
                ? "—"
                : order.getOrderDate().format(formatter);

        tableModel.addRow(new Object[]{
            order.getOrderId(),
            customerName,
            orderDate,
            order.getOrderPaymentType(),
            order.getOrderReceivingType(),
            "View / Edit"
        });
    }
}
private boolean matchesDateFilter(LocalDate orderDate) {

    if (orderDate == null) {
        return false;
    }

    LocalDate today = LocalDate.now();

    if (selectedDateFilter == DateFilter.SPECIFIC_DATE) {

        if (dateChooser.getDate() == null) {
            return false;
        }

        LocalDate selectedDate =
                dateChooser.getDate().toInstant()
                        .atZone(java.time.ZoneId.systemDefault())
                        .toLocalDate();

        return orderDate.equals(selectedDate);
    }

    LocalDate startDate;

    switch (selectedDateFilter) {

        case TODAY:
            startDate = today;
            break;

        case LAST_30_DAYS:
            startDate = today.minusDays(29);
            break;

        case LAST_7_DAYS:
        default:
            startDate = today.minusDays(6);
            break;
    }

    return !orderDate.isBefore(startDate)
            && !orderDate.isAfter(today);
}

private class ActionsRenderer extends JPanel
        implements TableCellRenderer {

    private final JButton viewButton = new JButton("View");
    private final JButton editButton = new JButton("Edit");

    public ActionsRenderer() {

        setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));
        setOpaque(true);

        UITheme.styleButton(viewButton);
        UITheme.styleButton(editButton);

        viewButton.setMargin(
                new java.awt.Insets(3, 8, 3, 8));

        editButton.setMargin(
                new java.awt.Insets(3, 8, 3, 8));

        add(viewButton);
        add(editButton);
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean isSelected,
            boolean hasFocus,
            int row,
            int column) {

        setBackground(isSelected
                ? table.getSelectionBackground()
                : UITheme.FIELD_BACKGROUND);

        return this;
    }
}

}
