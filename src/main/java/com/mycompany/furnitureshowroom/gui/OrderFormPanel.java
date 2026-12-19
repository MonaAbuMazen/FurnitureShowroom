package com.mycompany.furnitureshowroom.gui;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.swing.AbstractCellEditor;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultCellEditor;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;

import com.mycompany.furnitureshowroom.classes.CustomerClass;
import com.mycompany.furnitureshowroom.classes.FurnitureClass;
import com.mycompany.furnitureshowroom.classes.InventoryClass;
import com.mycompany.furnitureshowroom.classes.WarehouseClass;
import com.mycompany.furnitureshowroom.classes.SupplymentClass;
import com.mycompany.furnitureshowroom.classes.OrderClass;
import com.mycompany.furnitureshowroom.classes.OrderDetailsClass;
import com.mycompany.furnitureshowroom.classes.InstallmentClass;
import com.mycompany.furnitureshowroom.classes.DeliveryClass;
import com.mycompany.furnitureshowroom.classes.DeliveryOrderClass;
import com.mycompany.furnitureshowroom.classes.DeliveryStaffClass;

import com.mycompany.furnitureshowroom.db_access.CustomerDB;
import com.mycompany.furnitureshowroom.db_access.FurnitureDB;
import com.mycompany.furnitureshowroom.db_access.InventoryDB;
import com.mycompany.furnitureshowroom.db_access.WarehouseDB;
import com.mycompany.furnitureshowroom.db_access.SupplymentDB;
import com.mycompany.furnitureshowroom.db_access.OrderDB;
import com.mycompany.furnitureshowroom.db_access.OrderDetailsDB;
import com.mycompany.furnitureshowroom.db_access.InstallmentDB;
import com.mycompany.furnitureshowroom.db_access.DeliveryStaffDB;
import com.mycompany.furnitureshowroom.db_access.DeliveryOrderDB;
import com.mycompany.furnitureshowroom.db_access.DeliveryDB;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;
import com.toedter.calendar.JDateChooser;

public class OrderFormPanel extends JPanel {

    private static final BigDecimal DELIVERY_FEE = new BigDecimal("150.00");
    private static final BigDecimal MIN_PROFIT_MARGIN = new BigDecimal("0.15");
    private static final BigDecimal DISCOUNT_THRESHOLD = new BigDecimal("1000.00");
    private static final BigDecimal FULL_DISCOUNT_AT = new BigDecimal("5000.00");
    private static final BigDecimal MAX_PROMOTIONAL_DISCOUNT = new BigDecimal("0.05");

    public enum Mode { ADD, VIEW, EDIT }

    private final Mode mode;
    private final Integer orderId;
    private final Runnable onBack;

    private final JPanel contentPanel = new JPanel();
    private final JPanel orderDetailsPanel = new JPanel(new BorderLayout(8, 8));
    private final JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));

    private final JButton backButton = new JButton("← Back to Orders");
    private final JButton cancelButton = new JButton("Cancel");
    private final JButton saveButton = new JButton("Save Order");
    private final JButton newCustomerButton = new JButton("New Customer");
    private final JButton editExistingButton = new JButton("Edit");

    private final JTextField customerIdField = new JTextField(15);
    private final JTextField firstNameField = new JTextField(15);
    private final JTextField middleNameField = new JTextField(15);
    private final JTextField lastNameField = new JTextField(15);
    private final JTextField primaryPhoneField = new JTextField(15);
    private final JTextField secondaryPhoneField = new JTextField(15);
    private final JPanel customerFieldsPanel = new JPanel(new GridLayout(0, 3, 15, 12));

    private Integer selectedCustomerId;
    private boolean isNewCustomer;

    private final JLabel orderDateLabel = new JLabel("Order Date: " + LocalDate.now());
    private final javax.swing.JRadioButton cashButton = new javax.swing.JRadioButton("Cash", true);
    private final javax.swing.JRadioButton installmentButton = new javax.swing.JRadioButton("Installment");
    private final javax.swing.JRadioButton pickupButton = new javax.swing.JRadioButton("Pickup", true);
    private final javax.swing.JRadioButton deliveryButton = new javax.swing.JRadioButton("Delivery");

    private final JPanel installmentPanel = new JPanel();
    private final JPanel deliveryPanel = new JPanel();
    private final JTextField totalInstallmentsField = new JTextField(10);
    private final JTextField downPaymentField = new JTextField(10);
    private final JDateChooser finalDateDueChooser = new JDateChooser();
    private final JTextField cityField = new JTextField(10);
    private final JTextField streetField = new JTextField(10);
    private final JTextField buildingNoField = new JTextField(10);
    private final JTextField floorNoField = new JTextField(10);
    private final JDateChooser deliveryDateChooser = new JDateChooser();
    private final JComboBox<String> deliveryTeamCombo = new JComboBox<>();

    private final JLabel subtotalLabel = new JLabel("Subtotal before discount: ₪0.00");
    private final JLabel discountLabel = new JLabel("Discount: ₪0.00");
    private final JLabel deliveryFeeLabel = new JLabel("Delivery Fee: ₪0.00");
    private final JLabel totalLabel = new JLabel("Total Amount: ₪0.00");
    private final JLabel monthlyInstallmentLabel = new JLabel("Monthly Installment: —");

    // Read-only order information shown in VIEW and EDIT modes.
    private final JTextField existingOrderDateField = new JTextField(12);
    private final JTextField existingPaymentTypeField = new JTextField(12);
    private final JTextField existingReceivingTypeField = new JTextField(12);
    private final JPanel existingFurniturePanel = new JPanel(new GridLayout(0, 1, 8, 8));
    private final List<JTextField> existingEditableFields = new ArrayList<>();
    private final List<JDateChooser> existingEditableDates = new ArrayList<>();
    private final List<JComboBox<?>> existingEditableCombos = new ArrayList<>();
    private final List<OrderDetailsClass> loadedExistingDetails = new ArrayList<>();
    private final List<JTextField> existingQuantityFields = new ArrayList<>();

    private boolean existingEditEnabled;
    private BigDecimal loadedDiscountRate = BigDecimal.ZERO;
    private Integer loadedDeliveryId;
    private LocalDate originalDeliveryDate;
    private LocalDate originalFinalDueDate;
    private String loadedPaymentType;
    private String loadedReceivingType;

    private BigDecimal calculatedSubtotal = BigDecimal.ZERO;
    private BigDecimal calculatedDiscountAmount = BigDecimal.ZERO;
    private BigDecimal calculatedDiscountRate = BigDecimal.ZERO;
    private BigDecimal calculatedDeliveryFee = BigDecimal.ZERO;
    private BigDecimal calculatedFinalTotal = BigDecimal.ZERO;
    private boolean costDataAvailable;
    private boolean minimumMarginSatisfied;
    private boolean allFurnitureRowsComplete;
    private boolean purchaseCostsLoaded;

    private final String[] columnNames = {
        "#", "Furniture Item", "Color", "Size", "Quantity",
        "Warehouse ID", "Unit Price", "Total Price", "Actions"
    };

    private boolean updatingTableModel;

    private final DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            if (mode == Mode.VIEW) return false;
            return column == 1 || column == 2 || column == 3
                    || column == 4 || column == 5 || column == 8;
        }

        @Override
        public void setValueAt(Object value, int row, int column) {
            if (row < 0 || row >= getRowCount()) return;
            super.setValueAt(value, row, column);
            if (updatingTableModel) return;

            switch (column) {
                case 1:
                    clearRowCells(row, 2, 3, 5, 6, 7);
                    break;
                case 2:
                    clearRowCells(row, 3, 5, 6, 7);
                    break;
                case 3:
                    clearRowCells(row, 5, 6, 7);
                    break;
                case 4:
                    WarehouseClass selectedWarehouse = (WarehouseClass) getValueAt(row, 5);
                    if (selectedWarehouse != null) {
                        InventoryClass inventory = findInventoryRecord(row, selectedWarehouse.getWarehouseId());
                        if (inventory == null) clearRowCells(row, 5, 6, 7);
                        else updateRowPrice(row);
                    }
                    break;
                case 5:
                    updateRowPrice(row);
                    break;
                default:
                    break;
            }

            SwingUtilities.invokeLater(() -> {
                if (row < getRowCount() && row == getRowCount() - 1
                        && isFurnitureRowComplete(row)) {
                    ensureEmptyFurnitureRow();
                }
                updateOrderTotals();
            });
        }
    };

    private final JTable furnitureTable = new JTable(tableModel);
    private List<FurnitureClass> furnitureOptions = new ArrayList<>();
    private List<InventoryClass> inventoryOptions = new ArrayList<>();
    private List<WarehouseClass> warehouseOptions = new ArrayList<>();
    private List<SupplymentClass> supplymentOptions = new ArrayList<>();

    public OrderFormPanel(Mode mode, Integer orderId, Runnable onBack) {
        this.mode = mode;
        this.orderId = orderId;
        this.onBack = onBack;
        loadOrderData();

        if (mode == Mode.ADD) {
            buildLayout();
        } else {
            buildExistingOrderLayout();
            loadExistingOrderForDisplay();
        }
    }

    private void loadOrderData() {
        try {
            furnitureOptions = new FurnitureDB().getAllFurniture();
        } catch (Exception ex) {
            showLoadError("Could not load furniture", ex);
        }
        try {
            inventoryOptions = new InventoryDB().getAllInventory();
        } catch (Exception ex) {
            showLoadError("Could not load inventory", ex);
        }
        try {
            warehouseOptions = new WarehouseDB().getAllWarehouses();
        } catch (Exception ex) {
            showLoadError("Could not load warehouses", ex);
        }
        try {
            supplymentOptions = SupplymentDB.getAllSupplyments();
            purchaseCostsLoaded = true;
        } catch (Exception ex) {
            purchaseCostsLoaded = false;
            showLoadError("Could not load purchase costs", ex);
        }
    }

    private void showLoadError(String title, Exception ex) {
        JOptionPane.showMessageDialog(this, title + ": " + ex.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
    }

    // --------------------------- ADD MODE LAYOUT ---------------------------

    private void buildLayout() {
        setLayout(new BorderLayout(10, 10));
        setBackground(UITheme.BACKGROUND);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        topPanel.setOpaque(false);
        UITheme.styleButton(backButton);
        backButton.addActionListener(e -> onBack.run());
        topPanel.add(backButton);

        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(UITheme.BACKGROUND);
        contentPanel.setOpaque(true);
        contentPanel.add(createCustomerInformation());
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(createOrderInformation());

        JScrollPane mainScrollPane = new JScrollPane(contentPanel);
        mainScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        mainScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        mainScrollPane.setBorder(null);
        mainScrollPane.getViewport().setBackground(UITheme.BACKGROUND);
        mainScrollPane.getVerticalScrollBar().setUnitIncrement(16);

        buildOrderDetails();

        footerPanel.setOpaque(false);
        UITheme.styleButton(cancelButton);
        UITheme.styleButton(saveButton);
        cancelButton.addActionListener(e -> onBack.run());
        saveButton.setText("Save Order");
        saveButton.addActionListener(e -> saveOrder());
        footerPanel.add(cancelButton);
        footerPanel.add(saveButton);

        JPanel bottomPanel = new JPanel(new BorderLayout(0, 8));
        bottomPanel.setOpaque(false);
        bottomPanel.add(orderDetailsPanel, BorderLayout.CENTER);
        bottomPanel.add(footerPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(mainScrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel createSection(String title) {
        JPanel section = new JPanel(new BorderLayout(8, 8));
        UITheme.styleCard(section);
        JLabel titleLabel = new JLabel(title);
        UITheme.styleLabel(titleLabel);
        section.add(titleLabel, BorderLayout.NORTH);
        return section;
    }

    private JPanel createInputGroup(String labelText, java.awt.Component input) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        JLabel label = new JLabel(labelText);
        UITheme.styleLabel(label);
        if (input instanceof JTextField) UITheme.styleTextField((JTextField) input);
        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(input);
        return panel;
    }

    private void addCustomerField(String labelText, JTextField field) {
        customerFieldsPanel.add(createInputGroup(labelText, field));
    }

    private JPanel createCustomerInformation() {
        JPanel section = createSection("1. Customer Information");
        JPanel body = new JPanel(new BorderLayout(10, 10));
        body.setOpaque(false);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        searchPanel.setOpaque(false);
        JLabel searchLabel = new JLabel("Customer ID:");
        UITheme.styleLabel(searchLabel);
        UITheme.styleTextField(customerIdField);
        UITheme.styleButton(newCustomerButton);
        searchPanel.add(searchLabel);
        searchPanel.add(customerIdField);
        searchPanel.add(newCustomerButton);

        customerFieldsPanel.setOpaque(false);
        addCustomerField("First Name", firstNameField);
        addCustomerField("Middle Name", middleNameField);
        addCustomerField("Last Name", lastNameField);
        addCustomerField("Primary Phone", primaryPhoneField);
        addCustomerField("Secondary Phone", secondaryPhoneField);
        customerFieldsPanel.setVisible(false);

        body.add(searchPanel, BorderLayout.NORTH);
        body.add(customerFieldsPanel, BorderLayout.CENTER);
        section.add(body, BorderLayout.CENTER);

        customerIdField.addActionListener(e -> loadExistingCustomer());
        newCustomerButton.addActionListener(e -> prepareNewCustomer());
        return section;
    }

    private void loadExistingCustomer() {
        try {
            int customerId = Integer.parseInt(customerIdField.getText().trim());
            CustomerClass customer = new CustomerDB().getCustomerById(customerId);
            if (customer == null) {
                JOptionPane.showMessageDialog(this, "Customer not found.",
                        "Search Error", JOptionPane.WARNING_MESSAGE);
                clearCustomerFields();
                customerFieldsPanel.setVisible(false);
                selectedCustomerId = null;
                return;
            }
            firstNameField.setText(customer.getCustomerFirstName());
            middleNameField.setText(customer.getCustomerMiddleName());
            lastNameField.setText(customer.getCustomerLastName());
            primaryPhoneField.setText(customer.getCustomerPrimaryPhone());
            secondaryPhoneField.setText(customer.getCustomerSecondaryPhone());
            setCustomerFieldsEditable(false);
            selectedCustomerId = customerId;
            isNewCustomer = false;
            customerFieldsPanel.setVisible(true);
            customerFieldsPanel.revalidate();
            customerFieldsPanel.repaint();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid Customer ID.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Could not load customer: " + ex.getMessage());
        }
    }

    private void prepareNewCustomer() {
        customerIdField.setText("");
        clearCustomerFields();
        setCustomerFieldsEditable(true);
        selectedCustomerId = null;
        isNewCustomer = true;
        customerFieldsPanel.setVisible(true);
        customerFieldsPanel.revalidate();
        customerFieldsPanel.repaint();
    }

    private void clearCustomerFields() {
        firstNameField.setText("");
        middleNameField.setText("");
        lastNameField.setText("");
        primaryPhoneField.setText("");
        secondaryPhoneField.setText("");
    }

    private void setCustomerFieldsEditable(boolean editable) {
        firstNameField.setEditable(editable);
        middleNameField.setEditable(editable);
        lastNameField.setEditable(editable);
        primaryPhoneField.setEditable(editable);
        secondaryPhoneField.setEditable(editable);
    }

    private JPanel createOrderInformation() {
        JPanel section = createSection("2. Order Information");
        JPanel informationPanel = new JPanel(new BorderLayout(10, 10));
        informationPanel.setOpaque(false);

        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        datePanel.setOpaque(false);
        UITheme.styleLabel(orderDateLabel);
        datePanel.add(orderDateLabel);

        javax.swing.ButtonGroup paymentGroup = new javax.swing.ButtonGroup();
        paymentGroup.add(cashButton);
        paymentGroup.add(installmentButton);
        JPanel paymentPanel = createChoicePanel("Payment Type", cashButton, installmentButton);

        javax.swing.ButtonGroup receivingGroup = new javax.swing.ButtonGroup();
        receivingGroup.add(pickupButton);
        receivingGroup.add(deliveryButton);
        JPanel receivingPanel = createChoicePanel("Receiving Type", pickupButton, deliveryButton);

        JPanel choicesPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        choicesPanel.setOpaque(false);
        choicesPanel.add(paymentPanel);
        choicesPanel.add(receivingPanel);

        JPanel upperPanel = new JPanel(new BorderLayout(0, 8));
        upperPanel.setOpaque(false);
        upperPanel.add(datePanel, BorderLayout.NORTH);
        upperPanel.add(choicesPanel, BorderLayout.CENTER);

        buildInstallmentPanel();
        buildDeliveryPanel();
        JPanel conditionalPanel = new JPanel();
        conditionalPanel.setLayout(new BoxLayout(conditionalPanel, BoxLayout.Y_AXIS));
        conditionalPanel.setOpaque(false);
        conditionalPanel.add(installmentPanel);
        conditionalPanel.add(Box.createVerticalStrut(8));
        conditionalPanel.add(deliveryPanel);

        informationPanel.add(upperPanel, BorderLayout.NORTH);
        informationPanel.add(conditionalPanel, BorderLayout.CENTER);

        cashButton.addActionListener(e -> {
            installmentPanel.setVisible(false);
            updateOrderTotals();
            informationPanel.revalidate();
            informationPanel.repaint();
        });
        installmentButton.addActionListener(e -> {
            installmentPanel.setVisible(true);
            updateOrderTotals();
            informationPanel.revalidate();
            informationPanel.repaint();
        });
        pickupButton.addActionListener(e -> {
            deliveryPanel.setVisible(false);
            updateOrderTotals();
            informationPanel.revalidate();
            informationPanel.repaint();
        });
        deliveryButton.addActionListener(e -> {
            deliveryPanel.setVisible(true);
            loadAvailableDeliveryTeams();
            updateOrderTotals();
            informationPanel.revalidate();
            informationPanel.repaint();
        });
        section.add(informationPanel, BorderLayout.CENTER);
        return section;
    }

    private JPanel createChoicePanel(String title,
            javax.swing.JRadioButton firstButton,
            javax.swing.JRadioButton secondButton) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panel.setOpaque(false);
        JLabel label = new JLabel(title + ":");
        UITheme.styleLabel(label);
        firstButton.setOpaque(false);
        secondButton.setOpaque(false);
        firstButton.setForeground(UITheme.TEXT_COLOR);
        secondButton.setForeground(UITheme.TEXT_COLOR);
        firstButton.setFont(UITheme.FIELD_FONT);
        secondButton.setFont(UITheme.FIELD_FONT);
        panel.add(label);
        panel.add(firstButton);
        panel.add(secondButton);
        return panel;
    }

    private void buildInstallmentPanel() {
        installmentPanel.setLayout(new BorderLayout(8, 8));
        UITheme.styleCard(installmentPanel);
        JLabel title = new JLabel("Installment Information");
        UITheme.styleLabel(title);
        JPanel fieldsPanel = new JPanel(new GridLayout(2, 2, 12, 8));
        fieldsPanel.setOpaque(false);
        finalDateDueChooser.setDateFormatString("dd/MM/yyyy");
        finalDateDueChooser.setPreferredSize(new Dimension(150, 38));
        fieldsPanel.add(createInputGroup("Total Installments", totalInstallmentsField));
        fieldsPanel.add(createInputGroup("Down Payment (₪)", downPaymentField));
        fieldsPanel.add(createInputGroup("Final Date Due", finalDateDueChooser));
        fieldsPanel.add(createInputGroup("Estimated Monthly Installment", monthlyInstallmentLabel));

        if (mode == Mode.ADD) {
            javax.swing.event.DocumentListener listener = new javax.swing.event.DocumentListener() {
                @Override public void insertUpdate(javax.swing.event.DocumentEvent e) { updateOrderTotals(); }
                @Override public void removeUpdate(javax.swing.event.DocumentEvent e) { updateOrderTotals(); }
                @Override public void changedUpdate(javax.swing.event.DocumentEvent e) { updateOrderTotals(); }
            };
            totalInstallmentsField.getDocument().addDocumentListener(listener);
            downPaymentField.getDocument().addDocumentListener(listener);
        }
        installmentPanel.add(title, BorderLayout.NORTH);
        installmentPanel.add(fieldsPanel, BorderLayout.CENTER);
        installmentPanel.setVisible(false);
    }

    private void buildDeliveryPanel() {
        deliveryPanel.setLayout(new BorderLayout(8, 8));
        UITheme.styleCard(deliveryPanel);
        JLabel title = new JLabel("Delivery Information");
        UITheme.styleLabel(title);
        JPanel fieldsPanel = new JPanel(new GridLayout(2, 3, 12, 8));
        fieldsPanel.setOpaque(false);
        deliveryDateChooser.setDateFormatString("dd/MM/yyyy");
        deliveryDateChooser.setPreferredSize(new Dimension(150, 38));
        deliveryDateChooser.setMinSelectableDate(new java.util.Date());
        deliveryTeamCombo.setFont(UITheme.FIELD_FONT);
        deliveryTeamCombo.setPreferredSize(new Dimension(150, 38));
        fieldsPanel.add(createInputGroup("Delivery Date", deliveryDateChooser));
        fieldsPanel.add(createInputGroup("Delivery Team / Van", deliveryTeamCombo));
        fieldsPanel.add(createInputGroup("City", cityField));
        fieldsPanel.add(createInputGroup("Street", streetField));
        fieldsPanel.add(createInputGroup("Building No.", buildingNoField));
        fieldsPanel.add(createInputGroup("Floor No.", floorNoField));
        if (mode == Mode.ADD) {
            deliveryDateChooser.addPropertyChangeListener("date", e -> loadAvailableDeliveryTeams());
        }
        deliveryPanel.add(title, BorderLayout.NORTH);
        deliveryPanel.add(fieldsPanel, BorderLayout.CENTER);
        deliveryPanel.setVisible(false);
    }

    private void loadAvailableDeliveryTeams() {
        deliveryTeamCombo.removeAllItems();
        java.util.Date selectedDate = deliveryDateChooser.getDate();
        if (selectedDate == null) {
            deliveryTeamCombo.setToolTipText("Choose a delivery date first.");
            return;
        }
        LocalDate date = new java.sql.Date(selectedDate.getTime()).toLocalDate();
        ArrayList<String> teams = new DeliveryStaffDB().getAvailableTeams(date);
        for (String team : teams) deliveryTeamCombo.addItem(team);
        deliveryTeamCombo.setToolTipText(teams.isEmpty()
                ? "No available delivery team for this date."
                : "Choose an available delivery team.");
    }

    // ---------------------------- FURNITURE TABLE ---------------------------

    private void buildOrderDetails() {
        UITheme.styleCard(orderDetailsPanel);
        JLabel titleLabel = new JLabel("3. Order Details");
        UITheme.styleLabel(titleLabel);
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.add(titleLabel, BorderLayout.WEST);

        UITheme.styleTable(furnitureTable);
        furnitureTable.setRowHeight(34);
        furnitureTable.setFont(UITheme.TABLE_FONT);
        furnitureTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        furnitureTable.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);
        furnitureTable.getColumnModel().getColumn(1).setCellEditor(new FurnitureComboEditor());
        furnitureTable.getColumnModel().getColumn(2).setCellEditor(new ColorComboEditor());
        furnitureTable.getColumnModel().getColumn(3).setCellEditor(new SizeComboEditor());
        furnitureTable.getColumnModel().getColumn(4).setCellEditor(new PositiveIntegerCellEditor());
        furnitureTable.getColumnModel().getColumn(5).setCellEditor(new WarehouseComboEditor());
        furnitureTable.getColumnModel().getColumn(8).setCellRenderer(new DeleteButtonRenderer());
        furnitureTable.getColumnModel().getColumn(8).setCellEditor(new DeleteButtonEditor());
        furnitureTable.getColumnModel().getColumn(1).setCellRenderer(createPlaceholderRenderer("Select Furniture"));
        furnitureTable.getColumnModel().getColumn(2).setCellRenderer(createPlaceholderRenderer("Select Color"));
        furnitureTable.getColumnModel().getColumn(3).setCellRenderer(createPlaceholderRenderer("Select Size"));
        furnitureTable.getColumnModel().getColumn(5).setCellRenderer(createPlaceholderRenderer("Select Warehouse"));

        int[] widths = {40, 230, 95, 100, 70, 140, 105, 110, 90};
        for (int i = 0; i < widths.length; i++) {
            furnitureTable.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
        furnitureTable.getColumnModel().getColumn(0).setMinWidth(35);
        furnitureTable.getColumnModel().getColumn(0).setMaxWidth(45);
        furnitureTable.getColumnModel().getColumn(1).setMinWidth(190);
        furnitureTable.getColumnModel().getColumn(5).setMinWidth(125);

        JScrollPane tableScrollPane = new JScrollPane(furnitureTable);
        tableScrollPane.setPreferredSize(new Dimension(1, 125));
        tableScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        tableScrollPane.setBorder(BorderFactory.createLineBorder(UITheme.LIGHT_BEIGE));
        tableScrollPane.getViewport().setBackground(UITheme.FIELD_BACKGROUND);

        JPanel totalsPanel = new JPanel(new GridLayout(2, 2, 20, 5));
        totalsPanel.setOpaque(false);
        UITheme.styleLabel(subtotalLabel);
        UITheme.styleLabel(discountLabel);
        UITheme.styleLabel(deliveryFeeLabel);
        UITheme.styleLabel(totalLabel);
        totalsPanel.add(subtotalLabel);
        totalsPanel.add(discountLabel);
        totalsPanel.add(deliveryFeeLabel);
        totalsPanel.add(totalLabel);

        ensureEmptyFurnitureRow();
        updateOrderTotals();
        orderDetailsPanel.add(headerPanel, BorderLayout.NORTH);
        orderDetailsPanel.add(tableScrollPane, BorderLayout.CENTER);
        orderDetailsPanel.add(totalsPanel, BorderLayout.SOUTH);
    }

    private class FurnitureComboEditor extends AbstractCellEditor implements TableCellEditor {
        private final JComboBox<FurnitureClass> combo = new JComboBox<>();
        private boolean configuring;
        FurnitureComboEditor() {
            configureComboPlaceholder(combo, "Select Furniture");
            combo.addActionListener(e -> { if (!configuring) fireEditingStopped(); });
        }
        @Override public Component getTableCellEditorComponent(JTable table, Object value,
                boolean selected, int row, int column) {
            configuring = true;
            combo.removeAllItems();
            combo.addItem(null);
            for (FurnitureClass f : furnitureOptions) combo.addItem(f);
            combo.setSelectedItem(value);
            combo.setEnabled(!furnitureOptions.isEmpty());
            configuring = false;
            return combo;
        }
        @Override public Object getCellEditorValue() { return combo.getSelectedItem(); }
    }

    private class ColorComboEditor extends AbstractCellEditor implements TableCellEditor {
        private final JComboBox<String> combo = new JComboBox<>();
        private boolean configuring;
        ColorComboEditor() {
            configureComboPlaceholder(combo, "Select Color");
            combo.addActionListener(e -> { if (!configuring) fireEditingStopped(); });
        }
        @Override public Component getTableCellEditorComponent(JTable table, Object value,
                boolean selected, int row, int column) {
            configuring = true;
            int r = table.convertRowIndexToModel(row);
            combo.removeAllItems();
            combo.addItem(null);
            FurnitureClass furniture = getSelectedFurniture(r);
            Set<String> colors = new LinkedHashSet<>();
            if (furniture != null) {
                for (InventoryClass inv : inventoryOptions) {
                    if (inv.getFurnitureId() == furniture.getFurnitureId()
                            && inv.getInventoryCurrentQuantity() > 0) {
                        colors.add(inv.getInventoryColor());
                    }
                }
            }
            for (String color : colors) combo.addItem(color);
            combo.setSelectedItem(value);
            combo.setEnabled(!colors.isEmpty());
            configuring = false;
            return combo;
        }
        @Override public Object getCellEditorValue() { return combo.getSelectedItem(); }
    }

    private class SizeComboEditor extends AbstractCellEditor implements TableCellEditor {
        private final JComboBox<String> combo = new JComboBox<>();
        private boolean configuring;
        SizeComboEditor() {
            configureComboPlaceholder(combo, "Select Size");
            combo.addActionListener(e -> { if (!configuring) fireEditingStopped(); });
        }
        @Override public Component getTableCellEditorComponent(JTable table, Object value,
                boolean selected, int row, int column) {
            configuring = true;
            int r = table.convertRowIndexToModel(row);
            combo.removeAllItems();
            combo.addItem(null);
            FurnitureClass furniture = getSelectedFurniture(r);
            String color = (String) tableModel.getValueAt(r, 2);
            Set<String> sizes = new LinkedHashSet<>();
            if (furniture != null && color != null) {
                for (InventoryClass inv : inventoryOptions) {
                    if (inv.getFurnitureId() == furniture.getFurnitureId()
                            && color.equals(inv.getInventoryColor())
                            && inv.getInventoryCurrentQuantity() > 0) {
                        sizes.add(inv.getInventorySize());
                    }
                }
            }
            for (String size : sizes) combo.addItem(size);
            combo.setSelectedItem(value);
            combo.setEnabled(!sizes.isEmpty());
            configuring = false;
            return combo;
        }
        @Override public Object getCellEditorValue() { return combo.getSelectedItem(); }
    }

    private class WarehouseComboEditor extends AbstractCellEditor implements TableCellEditor {
        private final JComboBox<WarehouseClass> combo = new JComboBox<>();
        private boolean configuring;
        WarehouseComboEditor() {
            configureComboPlaceholder(combo, "Select Warehouse");
            combo.addActionListener(e -> { if (!configuring) fireEditingStopped(); });
        }
        @Override public Component getTableCellEditorComponent(JTable table, Object value,
                boolean selected, int row, int column) {
            configuring = true;
            int r = table.convertRowIndexToModel(row);
            combo.removeAllItems();
            combo.addItem(null);
            int requested = getRequestedQuantity(r);
            FurnitureClass furniture = getSelectedFurniture(r);
            String color = (String) tableModel.getValueAt(r, 2);
            String size = (String) tableModel.getValueAt(r, 3);
            Set<Integer> warehouseIds = new LinkedHashSet<>();
            if (furniture != null && color != null && size != null && requested > 0) {
                for (InventoryClass inv : inventoryOptions) {
                    if (inv.getFurnitureId() == furniture.getFurnitureId()
                            && color.equals(inv.getInventoryColor())
                            && size.equals(inv.getInventorySize())
                            && inv.getInventoryCurrentQuantity() >= requested) {
                        warehouseIds.add(inv.getWarehouseId());
                    }
                }
            }
            for (Integer id : warehouseIds) {
                WarehouseClass warehouse = findWarehouseById(id);
                if (warehouse != null) combo.addItem(warehouse);
            }
            combo.setSelectedItem(value);
            combo.setEnabled(combo.getItemCount() > 1);
            combo.setToolTipText(combo.isEnabled() ? null : "No warehouse has enough available quantity.");
            configuring = false;
            return combo;
        }
        @Override public Object getCellEditorValue() { return combo.getSelectedItem(); }
    }

    private class PositiveIntegerCellEditor extends DefaultCellEditor {
        private final JTextField field;
        PositiveIntegerCellEditor() { this(new JTextField()); }
        private PositiveIntegerCellEditor(JTextField field) {
            super(field);
            this.field = field;
        }
        @Override public Object getCellEditorValue() {
            return Integer.parseInt(field.getText().trim());
        }
        @Override public boolean stopCellEditing() {
            try {
                int quantity = Integer.parseInt(field.getText().trim());
                if (quantity <= 0) throw new NumberFormatException();
                return super.stopCellEditing();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(OrderFormPanel.this,
                        "Quantity must be a positive integer.", "Invalid Quantity",
                        JOptionPane.WARNING_MESSAGE);
                return false;
            }
        }
    }

    private class DeleteButtonRenderer extends JButton implements TableCellRenderer {
        DeleteButtonRenderer() { setText("Delete"); UITheme.styleButton(this); }
        @Override public Component getTableCellRendererComponent(JTable table, Object value,
                boolean selected, boolean focus, int row, int column) { return this; }
    }

    private class DeleteButtonEditor extends AbstractCellEditor implements TableCellEditor {
        private final JButton button = new JButton("Delete");
        private int editingRow;
        DeleteButtonEditor() {
            UITheme.styleButton(button);
            button.addActionListener(e -> {
                fireEditingStopped();
                SwingUtilities.invokeLater(() -> {
                    if (editingRow >= 0 && editingRow < tableModel.getRowCount()) {
                        tableModel.removeRow(editingRow);
                        updateFurnitureRowNumbers();
                        ensureEmptyFurnitureRow();
                        updateOrderTotals();
                    }
                });
            });
        }
        @Override public Component getTableCellEditorComponent(JTable table, Object value,
                boolean selected, int row, int column) {
            editingRow = table.convertRowIndexToModel(row);
            return button;
        }
        @Override public Object getCellEditorValue() { return "Delete"; }
    }

    private <T> void configureComboPlaceholder(JComboBox<T> combo, String placeholder) {
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean selected, boolean focus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(
                        list, value, index, selected, focus);
                if (value == null) label.setText(placeholder);
                return label;
            }
        });
    }

    private TableCellRenderer createPlaceholderRenderer(String placeholder) {
        return new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean selected, boolean focus, int row, int column) {
                return super.getTableCellRendererComponent(table,
                        value == null ? placeholder : value, selected, focus, row, column);
            }
        };
    }

    private FurnitureClass getSelectedFurniture(int row) {
        Object value = tableModel.getValueAt(row, 1);
        return value instanceof FurnitureClass ? (FurnitureClass) value : null;
    }

    private int getRequestedQuantity(int row) {
        Object value = tableModel.getValueAt(row, 4);
        if (value instanceof Number) return ((Number) value).intValue();
        try { return Integer.parseInt(String.valueOf(value)); }
        catch (Exception ex) { return 0; }
    }

    private WarehouseClass findWarehouseById(int warehouseId) {
        for (WarehouseClass warehouse : warehouseOptions) {
            if (warehouse.getWarehouseId() == warehouseId) return warehouse;
        }
        return null;
    }

    private InventoryClass findInventoryRecord(int row, int warehouseId) {
        FurnitureClass furniture = getSelectedFurniture(row);
        Object colorValue = tableModel.getValueAt(row, 2);
        Object sizeValue = tableModel.getValueAt(row, 3);
        int quantity = getRequestedQuantity(row);
        if (furniture == null || colorValue == null || sizeValue == null || quantity <= 0) return null;
        String color = colorValue.toString();
        String size = sizeValue.toString();
        for (InventoryClass inv : inventoryOptions) {
            if (inv.getFurnitureId() == furniture.getFurnitureId()
                    && inv.getWarehouseId() == warehouseId
                    && color.equals(inv.getInventoryColor())
                    && size.equals(inv.getInventorySize())
                    && inv.getInventoryCurrentQuantity() >= quantity) return inv;
        }
        return null;
    }

    private InventoryClass findInventoryRecordRegardlessOfQuantity(
            int furnitureId, int warehouseId, String color, String size) {
        for (InventoryClass inv : inventoryOptions) {
            if (inv.getFurnitureId() == furnitureId
                    && inv.getWarehouseId() == warehouseId
                    && color.equals(inv.getInventoryColor())
                    && size.equals(inv.getInventorySize())) return inv;
        }
        return null;
    }

    private void updateRowPrice(int row) {
        Object warehouseValue = tableModel.getValueAt(row, 5);
        if (!(warehouseValue instanceof WarehouseClass)) {
            clearRowCells(row, 6, 7);
            return;
        }
        WarehouseClass warehouse = (WarehouseClass) warehouseValue;
        InventoryClass inv = findInventoryRecord(row, warehouse.getWarehouseId());
        if (inv == null) {
            clearRowCells(row, 5, 6, 7);
            return;
        }
        BigDecimal unitPrice = inv.getInventorySellingPrice();
        int quantity = getRequestedQuantity(row);
        if (unitPrice == null || quantity <= 0) {
            clearRowCells(row, 6, 7);
            return;
        }
        BigDecimal rowTotal = unitPrice.multiply(BigDecimal.valueOf(quantity))
                .setScale(2, RoundingMode.HALF_UP);
        setModelValueSilently(row, 6, unitPrice);
        setModelValueSilently(row, 7, rowTotal);
    }

    private void clearRowCells(int row, int... columns) {
        updatingTableModel = true;
        try { for (int column : columns) tableModel.setValueAt(null, row, column); }
        finally { updatingTableModel = false; }
    }

    private void setModelValueSilently(int row, int column, Object value) {
        updatingTableModel = true;
        try { tableModel.setValueAt(value, row, column); }
        finally { updatingTableModel = false; }
    }

    private boolean isFurnitureRowComplete(int row) {
        if (row < 0 || row >= tableModel.getRowCount()) return false;
        return getSelectedFurniture(row) != null
                && tableModel.getValueAt(row, 2) != null
                && tableModel.getValueAt(row, 3) != null
                && tableModel.getValueAt(row, 5) instanceof WarehouseClass
                && getRequestedQuantity(row) > 0;
    }

    private boolean isBlankRow(int row) {
        if (tableModel.getValueAt(row, 1) != null) return false;
        int[] columns = {2, 3, 5, 6, 7};
        for (int column : columns) if (tableModel.getValueAt(row, column) != null) return false;
        return getRequestedQuantity(row) == 1;
    }

    private void ensureEmptyFurnitureRow() {
        if (mode == Mode.VIEW) return;
        int last = tableModel.getRowCount() - 1;
        if (last < 0 || isFurnitureRowComplete(last)) {
            tableModel.addRow(new Object[]{tableModel.getRowCount() + 1,
                null, null, null, 1, null, null, null, "Delete"});
        }
    }

    private void updateFurnitureRowNumbers() {
        for (int row = 0; row < tableModel.getRowCount(); row++) {
            tableModel.setValueAt(row + 1, row, 0);
        }
    }

    private BigDecimal getHighestPurchasePrice(int furnitureId, int warehouseId,
            String color, String size) {
        BigDecimal highest = null;
        for (SupplymentClass supplyment : supplymentOptions) {
            if (supplyment.getFurnitureId() == furnitureId
                    && supplyment.getWarehouseId() == warehouseId
                    && color.equals(supplyment.getSuppliedColor())
                    && size.equals(supplyment.getSuppliedSize())) {
                BigDecimal price = supplyment.getFurniturePurchasePrice();
                if (price != null && (highest == null || price.compareTo(highest) > 0)) highest = price;
            }
        }
        return highest;
    }

    private BigDecimal calculatePromotionalRate(BigDecimal subtotal) {
        if (subtotal.compareTo(DISCOUNT_THRESHOLD) <= 0) return BigDecimal.ZERO.setScale(3);
        BigDecimal range = FULL_DISCOUNT_AT.subtract(DISCOUNT_THRESHOLD);
        BigDecimal progress = subtotal.subtract(DISCOUNT_THRESHOLD)
                .divide(range, 8, RoundingMode.DOWN);
        if (progress.compareTo(BigDecimal.ONE) > 0) progress = BigDecimal.ONE;
        return progress.multiply(MAX_PROMOTIONAL_DISCOUNT).setScale(3, RoundingMode.DOWN);
    }

    private BigDecimal calculateSafeRate(BigDecimal subtotal, BigDecimal totalCost) {
        if (subtotal.signum() <= 0) return BigDecimal.ZERO.setScale(3);
        BigDecimal minimumRevenue = totalCost.divide(
                BigDecimal.ONE.subtract(MIN_PROFIT_MARGIN), 8, RoundingMode.UP);
        BigDecimal maxDiscount = subtotal.subtract(minimumRevenue);
        if (maxDiscount.signum() <= 0) return BigDecimal.ZERO.setScale(3);
        return maxDiscount.divide(subtotal, 8, RoundingMode.DOWN).setScale(3, RoundingMode.DOWN);
    }

    private void updateOrderTotals() {
        BigDecimal subtotal = BigDecimal.ZERO;
        BigDecimal totalCost = BigDecimal.ZERO;
        boolean allComplete = true;
        boolean allCostsFound = purchaseCostsLoaded;
        boolean hasItem = false;

        for (int row = 0; row < tableModel.getRowCount(); row++) {
            Object furnitureValue = tableModel.getValueAt(row, 1);
            if (furnitureValue == null) {
                boolean hasOtherData = false;
                for (int col = 2; col <= 7; col++) {
                    if (tableModel.getValueAt(row, col) != null) { hasOtherData = true; break; }
                }
                if (hasOtherData) allComplete = false;
                continue;
            }
            hasItem = true;
            if (!isFurnitureRowComplete(row)) { allComplete = false; continue; }
            Object value = tableModel.getValueAt(row, 7);
            if (!(value instanceof BigDecimal)) { allComplete = false; continue; }
            subtotal = subtotal.add((BigDecimal) value);

            FurnitureClass furniture = getSelectedFurniture(row);
            String color = String.valueOf(tableModel.getValueAt(row, 2));
            String size = String.valueOf(tableModel.getValueAt(row, 3));
            WarehouseClass warehouse = (WarehouseClass) tableModel.getValueAt(row, 5);
            BigDecimal unitCost = getHighestPurchasePrice(furniture.getFurnitureId(),
                    warehouse.getWarehouseId(), color, size);
            if (unitCost == null) allCostsFound = false;
            else totalCost = totalCost.add(unitCost.multiply(BigDecimal.valueOf(getRequestedQuantity(row))));
        }

        BigDecimal promotionalRate = calculatePromotionalRate(subtotal);
        if (installmentButton.isSelected()) promotionalRate = BigDecimal.ZERO.setScale(3);
        else if (deliveryButton.isSelected()) {
            promotionalRate = promotionalRate.divide(new BigDecimal("2"), 8, RoundingMode.DOWN)
                    .setScale(3, RoundingMode.DOWN);
        }

        BigDecimal safeRate = allCostsFound ? calculateSafeRate(subtotal, totalCost) : BigDecimal.ZERO;
        BigDecimal minimumRevenue = allCostsFound && subtotal.signum() > 0
                ? totalCost.divide(BigDecimal.ONE.subtract(MIN_PROFIT_MARGIN), 8, RoundingMode.UP)
                : BigDecimal.ZERO;
        boolean marginSafe = allCostsFound && subtotal.signum() > 0
                && subtotal.multiply(BigDecimal.ONE.subtract(safeRate)).compareTo(minimumRevenue) >= 0;
        BigDecimal finalRate = promotionalRate.min(safeRate).setScale(3, RoundingMode.DOWN);
        BigDecimal discount = subtotal.multiply(finalRate).setScale(2, RoundingMode.DOWN);
        BigDecimal fee = deliveryButton.isSelected() ? DELIVERY_FEE : BigDecimal.ZERO;
        BigDecimal total = subtotal.subtract(discount).add(fee).setScale(2, RoundingMode.HALF_UP);

        calculatedSubtotal = subtotal.setScale(2, RoundingMode.HALF_UP);
        calculatedDiscountRate = finalRate;
        calculatedDiscountAmount = discount;
        calculatedDeliveryFee = fee;
        calculatedFinalTotal = total;
        costDataAvailable = allCostsFound;
        minimumMarginSatisfied = marginSafe;
        allFurnitureRowsComplete = hasItem && allComplete;

        subtotalLabel.setText("Before Discount: ₪" + calculatedSubtotal);
        discountLabel.setText("Discount (" + finalRate.multiply(new BigDecimal("100"))
                .setScale(1, RoundingMode.DOWN) + "%): -₪" + discount);
        deliveryFeeLabel.setText("Delivery Fee: ₪" + fee.setScale(2, RoundingMode.HALF_UP));
        totalLabel.setText("Total Amount: ₪" + total);

        if (installmentButton.isSelected()) updateMonthlyInstallmentLabel(total);
        else monthlyInstallmentLabel.setText("Monthly Installment: —");
    }

    private void updateMonthlyInstallmentLabel(BigDecimal total) {
        try {
            int count = Integer.parseInt(totalInstallmentsField.getText().trim());
            int down = Integer.parseInt(downPaymentField.getText().trim());
            BigDecimal remaining = total.subtract(BigDecimal.valueOf(down));
            if (count > 0 && down >= 0 && remaining.signum() >= 0) {
                BigDecimal monthly = remaining.divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP);
                monthlyInstallmentLabel.setText("₪" + monthly + " / month (last payment adjusted)");
            } else monthlyInstallmentLabel.setText("Monthly Installment: —");
        } catch (Exception ex) {
            monthlyInstallmentLabel.setText("Monthly Installment: —");
        }
    }

    private String emptyToNull(String value) {
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }

    private int parseRequiredInteger(JTextField field, String name, boolean allowZero) throws Exception {
        try {
            int value = Integer.parseInt(field.getText().trim());
            if (allowZero ? value < 0 : value <= 0) throw new NumberFormatException();
            return value;
        } catch (NumberFormatException ex) {
            throw new Exception(name + (allowZero
                    ? " must be zero or a positive integer."
                    : " must be a positive integer."));
        }
    }

    private List<OrderDetailsClass> collectOrderDetails() throws Exception {
        Map<String, OrderDetailsClass> detailsByKey = new LinkedHashMap<>();
        for (int row = 0; row < tableModel.getRowCount(); row++) {
            if (isBlankRow(row)) continue;
            if (!isFurnitureRowComplete(row)) {
                throw new Exception("Complete every furniture row or delete the unfinished row.");
            }
            FurnitureClass furniture = getSelectedFurniture(row);
            String color = String.valueOf(tableModel.getValueAt(row, 2));
            String size = String.valueOf(tableModel.getValueAt(row, 3));
            WarehouseClass warehouse = (WarehouseClass) tableModel.getValueAt(row, 5);
            int quantity = getRequestedQuantity(row);
            int warehouseId = warehouse.getWarehouseId();
            String key = furniture.getFurnitureId() + "|" + color + "|" + size;
            OrderDetailsClass existing = detailsByKey.get(key);
            if (existing == null) {
                OrderDetailsClass detail = new OrderDetailsClass();
                detail.setFurnitureId(furniture.getFurnitureId());
                detail.setOrderedColor(color);
                detail.setOrderedSize(size);
                detail.setOrderedQuantity(quantity);
                detail.setWarehouseId(warehouseId);
                detailsByKey.put(key, detail);
            } else {
                if (existing.getWarehouseId() != warehouseId) {
                    throw new Exception("The same furniture, color and size cannot be taken from two warehouses in one order because warehouse_id is not part of the ORDER_DETAILS primary key.");
                }
                existing.setOrderedQuantity(existing.getOrderedQuantity() + quantity);
            }
        }
        if (detailsByKey.isEmpty()) throw new Exception("Add at least one furniture item to the order.");
        return new ArrayList<>(detailsByKey.values());
    }

    // ------------------------------- SAVE ADD -------------------------------

    private void saveOrder() {
        if (mode != Mode.ADD) return;
        if (furnitureTable.isEditing() && !furnitureTable.getCellEditor().stopCellEditing()) return;

        try {
            inventoryOptions = new InventoryDB().getAllInventory();
            supplymentOptions = SupplymentDB.getAllSupplyments();
            purchaseCostsLoaded = true;
            updateOrderTotals();

            if (selectedCustomerId == null && !isNewCustomer) {
                throw new Exception("Enter an existing Customer ID or choose New Customer.");
            }
            if (isNewCustomer && (firstNameField.getText().trim().isEmpty()
                    || lastNameField.getText().trim().isEmpty()
                    || primaryPhoneField.getText().trim().isEmpty())) {
                throw new Exception("First name, last name and primary phone are required.");
            }

            List<OrderDetailsClass> details = collectOrderDetails();
            if (!costDataAvailable) throw new Exception("Purchase cost was not found for one or more selected items. No safe discount can be calculated.");
            if (!minimumMarginSatisfied) throw new Exception("The selected items do not provide the required 15% gross profit margin even before discount.");

            String paymentType = installmentButton.isSelected() ? "Installment" : "Cash";
            String receivingType = deliveryButton.isSelected() ? "Delivery" : "Pickup";
            int totalInstallments = 0;
            int downPayment = 0;
            LocalDate finalDueDate = null;
            if (installmentButton.isSelected()) {
                totalInstallments = parseRequiredInteger(totalInstallmentsField, "Total installments", false);
                downPayment = parseRequiredInteger(downPaymentField, "Down payment", true);
                if (finalDateDueChooser.getDate() == null) throw new Exception("Choose the final installment due date.");
                finalDueDate = new java.sql.Date(finalDateDueChooser.getDate().getTime()).toLocalDate();
                if (finalDueDate.isBefore(LocalDate.now())) throw new Exception("Final due date cannot be in the past.");
                if (BigDecimal.valueOf(downPayment).compareTo(calculatedFinalTotal) > 0) throw new Exception("Down payment cannot exceed the order total.");
            }

            LocalDate deliveryDate = null;
            String selectedVan = null;
            ArrayList<DeliveryStaffClass> teamMembers = new ArrayList<>();
            int buildingNo = 0;
            int floorNo = 0;
            if (deliveryButton.isSelected()) {
                if (deliveryDateChooser.getDate() == null) throw new Exception("Choose a delivery date.");
                deliveryDate = new java.sql.Date(deliveryDateChooser.getDate().getTime()).toLocalDate();
                if (deliveryDate.isBefore(LocalDate.now())) throw new Exception("Delivery date cannot be in the past.");
                Object selectedTeam = deliveryTeamCombo.getSelectedItem();
                if (!(selectedTeam instanceof String)) throw new Exception("Choose an available delivery team.");
                selectedVan = (String) selectedTeam;
                ArrayList<String> availableTeams = new DeliveryStaffDB().getAvailableTeams(deliveryDate);
                if (!availableTeams.contains(selectedVan)) throw new Exception("This delivery team is no longer available on the selected date. Choose another team.");
                ArrayList<DeliveryStaffClass> rawMembers = new DeliveryStaffDB().getTeamMembers(selectedVan);
                Set<Integer> uniqueIds = new LinkedHashSet<>();
                for (DeliveryStaffClass staff : rawMembers) if (uniqueIds.add(staff.getEmployeeId())) teamMembers.add(staff);
                if (teamMembers.size() != 3) throw new Exception("The selected delivery team must contain exactly three different employees.");
                if (cityField.getText().trim().isEmpty() || streetField.getText().trim().isEmpty()) throw new Exception("Delivery city and street are required.");
                buildingNo = parseRequiredInteger(buildingNoField, "Building number", false);
                floorNo = parseRequiredInteger(floorNoField, "Floor number", true);
            }

            try (Connection con = JDBConnection.getConnection()) {
                boolean oldAutoCommit = con.getAutoCommit();
                con.setAutoCommit(false);
                try {
                    int customerId;
                    if (isNewCustomer) {
                        CustomerClass customer = new CustomerClass();
                        customer.setCustomerFirstName(firstNameField.getText().trim());
                        customer.setCustomerMiddleName(emptyToNull(middleNameField.getText()));
                        customer.setCustomerLastName(lastNameField.getText().trim());
                        customer.setCustomerPrimaryPhone(primaryPhoneField.getText().trim());
                        customer.setCustomerSecondaryPhone(emptyToNull(secondaryPhoneField.getText()));
                        customerId = new CustomerDB().insertCustomer(con, customer);
                        if (customerId <= 0) throw new SQLException("Could not save the new customer.");
                    } else customerId = selectedCustomerId;

                    OrderClass order = new OrderClass();
                    order.setCustomerId(customerId);
                    order.setOrderDate(LocalDate.now());
                    order.setOrderPaymentType(paymentType);
                    order.setOrderReceivingType(receivingType);
                    order.setDiscountRate(calculatedDiscountRate);
                    int savedOrderId = new OrderDB().insertOrder(con, order);
                    if (savedOrderId <= 0) throw new SQLException("Could not save the order.");

                    OrderDetailsDB detailsDB = new OrderDetailsDB();
                    for (OrderDetailsClass detail : details) {
                        detail.setOrderId(savedOrderId);
                        if (!detailsDB.insertOrderDetails(con, detail)) throw new SQLException("Could not save one of the order details.");
                    }

                    if (installmentButton.isSelected()) {
                        InstallmentClass installment = new InstallmentClass();
                        installment.setTotalInstallments(totalInstallments);
                        installment.setDownPayment(downPayment);
                        installment.setInstallmentStatus("Active");
                        installment.setFinalDateDue(finalDueDate);
                        installment.setOrderId(savedOrderId);
                        int installmentId = new InstallmentDB().insertInstallment(con, installment);
                        if (installmentId <= 0) throw new SQLException("Could not save the installment plan.");
                    }

                    if (deliveryButton.isSelected()) {
                        DeliveryOrderClass link = new DeliveryOrderClass();
                        link.setOrderId(savedOrderId);
                        int deliveryId = new DeliveryOrderDB().insertDeliveryOrder(con, link);
                        if (deliveryId <= 0) throw new SQLException("Could not create the delivery record.");
                        DeliveryDB deliveryDB = new DeliveryDB();
                        for (DeliveryStaffClass staff : teamMembers) {
                            DeliveryClass delivery = new DeliveryClass();
                            delivery.setDeliveryId(deliveryId);
                            delivery.setEmployeeId(staff.getEmployeeId());
                            delivery.setDeliveryDate(deliveryDate);
                            delivery.setDeliveryCity(cityField.getText().trim());
                            delivery.setDeliveryStreet(streetField.getText().trim());
                            delivery.setDeliveryBuildingNo(buildingNo);
                            delivery.setDeliveryFloorNo(floorNo);
                            delivery.setDeliveryStatus("Pending");
                            if (!deliveryDB.insertDelivery(con, delivery)) throw new SQLException("Could not save all delivery team members.");
                        }
                    }
                    con.commit();
                } catch (Exception ex) {
                    try { con.rollback(); } catch (SQLException rollbackError) { ex.addSuppressed(rollbackError); }
                    throw ex;
                } finally {
                    try { con.setAutoCommit(oldAutoCommit); } catch (SQLException ignored) { }
                }
            }

            JOptionPane.showMessageDialog(this, "Order saved successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            onBack.run();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Order was not saved:\n" + ex.getMessage(),
                    "Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ------------------------- VIEW / EDIT MODE ----------------------------

    private void buildExistingOrderLayout() {
        setLayout(new BorderLayout(10, 10));
        setBackground(UITheme.BACKGROUND);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        top.setOpaque(false);
        UITheme.styleButton(backButton);
        backButton.addActionListener(e -> onBack.run());
        top.add(backButton);

        // These panels must be built before being placed in the page.
        buildInstallmentPanel();
        buildDeliveryPanel();

        totalInstallmentsField.setEditable(false);
downPaymentField.setEditable(false);

cityField.setEditable(false);
streetField.setEditable(false);
buildingNoField.setEditable(false);
floorNoField.setEditable(false);

finalDateDueChooser.setEnabled(false);
deliveryDateChooser.setEnabled(false);
deliveryTeamCombo.setEnabled(false);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(UITheme.BACKGROUND);
        body.setOpaque(true);

        body.add(createPlainSection("Customer Information"));
        customerFieldsPanel.removeAll();
        customerFieldsPanel.setLayout(new GridLayout(2, 3, 12, 6));
        customerFieldsPanel.setOpaque(false);
        addCustomerField("First Name", firstNameField);
        addCustomerField("Middle Name", middleNameField);
        addCustomerField("Last Name", lastNameField);
        addCustomerField("Primary Phone", primaryPhoneField);
        addCustomerField("Secondary Phone", secondaryPhoneField);
        body.add(customerFieldsPanel);
        body.add(Box.createVerticalStrut(10));

        body.add(createPlainSection("Order Information"));
        JPanel orderInfo = new JPanel(new GridLayout(1, 3, 12, 6));
        orderInfo.setOpaque(false);
        orderInfo.add(createInputGroup("Order Date", existingOrderDateField));
        orderInfo.add(createInputGroup("Payment Type", existingPaymentTypeField));
        orderInfo.add(createInputGroup("Receiving Type", existingReceivingTypeField));
        body.add(orderInfo);
        body.add(Box.createVerticalStrut(10));

        body.add(createPlainSection("Furniture Information"));
        existingFurniturePanel.setOpaque(false);
        body.add(existingFurniturePanel);
        body.add(Box.createVerticalStrut(10));
        body.add(installmentPanel);
        body.add(Box.createVerticalStrut(8));
        body.add(deliveryPanel);

        JPanel totals = new JPanel(new GridLayout(2, 2, 12, 6));
        totals.setOpaque(false);
        UITheme.styleLabel(subtotalLabel);
        UITheme.styleLabel(discountLabel);
        UITheme.styleLabel(deliveryFeeLabel);
        UITheme.styleLabel(totalLabel);
        totals.add(subtotalLabel);
        totals.add(discountLabel);
        totals.add(deliveryFeeLabel);
        totals.add(totalLabel);
        body.add(Box.createVerticalStrut(10));
        body.add(totals);

        JScrollPane scroll = new JScrollPane(body);
        scroll.setBorder(null);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getViewport().setBackground(UITheme.BACKGROUND);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        footer.setOpaque(false);
        UITheme.styleButton(editExistingButton);
        editExistingButton.addActionListener(e -> {
            if (!existingEditEnabled) enableExistingOrderEditing();
            else saveExistingOrderChanges();
        });
        footer.add(editExistingButton);

        add(top, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        setCustomerFieldsEditable(false);
        existingOrderDateField.setEditable(false);
        existingPaymentTypeField.setEditable(false);
        existingReceivingTypeField.setEditable(false);
        installmentPanel.setVisible(false);
        deliveryPanel.setVisible(false);
    }

    private JPanel createPlainSection(String title) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
        panel.setOpaque(false);
        JLabel label = new JLabel(title);
        UITheme.styleLabel(label);
        panel.add(label);
        return panel;
    }

    private JTextField createExistingField(String value) {
        JTextField field = new JTextField(value == null ? "" : value);
        field.setEditable(false);
        UITheme.styleTextField(field);
        return field;
    }

    private void loadExistingOrderForDisplay() {
        try {
            if (orderId == null) throw new Exception("Missing order ID.");
            OrderClass order = new OrderDB().getOrderById(orderId);
            if (order == null) throw new Exception("Order not found.");

            loadedPaymentType = order.getOrderPaymentType();
            loadedReceivingType = order.getOrderReceivingType();
            loadedDiscountRate = order.getDiscountRate() == null ? BigDecimal.ZERO : order.getDiscountRate();

            CustomerClass customer = new CustomerDB().getCustomerById(order.getCustomerId());
            if (customer == null) throw new Exception("Customer not found.");
            selectedCustomerId = customer.getCustomerId();
            firstNameField.setText(customer.getCustomerFirstName());
            middleNameField.setText(customer.getCustomerMiddleName());
            lastNameField.setText(customer.getCustomerLastName());
            primaryPhoneField.setText(customer.getCustomerPrimaryPhone());
            secondaryPhoneField.setText(customer.getCustomerSecondaryPhone());

            existingOrderDateField.setText(String.valueOf(order.getOrderDate()));
            existingPaymentTypeField.setText(loadedPaymentType);
            existingReceivingTypeField.setText(loadedReceivingType);

            existingFurniturePanel.removeAll();
            existingEditableFields.clear();
            existingEditableDates.clear();
            existingEditableCombos.clear();
            existingQuantityFields.clear();
            loadedExistingDetails.clear();

            ArrayList<OrderDetailsClass> details = new OrderDetailsDB().getOrderDetailsByOrderId(orderId);
            BigDecimal subtotal = BigDecimal.ZERO;
            int itemNo = 1;
            for (OrderDetailsClass detail : details) {
                FurnitureClass furniture = findFurnitureById(detail.getFurnitureId());
                WarehouseClass warehouse = findWarehouseById(detail.getWarehouseId());
                InventoryClass inventory = findInventoryRecordRegardlessOfQuantity(
                        detail.getFurnitureId(), detail.getWarehouseId(),
                        detail.getOrderedColor(), detail.getOrderedSize());
                if (inventory == null || inventory.getInventorySellingPrice() == null) {
                    throw new Exception("The current selling price for furniture ID "
                            + detail.getFurnitureId() + " could not be retrieved.");
                }

                BigDecimal unitPrice = inventory.getInventorySellingPrice();
                BigDecimal rowTotal = unitPrice.multiply(BigDecimal.valueOf(detail.getOrderedQuantity()))
                        .setScale(2, RoundingMode.HALF_UP);
                subtotal = subtotal.add(rowTotal);

                JPanel itemPanel = new JPanel(new GridLayout(2, 4, 10, 6));
                itemPanel.setOpaque(false);
                JLabel itemTitle = new JLabel("Furniture Item " + itemNo++);
                UITheme.styleLabel(itemTitle);
                itemPanel.add(itemTitle);
                itemPanel.add(createInputGroup("Furniture", createExistingField(
                        furniture == null ? "Furniture ID: " + detail.getFurnitureId() : String.valueOf(furniture))));
                itemPanel.add(createInputGroup("Color", createExistingField(detail.getOrderedColor())));
                itemPanel.add(createInputGroup("Size", createExistingField(detail.getOrderedSize())));

                JTextField quantityField = createExistingField(String.valueOf(detail.getOrderedQuantity()));
                existingQuantityFields.add(quantityField);
                existingEditableFields.add(quantityField);
                itemPanel.add(createInputGroup("Quantity", quantityField));
                itemPanel.add(createInputGroup("Warehouse", createExistingField(
                        warehouse == null ? "Warehouse ID: " + detail.getWarehouseId() : String.valueOf(warehouse))));
                itemPanel.add(createInputGroup("Unit Price", createExistingField("₪" + unitPrice)));
                itemPanel.add(createInputGroup("Total Price", createExistingField("₪" + rowTotal)));
                existingFurniturePanel.add(itemPanel);
                loadedExistingDetails.add(detail);
            }
            if (details.isEmpty()) throw new Exception("This order has no furniture details.");

            BigDecimal discount = subtotal.multiply(loadedDiscountRate).setScale(2, RoundingMode.DOWN);
            BigDecimal fee = "Delivery".equalsIgnoreCase(loadedReceivingType) ? DELIVERY_FEE : BigDecimal.ZERO;
            BigDecimal finalTotal = subtotal.subtract(discount).add(fee).setScale(2, RoundingMode.HALF_UP);
            setExistingTotals(subtotal, discount, loadedDiscountRate, fee, finalTotal);
            loadExistingConditionalInformation(order, finalTotal);

            existingFurniturePanel.revalidate();
            existingFurniturePanel.repaint();
            revalidate();
            repaint();
        } catch (Exception ex) {
            ex.printStackTrace();
            editExistingButton.setEnabled(false);
            JOptionPane.showMessageDialog(this,
                    "Could not load order details: " + ex.getMessage(),
                    "Loading Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private FurnitureClass findFurnitureById(int id) {
        for (FurnitureClass furniture : furnitureOptions) {
            if (furniture.getFurnitureId() == id) return furniture;
        }
        return null;
    }

    private void setExistingTotals(BigDecimal subtotal, BigDecimal discount,
            BigDecimal rate, BigDecimal fee, BigDecimal total) {
        subtotalLabel.setText("Before Discount: ₪" + subtotal.setScale(2, RoundingMode.HALF_UP));
        discountLabel.setText("Discount (" + rate.multiply(new BigDecimal("100"))
                .setScale(1, RoundingMode.DOWN) + "%): -₪" + discount.setScale(2, RoundingMode.HALF_UP));
        deliveryFeeLabel.setText("Delivery Fee: ₪" + fee.setScale(2, RoundingMode.HALF_UP));
        totalLabel.setText("Final Total: ₪" + total.setScale(2, RoundingMode.HALF_UP));
    }

    // Uses the schema tables directly so this screen does not depend on optional
    // retrieval methods in InstallmentDB / DeliveryOrderDB / DeliveryDB.
    private void loadExistingConditionalInformation(OrderClass order, BigDecimal finalTotal)
            throws SQLException {
        if ("Installment".equalsIgnoreCase(order.getOrderPaymentType())) {

    String sql =
            "SELECT total_installments, down_payment, final_date_due "
            + "FROM installment WHERE order_id = ?";

    boolean planFound = false;

    // Clear the fields before loading the plan.
    totalInstallmentsField.setText("");
    downPaymentField.setText("");
    finalDateDueChooser.setDate(null);
    originalFinalDueDate = null;

    try (Connection con = getConnectionSafely();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, orderId);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                planFound = true;

                totalInstallmentsField.setText(
                        String.valueOf(rs.getInt("total_installments"))
                );

                downPaymentField.setText(
                        String.valueOf(rs.getInt("down_payment"))
                );

                java.sql.Date due =
                        rs.getDate("final_date_due");

                if (due != null) {

                    finalDateDueChooser.setDate(
                            new java.util.Date(due.getTime())
                    );

                    originalFinalDueDate = due.toLocalDate();
                }
            }
        }
    }

    // Allow editing the installment information.
    if (!existingEditableFields.contains(totalInstallmentsField)) {
        existingEditableFields.add(totalInstallmentsField);
    }

    if (!existingEditableFields.contains(downPaymentField)) {
        existingEditableFields.add(downPaymentField);
    }

    if (!existingEditableDates.contains(finalDateDueChooser)) {
        existingEditableDates.add(finalDateDueChooser);
    }

    installmentPanel.setVisible(true);

    if (planFound) {

        updateExistingMonthlyLabel(finalTotal);

    } else {

        monthlyInstallmentLabel.setText(
                "Monthly Installment: —"
        );
    }

} else {

    installmentPanel.setVisible(false);

    monthlyInstallmentLabel.setText(
            "Monthly Installment: —"
    );
}

        if ("Delivery".equalsIgnoreCase(order.getOrderReceivingType())) {
            String sql = "SELECT d.delivery_id, d.delivery_date, d.delivery_city, d.delivery_street, "
                    + "d.delivery_building_no, d.delivery_floor_no, ds.delivery_van_license "
                    + "FROM delivery_order link "
                    + "JOIN delivery d ON d.delivery_id = link.delivery_id "
                    + "LEFT JOIN delivery_staff ds ON ds.employee_id = d.employee_id "
                    + "WHERE link.order_id = ? ORDER BY d.employee_id LIMIT 1";
           try (Connection con = getConnectionSafely();
     PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, orderId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) throw new SQLException("Delivery information was not found for this order.");
                    loadedDeliveryId = rs.getInt("delivery_id");
                    java.sql.Date deliveryDate = rs.getDate("delivery_date");
                    if (deliveryDate != null) {
                        deliveryDateChooser.setDate(new java.util.Date(deliveryDate.getTime()));
                        originalDeliveryDate = deliveryDate.toLocalDate();
                    }
                    cityField.setText(rs.getString("delivery_city"));
                    streetField.setText(rs.getString("delivery_street"));
                    buildingNoField.setText(String.valueOf(rs.getInt("delivery_building_no")));
                    floorNoField.setText(String.valueOf(rs.getInt("delivery_floor_no")));
                    String van = rs.getString("delivery_van_license");
                    deliveryTeamCombo.removeAllItems();
                    if (van != null) deliveryTeamCombo.addItem(van);
                    deliveryTeamCombo.setSelectedItem(van);
                    deliveryTeamCombo.setEnabled(false); // Existing team is displayed, not reassigned here.
                }
            }
            existingEditableFields.add(cityField);
            existingEditableFields.add(streetField);
            existingEditableFields.add(buildingNoField);
            existingEditableFields.add(floorNoField);
            existingEditableDates.add(deliveryDateChooser);
            deliveryPanel.setVisible(true);
        } else {
            deliveryPanel.setVisible(false);
            loadedDeliveryId = null;
        }
    }

    private void updateExistingMonthlyLabel(BigDecimal finalTotal) {
        try {
            int count = Integer.parseInt(totalInstallmentsField.getText().trim());
            int down = Integer.parseInt(downPaymentField.getText().trim());
            BigDecimal remaining = finalTotal.subtract(BigDecimal.valueOf(down));
            if (count > 0 && down >= 0 && remaining.signum() >= 0) {
                BigDecimal monthly = remaining.divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP);
                monthlyInstallmentLabel.setText("₪" + monthly + " / month (last payment adjusted)");
            } else monthlyInstallmentLabel.setText("Monthly Installment: —");
        } catch (Exception ex) {
            monthlyInstallmentLabel.setText("Monthly Installment: —");
        }
    }

    private void enableExistingOrderEditing() {
        for (JTextField field : existingEditableFields) field.setEditable(true);
        for (JDateChooser chooser : existingEditableDates) chooser.setEnabled(true);
        for (JComboBox<?> combo : existingEditableCombos) combo.setEnabled(true);
        existingEditEnabled = true;
        editExistingButton.setText("Save Changes");
    }

    private void saveExistingOrderChanges() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to save the changes to this order?",
                "Confirm Changes", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (choice != JOptionPane.YES_OPTION) return;

        try {
            inventoryOptions = new InventoryDB().getAllInventory();
            supplymentOptions = SupplymentDB.getAllSupplyments();
            purchaseCostsLoaded = true;
            if (loadedExistingDetails.isEmpty()) throw new Exception("There are no order details to update.");

            List<Integer> newQuantities = new ArrayList<>();
            BigDecimal subtotal = BigDecimal.ZERO;
            BigDecimal totalCost = BigDecimal.ZERO;

            for (int i = 0; i < loadedExistingDetails.size(); i++) {
                OrderDetailsClass detail = loadedExistingDetails.get(i);
                int quantity = parseRequiredInteger(existingQuantityFields.get(i), "Quantity", false);
                InventoryClass inventory = findInventoryRecordRegardlessOfQuantity(
                        detail.getFurnitureId(), detail.getWarehouseId(),
                        detail.getOrderedColor(), detail.getOrderedSize());
                if (inventory == null || inventory.getInventorySellingPrice() == null) {
                    throw new Exception("Current selling price or inventory record is missing for furniture ID " + detail.getFurnitureId() + ".");
                }
                int oldQuantity = detail.getOrderedQuantity();
                int availableForThisOrder = inventory.getInventoryCurrentQuantity() + oldQuantity;
                if (quantity > availableForThisOrder) {
                    throw new Exception("Quantity for furniture ID " + detail.getFurnitureId()
                            + " exceeds available stock. Available for this order: " + availableForThisOrder + ".");
                }
                subtotal = subtotal.add(inventory.getInventorySellingPrice()
                        .multiply(BigDecimal.valueOf(quantity)));
                BigDecimal purchasePrice = getHighestPurchasePrice(detail.getFurnitureId(),
                        detail.getWarehouseId(), detail.getOrderedColor(), detail.getOrderedSize());
                if (purchasePrice == null) throw new Exception("Purchase cost is missing for furniture ID " + detail.getFurnitureId() + ".");
                totalCost = totalCost.add(purchasePrice.multiply(BigDecimal.valueOf(quantity)));
                newQuantities.add(quantity);
            }

            BigDecimal promotionalRate = calculatePromotionalRate(subtotal);
            if ("Installment".equalsIgnoreCase(loadedPaymentType)) promotionalRate = BigDecimal.ZERO;
            else if ("Delivery".equalsIgnoreCase(loadedReceivingType)) {
                promotionalRate = promotionalRate.divide(new BigDecimal("2"), 8, RoundingMode.DOWN);
            }
            BigDecimal safeRate = calculateSafeRate(subtotal, totalCost);
            BigDecimal minimumRevenue = totalCost.divide(BigDecimal.ONE.subtract(MIN_PROFIT_MARGIN), 8, RoundingMode.UP);
            if (subtotal.compareTo(minimumRevenue) < 0) {
                throw new Exception("The updated order does not meet the required 15% gross profit margin even before discount.");
            }
            BigDecimal newRate = promotionalRate.min(safeRate).setScale(3, RoundingMode.DOWN);
            BigDecimal discount = subtotal.multiply(newRate).setScale(2, RoundingMode.DOWN);
            BigDecimal fee = "Delivery".equalsIgnoreCase(loadedReceivingType) ? DELIVERY_FEE : BigDecimal.ZERO;
            BigDecimal finalTotal = subtotal.subtract(discount).add(fee).setScale(2, RoundingMode.HALF_UP);

            int newInstallments = 0;
            int newDownPayment = 0;
            LocalDate newFinalDueDate = null;
            if ("Installment".equalsIgnoreCase(loadedPaymentType)) {
                newInstallments = parseRequiredInteger(totalInstallmentsField, "Total installments", false);
                newDownPayment = parseRequiredInteger(downPaymentField, "Down payment", true);
                if (BigDecimal.valueOf(newDownPayment).compareTo(finalTotal) > 0) {
                    throw new Exception("Down payment cannot exceed the updated order total.");
                }
                if (finalDateDueChooser.getDate() == null) throw new Exception("Choose the final installment due date.");
                newFinalDueDate = new java.sql.Date(finalDateDueChooser.getDate().getTime()).toLocalDate();
                if (newFinalDueDate.isBefore(LocalDate.now())
                        && !newFinalDueDate.equals(originalFinalDueDate)) {
                    throw new Exception("The new final due date cannot be in the past.");
                }
            }

            LocalDate newDeliveryDate = null;
            int building = 0;
            int floor = 0;
            if ("Delivery".equalsIgnoreCase(loadedReceivingType)) {
                if (loadedDeliveryId == null) throw new Exception("Delivery record is missing.");
                if (deliveryDateChooser.getDate() == null) throw new Exception("Choose the delivery date.");
                newDeliveryDate = new java.sql.Date(deliveryDateChooser.getDate().getTime()).toLocalDate();
                if (newDeliveryDate.isBefore(LocalDate.now())
                        && !newDeliveryDate.equals(originalDeliveryDate)) {
                    throw new Exception("The new delivery date cannot be in the past.");
                }
                
                if (!newDeliveryDate.equals(originalDeliveryDate)) {
    Object currentTeam = deliveryTeamCombo.getSelectedItem();

    if (!(currentTeam instanceof String)
            || !new DeliveryStaffDB().getAvailableTeams(newDeliveryDate)
                    .contains((String) currentTeam)) {
        throw new Exception("The current delivery team is not available on the new date. Please choose another date.");
    }
}
                
                if (cityField.getText().trim().isEmpty() || streetField.getText().trim().isEmpty()) {
                    throw new Exception("Delivery city and street are required.");
                }
                building = parseRequiredInteger(buildingNoField, "Building number", false);
                floor = parseRequiredInteger(floorNoField, "Floor number", true);
            }

            try (Connection con = JDBConnection.getConnection()) {
                boolean oldAutoCommit = con.getAutoCommit();
                con.setAutoCommit(false);
                try {
                    String lockStockSql = "SELECT supplyment_id FROM supplyment "
                            + "WHERE furniture_id = ? AND warehouse_id = ? "
                            + "AND supplied_color = ? AND supplied_size = ? "
                            + "ORDER BY supplyment_id FOR UPDATE";
                    String availableStockSql = "SELECT "
                            + "COALESCE((SELECT SUM(supplied_quantity) FROM supplyment "
                            + "WHERE furniture_id = ? AND warehouse_id = ? "
                            + "AND supplied_color = ? AND supplied_size = ?), 0) "
                            + "- COALESCE((SELECT SUM(ordered_quantity) FROM order_details "
                            + "WHERE furniture_id = ? AND warehouse_id = ? "
                            + "AND ordered_color = ? AND ordered_size = ? AND order_id <> ?), 0) "
                            + "AS available_quantity";
                    for (int i = 0; i < loadedExistingDetails.size(); i++) {
                        OrderDetailsClass d = loadedExistingDetails.get(i);
                        try (PreparedStatement lockPs = con.prepareStatement(lockStockSql)) {
                            lockPs.setInt(1, d.getFurnitureId());
                            lockPs.setInt(2, d.getWarehouseId());
                            lockPs.setString(3, d.getOrderedColor());
                            lockPs.setString(4, d.getOrderedSize());
                            try (ResultSet lockRs = lockPs.executeQuery()) {
                                boolean foundSupplyment = false;
                                while (lockRs.next()) foundSupplyment = true;
                                if (!foundSupplyment) {
                                    throw new SQLException("Stock source is missing for furniture ID " + d.getFurnitureId() + ".");
                                }
                            }
                        }
                        try (PreparedStatement stockPs = con.prepareStatement(availableStockSql)) {
                            stockPs.setInt(1, d.getFurnitureId());
                            stockPs.setInt(2, d.getWarehouseId());
                            stockPs.setString(3, d.getOrderedColor());
                            stockPs.setString(4, d.getOrderedSize());
                            stockPs.setInt(5, d.getFurnitureId());
                            stockPs.setInt(6, d.getWarehouseId());
                            stockPs.setString(7, d.getOrderedColor());
                            stockPs.setString(8, d.getOrderedSize());
                            stockPs.setInt(9, orderId);
                            try (ResultSet stockRs = stockPs.executeQuery()) {
                                if (!stockRs.next()) {
                                    throw new SQLException("Could not verify available stock for furniture ID " + d.getFurnitureId() + ".");
                                }
                                int available = stockRs.getInt("available_quantity");
                                if (newQuantities.get(i) > available) {
                                    throw new SQLException("Insufficient stock for furniture ID " + d.getFurnitureId()
                                            + ". Available quantity excluding this order: " + available + ".");
                                }
                            }
                        }
                    }

                    String detailSql = "UPDATE order_details SET ordered_quantity = ? "
                            + "WHERE order_id = ? AND furniture_id = ? AND ordered_color = ? "
                            + "AND ordered_size = ? AND warehouse_id = ?";
                    try (PreparedStatement ps = con.prepareStatement(detailSql)) {
                        for (int i = 0; i < loadedExistingDetails.size(); i++) {
                            OrderDetailsClass d = loadedExistingDetails.get(i);
                            ps.setInt(1, newQuantities.get(i));
                            ps.setInt(2, orderId);
                            ps.setInt(3, d.getFurnitureId());
                            ps.setString(4, d.getOrderedColor());
                            ps.setString(5, d.getOrderedSize());
                            ps.setInt(6, d.getWarehouseId());
                            if (ps.executeUpdate() != 1) throw new SQLException("Could not update one of the order detail rows.");
                        }
                    }

                    try (PreparedStatement ps = con.prepareStatement(
                            "UPDATE orders SET discount_rate = ? WHERE order_id = ?")) {
                        ps.setBigDecimal(1, newRate);
                        ps.setInt(2, orderId);
                        if (ps.executeUpdate() != 1) throw new SQLException("Could not update the order discount.");
                    }

                    if ("Installment".equalsIgnoreCase(loadedPaymentType)) {

    int updatedRows;

    // First, try to update the existing installment plan.
    try (PreparedStatement ps = con.prepareStatement(
            "UPDATE installment SET "
            + "total_installments = ?, "
            + "down_payment = ?, "
            + "final_date_due = ? "
            + "WHERE order_id = ?")) {

        ps.setInt(1, newInstallments);
        ps.setInt(2, newDownPayment);

        ps.setDate(
                3,
                java.sql.Date.valueOf(newFinalDueDate)
        );

        ps.setInt(4, orderId);

        updatedRows = ps.executeUpdate();
    }

    // If no installment plan exists, create a new one.
    if (updatedRows == 0) {

        InstallmentClass installment =
                new InstallmentClass();

        installment.setOrderId(orderId);
        installment.setTotalInstallments(newInstallments);
        installment.setDownPayment(newDownPayment);
        installment.setFinalDateDue(newFinalDueDate);
        installment.setInstallmentStatus("Active");

        int installmentId =
                new InstallmentDB().insertInstallment(
                        con,
                        installment
                );

        if (installmentId <= 0) {
            throw new SQLException(
                    "Could not create the missing installment plan."
            );
        }
    }
}

                    if ("Delivery".equalsIgnoreCase(loadedReceivingType)) {
                        try (PreparedStatement ps = con.prepareStatement(
                                "UPDATE delivery SET delivery_date = ?, delivery_city = ?, delivery_street = ?, delivery_building_no = ?, delivery_floor_no = ? WHERE delivery_id = ?")) {
                            ps.setDate(1, java.sql.Date.valueOf(newDeliveryDate));
                            ps.setString(2, cityField.getText().trim());
                            ps.setString(3, streetField.getText().trim());
                            ps.setInt(4, building);
                            ps.setInt(5, floor);
                            ps.setInt(6, loadedDeliveryId);
                            if (ps.executeUpdate() < 1) throw new SQLException("Could not update delivery information.");
                        }
                    }
                    con.commit();
                } catch (Exception ex) {
                    try { con.rollback(); } catch (SQLException rollbackError) { ex.addSuppressed(rollbackError); }
                    throw ex;
                } finally {
                    try { con.setAutoCommit(oldAutoCommit); } catch (SQLException ignored) { }
                }
            }

            JOptionPane.showMessageDialog(this, "Order changes saved successfully.",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            onBack.run();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Changes were not saved:\n" + ex.getMessage(),
                    "Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    private Connection getConnectionSafely() throws SQLException {
    try {
        return JDBConnection.getConnection();
    } catch (Exception ex) {
        throw new SQLException("Database connection failed.", ex);
    }
}
}
