
package com.mycompany.furnitureshowroom.gui;

// Java AWT
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;

// Java Date and Time
import java.time.LocalDate;

// Java Math
import java.math.BigDecimal;
import java.math.RoundingMode;

// Java Collections
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

// Java Swing
import javax.swing.*;

// Swing Table
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableCellEditor;

// Project Classes
import com.mycompany.furnitureshowroom.classes.CustomerClass;
import com.mycompany.furnitureshowroom.classes.FurnitureClass;
import com.mycompany.furnitureshowroom.classes.InventoryClass;
import com.mycompany.furnitureshowroom.classes.WarehouseClass;

// Database Access
import com.mycompany.furnitureshowroom.db_access.CustomerDB;
import com.mycompany.furnitureshowroom.db_access.FurnitureDB;
import com.mycompany.furnitureshowroom.db_access.InventoryDB;
import com.mycompany.furnitureshowroom.db_access.WarehouseDB;

// Date Chooser
import com.toedter.calendar.JDateChooser;

public class OrderFormPanel extends JPanel {

    // Defines why this panel is being displayed.
    public enum Mode {
        ADD, VIEW, EDIT
    }

    private final Mode mode;
    private final Integer orderId;
    private final Runnable onBack;

    // Main content: customer and order information.
    private final JPanel contentPanel = new JPanel();

    // Furniture section stays outside the main scroll pane.
    private final JPanel orderDetailsPanel =
            new JPanel(new BorderLayout(8, 8));

    // Bottom action buttons.
    private final JPanel footerPanel =
            new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));

    private final JButton backButton =
            new JButton("← Back to Orders");

    private final JButton cancelButton =
            new JButton("Cancel");

    private final JButton saveButton =
            new JButton("Save Order");

   /* private final JButton addFurnitureButton =
            new JButton("+ Add Furniture");*/

    // Customer search controls.
    private final JTextField customerIdField =
            new JTextField(15);

    private final JButton newCustomerButton =
            new JButton("New Customer");

    // Customer information fields.
    private final JTextField firstNameField =
            new JTextField(15);

    private final JTextField middleNameField =
            new JTextField(15);

    private final JTextField lastNameField =
            new JTextField(15);

    private final JTextField primaryPhoneField =
            new JTextField(15);

    private final JTextField secondaryPhoneField =
            new JTextField(15);

    // Holds customer fields in three columns.
    private final JPanel customerFieldsPanel =
            new JPanel(new GridLayout(0, 3, 15, 12));

    private Integer selectedCustomerId;
    private boolean isNewCustomer = false;

    // Order date is generated automatically.
    private final JLabel orderDateLabel =
            new JLabel("Order Date: " + LocalDate.now());

    // Payment options.
    private final JRadioButton cashButton =
            new JRadioButton("Cash", true);

    private final JRadioButton installmentButton =
            new JRadioButton("Installment");

    // Receiving options.
    private final JRadioButton pickupButton =
            new JRadioButton("Pickup", true);

    private final JRadioButton deliveryButton =
            new JRadioButton("Delivery");

    // Additional information panels.
    private final JPanel installmentPanel = new JPanel();
    private final JPanel deliveryPanel = new JPanel();

    // Installment fields.
    private final JTextField totalInstallmentsField =
            new JTextField(10);

    private final JTextField downPaymentField =
            new JTextField(10);

    private final JDateChooser finalDateDueChooser =
            new JDateChooser();

    // Delivery fields.
    private final JTextField cityField = new JTextField(10);
    private final JTextField streetField = new JTextField(10);
    private final JTextField buildingNoField = new JTextField(10);
    private final JTextField floorNoField = new JTextField(10);

    // Furniture table columns.
    private final String[] columnNames = {
        "#",
        "Furniture Item",
        "Color",
        "Size",
        "Quantity",
        "Warehouse ID",
        "Unit Price",
        "Total Price",
        "Actions"
    };
    
private boolean updatingTableModel = false;

    private final DefaultTableModel tableModel =
        new DefaultTableModel(columnNames, 0) {

    @Override
    public boolean isCellEditable(int row, int column) {

        if (mode == Mode.VIEW) {
            return false;
        }

        // Furniture, Color, Size, Quantity,
        // Warehouse and Actions.
        return column == 1 ||
               column == 2 ||
               column == 3 ||
               column == 4 ||
               column == 5 ||
               column == 8;
    }

    @Override
    public void setValueAt(
            Object value,
            int row,
            int column) {

        if (row < 0 || row >= getRowCount()) {
            return;
        }

        super.setValueAt(value, row, column);

        // Prevent dependent updates from triggering each other.
        if (updatingTableModel) {
            return;
        }

        switch (column) {

            case 1:
                // Furniture changed:
                // Clear all dependent selections.
                clearRowCells(row, 2, 3, 5, 6, 7);
                break;

            case 2:
                // Color changed:
                // Clear Size, Warehouse and Prices.
                clearRowCells(row, 3, 5, 6, 7);
                break;

            case 3:
                // Size changed:
                // Clear Warehouse and Prices.
                clearRowCells(row, 5, 6, 7);
                break;

            case 4:
                // Quantity changed.
                WarehouseClass selectedWarehouse =
                        (WarehouseClass) getValueAt(row, 5);

                if (selectedWarehouse != null) {

                    InventoryClass inventory =
                            findInventoryRecord(
                                    row,
                                    selectedWarehouse.getWarehouseId()
                            );

                    if (inventory == null) {

                        clearRowCells(row, 5, 6, 7);

                    } else {

                        updateRowPrice(row);
                    }
                }
                break;

            case 5:
                // Warehouse changed.
                updateRowPrice(row);
                break;
        }

        // Add the next empty row only after completing this row.
        SwingUtilities.invokeLater(() -> {

            if (row < getRowCount() &&
                    row == getRowCount() - 1 &&
                    isFurnitureRowComplete(row)) {

                ensureEmptyFurnitureRow();
            }
        });
    }
};

    private final JTable furnitureTable =
            new JTable(tableModel);

    // Furniture records loaded from the database.
private List<FurnitureClass> furnitureOptions =
        new ArrayList<>();

// Inventory records with calculated available quantities.
private List<InventoryClass> inventoryOptions =
        new ArrayList<>();

// Registered warehouses.
private List<WarehouseClass> warehouseOptions =
        new ArrayList<>();

    // Constructor: receives the operation mode and return action.
  public OrderFormPanel(
        Mode mode,
        Integer orderId,
        Runnable onBack) {

    this.mode = mode;
    this.orderId = orderId;
    this.onBack = onBack;

    loadOrderData();

    buildLayout();
}

    // Loads the data needed by the furniture selection controls.
private void loadOrderData() {

    try {

        furnitureOptions =
                new FurnitureDB().getAllFurniture();

    } catch (Exception ex) {

        JOptionPane.showMessageDialog(
                this,
                "Could not load furniture: " + ex.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    try {

        inventoryOptions =
                new InventoryDB().getAllInventory();

    } catch (Exception ex) {

        JOptionPane.showMessageDialog(
                this,
                "Could not load inventory: " + ex.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    try {

        warehouseOptions =
                new WarehouseDB().getAllWarehouses();

    } catch (Exception ex) {

        JOptionPane.showMessageDialog(
                this,
                "Could not load warehouses: " + ex.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

    // Builds the complete page structure.
    private void buildLayout() {

        setLayout(new BorderLayout(10, 10));
        setBackground(UITheme.BACKGROUND);

        // Back navigation at the top.
        JPanel topPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 0, 0)
        );
        topPanel.setOpaque(false);

        UITheme.styleButton(backButton);

        backButton.setText("← Back to Orders");
        backButton.addActionListener(e -> onBack.run());

        topPanel.add(backButton);

        // Scrollable customer and order information.
        contentPanel.setLayout(
                new BoxLayout(contentPanel, BoxLayout.Y_AXIS)
        );

        contentPanel.setBackground(UITheme.BACKGROUND);
        contentPanel.setOpaque(true);

        contentPanel.add(createCustomerInformation());
        contentPanel.add(Box.createVerticalStrut(10));

        contentPanel.add(createOrderInformation());

        JScrollPane mainScrollPane =
                new JScrollPane(contentPanel);

        mainScrollPane.setVerticalScrollBarPolicy(
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        mainScrollPane.setHorizontalScrollBarPolicy(
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER
        );

        mainScrollPane.setBorder(null);
        mainScrollPane.getViewport().setBackground(
                UITheme.BACKGROUND
        );

        mainScrollPane.getVerticalScrollBar()
                .setUnitIncrement(16);

        // Furniture table is outside the main scroll area.
        buildOrderDetails();

        // Fixed footer.
        footerPanel.setOpaque(false);

        UITheme.styleButton(cancelButton);
        UITheme.styleButton(saveButton);

        cancelButton.addActionListener(e -> onBack.run());

        saveButton.setText(
                mode == Mode.EDIT ? "Save Changes" : "Save Order"
        );

        saveButton.setVisible(mode != Mode.VIEW);

        footerPanel.add(cancelButton);
        footerPanel.add(saveButton);

        // Groups the furniture table and footer together.
        JPanel bottomPanel = new JPanel(
                new BorderLayout(0, 8)
        );

        bottomPanel.setOpaque(false);

        bottomPanel.add(
                orderDetailsPanel,
                BorderLayout.CENTER
        );

        bottomPanel.add(
                footerPanel,
                BorderLayout.SOUTH
        );

        add(topPanel, BorderLayout.NORTH);
        add(mainScrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    // Creates a reusable card with a section title.
    private JPanel createSection(String title) {

        JPanel section = new JPanel(
                new BorderLayout(8, 8)
        );

        UITheme.styleCard(section);

        JLabel titleLabel = new JLabel(title);
        UITheme.styleLabel(titleLabel);

        section.add(titleLabel, BorderLayout.NORTH);

        return section;
    }

    // CUSTOMER INFORMATION
    private JPanel createCustomerInformation() {

        JPanel section =
                createSection("1. Customer Information");

        JPanel body = new JPanel(
                new BorderLayout(10, 10)
        );

        body.setOpaque(false);

        // Customer search row.
        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 5)
        );

        searchPanel.setOpaque(false);

        JLabel searchLabel = new JLabel("Customer ID:");
        UITheme.styleLabel(searchLabel);
        UITheme.styleTextField(customerIdField);

        UITheme.styleButton(newCustomerButton);

        searchPanel.add(searchLabel);
        searchPanel.add(customerIdField);
        searchPanel.add(newCustomerButton);

        // Each field is placed inside its own small panel.
        customerFieldsPanel.setOpaque(false);

        addCustomerField("First Name", firstNameField);
        addCustomerField("Middle Name", middleNameField);
        addCustomerField("Last Name", lastNameField);
        addCustomerField("Primary Phone", primaryPhoneField);
        addCustomerField("Secondary Phone", secondaryPhoneField);

        // In ADD mode, fields appear only after selecting a customer.
        customerFieldsPanel.setVisible(mode != Mode.ADD);

        // Search and new customer controls are only needed in ADD mode.
        searchPanel.setVisible(mode == Mode.ADD);

        body.add(searchPanel, BorderLayout.NORTH);
        body.add(customerFieldsPanel, BorderLayout.CENTER);

        section.add(body, BorderLayout.CENTER);

        customerIdField.addActionListener(
                e -> loadExistingCustomer()
        );

        newCustomerButton.addActionListener(
                e -> prepareNewCustomer()
        );

        return section;
    }

    // Creates one label and its corresponding input field.
    private JPanel createInputGroup(
            String labelText,
            JComponent input) {

        JPanel panel = new JPanel();

        panel.setLayout(
                new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        panel.setOpaque(false);

        JLabel label = new JLabel(labelText);
        UITheme.styleLabel(label);

        if (input instanceof JTextField) {
            UITheme.styleTextField((JTextField) input);
        }

        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(input);

        return panel;
    }

    // Adds a customer field to the horizontal grid.
    private void addCustomerField(
            String labelText,
            JTextField field) {

        customerFieldsPanel.add(
                createInputGroup(labelText, field)
        );
    }

    // Searches the database for an existing customer.
    private void loadExistingCustomer() {

        try {

            int customerId = Integer.parseInt(
                    customerIdField.getText().trim()
            );

            CustomerDB customerDB = new CustomerDB();

            CustomerClass customer =
                    customerDB.getCustomerById(customerId);

            if (customer == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Customer not found.",
                        "Search Error",
                        JOptionPane.WARNING_MESSAGE
                );

                clearCustomerFields();
                customerFieldsPanel.setVisible(false);
                selectedCustomerId = null;

                return;
            }

            // Fill the fields using the retrieved customer object.
            firstNameField.setText(
                    customer.getCustomerFirstName()
            );

            middleNameField.setText(
                    customer.getCustomerMiddleName()
            );

            lastNameField.setText(
                    customer.getCustomerLastName()
            );

            primaryPhoneField.setText(
                    customer.getCustomerPrimaryPhone()
            );

            secondaryPhoneField.setText(
                    customer.getCustomerSecondaryPhone()
            );

            setCustomerFieldsEditable(false);

            selectedCustomerId = customerId;
            isNewCustomer = false;

            customerFieldsPanel.setVisible(true);
            customerFieldsPanel.revalidate();
            customerFieldsPanel.repaint();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid Customer ID."
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Could not load customer: " + ex.getMessage()
            );
        }
    }

    // Prepares empty fields for a new customer.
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

    // Clears all customer input fields.
    private void clearCustomerFields() {

        firstNameField.setText("");
        middleNameField.setText("");
        lastNameField.setText("");
        primaryPhoneField.setText("");
        secondaryPhoneField.setText("");
    }

    // Controls whether customer fields can be edited.
    private void setCustomerFieldsEditable(boolean editable) {

        firstNameField.setEditable(editable);
        middleNameField.setEditable(editable);
        lastNameField.setEditable(editable);
        primaryPhoneField.setEditable(editable);
        secondaryPhoneField.setEditable(editable);
    }

    // ORDER INFORMATION
    private JPanel createOrderInformation() {

        JPanel section =
                createSection("2. Order Information");

        JPanel informationPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        informationPanel.setOpaque(false);

        // Automatic order date.
        JPanel datePanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 5)
        );

        datePanel.setOpaque(false);

        UITheme.styleLabel(orderDateLabel);
        datePanel.add(orderDateLabel);

        // Payment radio buttons.
        ButtonGroup paymentGroup = new ButtonGroup();

        paymentGroup.add(cashButton);
        paymentGroup.add(installmentButton);

        JPanel paymentPanel = createChoicePanel(
                "Payment Type",
                cashButton,
                installmentButton
        );

        // Receiving radio buttons.
        ButtonGroup receivingGroup = new ButtonGroup();

        receivingGroup.add(pickupButton);
        receivingGroup.add(deliveryButton);

        JPanel receivingPanel = createChoicePanel(
                "Receiving Type",
                pickupButton,
                deliveryButton
        );

        // Both choice groups appear horizontally beside each other.
        JPanel choicesPanel = new JPanel(
                new GridLayout(1, 2, 20, 0)
        );

        choicesPanel.setOpaque(false);

        choicesPanel.add(paymentPanel);
        choicesPanel.add(receivingPanel);

        JPanel upperPanel = new JPanel(
                new BorderLayout(0, 8)
        );

        upperPanel.setOpaque(false);

        upperPanel.add(datePanel, BorderLayout.NORTH);
        upperPanel.add(choicesPanel, BorderLayout.CENTER);

        // Conditional information panels.
        buildInstallmentPanel();
        buildDeliveryPanel();

        JPanel conditionalPanel = new JPanel();

        conditionalPanel.setLayout(
                new BoxLayout(conditionalPanel, BoxLayout.Y_AXIS)
        );

        conditionalPanel.setOpaque(false);

        conditionalPanel.add(installmentPanel);
        conditionalPanel.add(Box.createVerticalStrut(8));
        conditionalPanel.add(deliveryPanel);

        informationPanel.add(
                upperPanel,
                BorderLayout.NORTH
        );

        informationPanel.add(
                conditionalPanel,
                BorderLayout.CENTER
        );

        // Show or hide installment fields according to payment type.
        cashButton.addActionListener(e -> {
            installmentPanel.setVisible(false);
            informationPanel.revalidate();
            informationPanel.repaint();
        });

        installmentButton.addActionListener(e -> {
            installmentPanel.setVisible(true);
            informationPanel.revalidate();
            informationPanel.repaint();
        });

        // Show or hide delivery fields according to receiving type.
        pickupButton.addActionListener(e -> {
            deliveryPanel.setVisible(false);
            informationPanel.revalidate();
            informationPanel.repaint();
        });

        deliveryButton.addActionListener(e -> {
            deliveryPanel.setVisible(true);
            informationPanel.revalidate();
            informationPanel.repaint();
        });

        section.add(
                informationPanel,
                BorderLayout.CENTER
        );

        return section;
    }

    // Creates a panel containing two radio options.
    private JPanel createChoicePanel(
            String title,
            JRadioButton firstButton,
            JRadioButton secondButton) {

        JPanel panel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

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

    // Builds the installment information card.
    private void buildInstallmentPanel() {

        installmentPanel.setLayout(
                new BorderLayout(8, 8)
        );

        UITheme.styleCard(installmentPanel);

        JLabel title = new JLabel("Installment Information");
        UITheme.styleLabel(title);

        JPanel fieldsPanel = new JPanel(
                new GridLayout(1, 3, 12, 0)
        );

        fieldsPanel.setOpaque(false);

        finalDateDueChooser.setDateFormatString("dd/MM/yyyy");
        finalDateDueChooser.setPreferredSize(
                new Dimension(150, 38)
        );

        fieldsPanel.add(
                createInputGroup(
                        "Total Installments",
                        totalInstallmentsField
                )
        );

        fieldsPanel.add(
                createInputGroup(
                        "Down Payment",
                        downPaymentField
                )
        );

        fieldsPanel.add(
                createInputGroup(
                        "Final Date Due",
                        finalDateDueChooser
                )
        );

        installmentPanel.add(title, BorderLayout.NORTH);
        installmentPanel.add(fieldsPanel, BorderLayout.CENTER);

        installmentPanel.setVisible(false);
    }

    // Builds the delivery information card.
    private void buildDeliveryPanel() {

        deliveryPanel.setLayout(
                new BorderLayout(8, 8)
        );

        UITheme.styleCard(deliveryPanel);

        JLabel title = new JLabel("Delivery Information");
        UITheme.styleLabel(title);

        JPanel fieldsPanel = new JPanel(
                new GridLayout(1, 4, 12, 0)
        );

        fieldsPanel.setOpaque(false);

        fieldsPanel.add(createInputGroup("City", cityField));
        fieldsPanel.add(createInputGroup("Street", streetField));
        fieldsPanel.add(createInputGroup("Building No.", buildingNoField));
        fieldsPanel.add(createInputGroup("Floor No.", floorNoField));

        deliveryPanel.add(title, BorderLayout.NORTH);
        deliveryPanel.add(fieldsPanel, BorderLayout.CENTER);

        deliveryPanel.setVisible(false);
    }

    // ORDER DETAILS
    private void buildOrderDetails() {

    UITheme.styleCard(orderDetailsPanel);

    JLabel titleLabel = new JLabel("3. Order Details");
    UITheme.styleLabel(titleLabel);

    JPanel headerPanel = new JPanel(new BorderLayout());

    headerPanel.setOpaque(false);

    headerPanel.add(titleLabel, BorderLayout.WEST);

    // Configure the furniture table.
    UITheme.styleTable(furnitureTable);

    furnitureTable.setRowHeight(34);
    furnitureTable.setFont(UITheme.TABLE_FONT);

    furnitureTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
    );

    furnitureTable.setAutoResizeMode(
            JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS
    );

    // Furniture selection.
    furnitureTable.getColumnModel()
            .getColumn(1)
            .setCellEditor(new FurnitureComboEditor());

    // Color selection.
    furnitureTable.getColumnModel()
            .getColumn(2)
            .setCellEditor(new ColorComboEditor());

    // Size selection.
    furnitureTable.getColumnModel()
            .getColumn(3)
            .setCellEditor(new SizeComboEditor());

    // Quantity input.
    furnitureTable.getColumnModel()
            .getColumn(4)
            .setCellEditor(new PositiveIntegerCellEditor());

    // Warehouse selection.
    furnitureTable.getColumnModel()
            .getColumn(5)
            .setCellEditor(new WarehouseComboEditor());

    // Delete button.
    furnitureTable.getColumnModel()
            .getColumn(8)
            .setCellRenderer(new DeleteButtonRenderer());

    furnitureTable.getColumnModel()
            .getColumn(8)
            .setCellEditor(new DeleteButtonEditor());


    // Display placeholders when cells are empty.
    furnitureTable.getColumnModel()
            .getColumn(1)
            .setCellRenderer(
                    createPlaceholderRenderer("Select Furniture")
            );

    furnitureTable.getColumnModel()
            .getColumn(2)
            .setCellRenderer(
                    createPlaceholderRenderer("Select Color")
            );

    furnitureTable.getColumnModel()
            .getColumn(3)
            .setCellRenderer(
                    createPlaceholderRenderer("Select Size")
            );

    furnitureTable.getColumnModel()
            .getColumn(5)
            .setCellRenderer(
                    createPlaceholderRenderer("Select Warehouse")
            );


    // Column widths.
    furnitureTable.getColumnModel()
            .getColumn(0).setPreferredWidth(40);

    furnitureTable.getColumnModel()
            .getColumn(0).setMinWidth(35);

    furnitureTable.getColumnModel()
            .getColumn(0).setMaxWidth(45);

    furnitureTable.getColumnModel()
            .getColumn(1).setPreferredWidth(230);

    furnitureTable.getColumnModel()
            .getColumn(1).setMinWidth(190);

    furnitureTable.getColumnModel()
            .getColumn(2).setPreferredWidth(95);

    furnitureTable.getColumnModel()
            .getColumn(3).setPreferredWidth(100);

    furnitureTable.getColumnModel()
            .getColumn(4).setPreferredWidth(70);

    furnitureTable.getColumnModel()
            .getColumn(5).setPreferredWidth(140);

    furnitureTable.getColumnModel()
            .getColumn(5).setMinWidth(125);

    furnitureTable.getColumnModel()
            .getColumn(6).setPreferredWidth(105);

    furnitureTable.getColumnModel()
            .getColumn(7).setPreferredWidth(110);

    furnitureTable.getColumnModel()
            .getColumn(8).setPreferredWidth(90);


    // Table scrolling area.
    JScrollPane tableScrollPane =
            new JScrollPane(furnitureTable);

    tableScrollPane.setPreferredSize(
            new Dimension(1, 125)
    );

    tableScrollPane.setHorizontalScrollBarPolicy(
            ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER
    );

    tableScrollPane.setBorder(
            BorderFactory.createLineBorder(UITheme.LIGHT_BEIGE)
    );

    tableScrollPane.getViewport().setBackground(
            UITheme.FIELD_BACKGROUND
    );


    // Order totals.
    JPanel totalsPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 20, 5)
    );

    totalsPanel.setOpaque(false);

    JLabel discountLabel = new JLabel("Discount: —");
    JLabel totalLabel = new JLabel("Total Amount: $0.00");

    UITheme.styleLabel(discountLabel);
    UITheme.styleLabel(totalLabel);

    totalsPanel.add(discountLabel);
    totalsPanel.add(totalLabel);


    // Start with one empty editable row.
    ensureEmptyFurnitureRow();


    orderDetailsPanel.add(
            headerPanel,
            BorderLayout.NORTH
    );

    orderDetailsPanel.add(
            tableScrollPane,
            BorderLayout.CENTER
    );

    orderDetailsPanel.add(
            totalsPanel,
            BorderLayout.SOUTH
    );
}
    
    private class FurnitureComboEditor
        extends AbstractCellEditor
        implements TableCellEditor {

    private final JComboBox<FurnitureClass> combo =
            new JComboBox<>();

    public FurnitureComboEditor() {
        configureComboPlaceholder(combo, "Select Furniture");
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable table,
            Object value,
            boolean isSelected,
            int row,
            int column) {

        combo.removeAllItems();

        combo.addItem(null);

        for (FurnitureClass furniture : furnitureOptions) {
            combo.addItem(furniture);
        }

        combo.setSelectedItem(value);

        combo.setEnabled(!furnitureOptions.isEmpty());

        return combo;
    }

    @Override
    public Object getCellEditorValue() {
        return combo.getSelectedItem();
    }
}
    private class ColorComboEditor
        extends AbstractCellEditor
        implements TableCellEditor {

    private final JComboBox<String> combo =
            new JComboBox<>();

    public ColorComboEditor() {
        configureComboPlaceholder(combo, "Select Color");
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable table,
            Object value,
            boolean isSelected,
            int row,
            int column) {

        int modelRow =
                table.convertRowIndexToModel(row);

        combo.removeAllItems();
        combo.addItem(null);

        FurnitureClass furniture =
                getSelectedFurniture(modelRow);

        Set<String> colors = new LinkedHashSet<>();

        if (furniture != null) {

            for (InventoryClass inventory : inventoryOptions) {

                if (inventory.getFurnitureId()
                            == furniture.getFurnitureId()
                        && inventory.getInventoryCurrentQuantity() > 0) {

                    colors.add(
                            inventory.getInventoryColor()
                    );
                }
            }
        }

        for (String color : colors) {
            combo.addItem(color);
        }

        combo.setSelectedItem(value);

        combo.setEnabled(!colors.isEmpty());

        return combo;
    }

    @Override
    public Object getCellEditorValue() {
        return combo.getSelectedItem();
    }
}
    
    private class SizeComboEditor
        extends AbstractCellEditor
        implements TableCellEditor {

    private final JComboBox<String> combo =
            new JComboBox<>();

    public SizeComboEditor() {
        configureComboPlaceholder(combo, "Select Size");
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable table,
            Object value,
            boolean isSelected,
            int row,
            int column) {

        int modelRow =
                table.convertRowIndexToModel(row);

        combo.removeAllItems();
        combo.addItem(null);

        FurnitureClass furniture =
                getSelectedFurniture(modelRow);

        String selectedColor =
                (String) tableModel.getValueAt(modelRow, 2);

        Set<String> sizes = new LinkedHashSet<>();

        if (furniture != null && selectedColor != null) {

            for (InventoryClass inventory : inventoryOptions) {

                if (inventory.getFurnitureId()
                            == furniture.getFurnitureId()
                        && inventory.getInventoryColor()
                                .equals(selectedColor)
                        && inventory.getInventoryCurrentQuantity() > 0) {

                    sizes.add(
                            inventory.getInventorySize()
                    );
                }
            }
        }

        for (String size : sizes) {
            combo.addItem(size);
        }

        combo.setSelectedItem(value);

        combo.setEnabled(!sizes.isEmpty());

        return combo;
    }

    @Override
    public Object getCellEditorValue() {
        return combo.getSelectedItem();
    }
}
    
    private class WarehouseComboEditor
        extends AbstractCellEditor
        implements TableCellEditor {

    private final JComboBox<WarehouseClass> combo =
            new JComboBox<>();

    public WarehouseComboEditor() {
        configureComboPlaceholder(combo, "Select Warehouse");
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable table,
            Object value,
            boolean isSelected,
            int row,
            int column) {

        int modelRow =
                table.convertRowIndexToModel(row);

        combo.removeAllItems();
        combo.addItem(null);

        int requestedQuantity =
                getRequestedQuantity(modelRow);

        FurnitureClass furniture =
                getSelectedFurniture(modelRow);

        String color =
                (String) tableModel.getValueAt(modelRow, 2);

        String size =
                (String) tableModel.getValueAt(modelRow, 3);

        Set<Integer> addedWarehouseIds =
                new LinkedHashSet<>();

        if (furniture != null &&
                color != null &&
                size != null &&
                requestedQuantity > 0) {

            for (InventoryClass inventory : inventoryOptions) {

                boolean matchesFurniture =
                        inventory.getFurnitureId()
                        == furniture.getFurnitureId();

                boolean matchesColor =
                        inventory.getInventoryColor()
                        .equals(color);

                boolean matchesSize =
                        inventory.getInventorySize()
                        .equals(size);

                boolean enoughQuantity =
                        inventory.getInventoryCurrentQuantity()
                        >= requestedQuantity;

                if (matchesFurniture &&
                        matchesColor &&
                        matchesSize &&
                        enoughQuantity) {

                    WarehouseClass warehouse =
                            findWarehouseById(
                                    inventory.getWarehouseId()
                            );

                    if (warehouse != null &&
                            addedWarehouseIds.add(
                                    warehouse.getWarehouseId()
                            )) {

                        combo.addItem(warehouse);
                    }
                }
            }
        }

        combo.setSelectedItem(value);

        boolean hasAvailableWarehouses =
                combo.getItemCount() > 1;

        combo.setEnabled(hasAvailableWarehouses);

        if (!hasAvailableWarehouses) {
            combo.setToolTipText(
                    "No warehouse has enough available quantity."
            );
        } else {
            combo.setToolTipText(null);
        }

        return combo;
    }

    @Override
    public Object getCellEditorValue() {
        return combo.getSelectedItem();
    }
}
    
    private class PositiveIntegerCellEditor
        extends DefaultCellEditor {

    private final JTextField textField;

    public PositiveIntegerCellEditor() {
        this(new JTextField());
    }

    private PositiveIntegerCellEditor(JTextField field) {

        super(field);

        textField = field;
    }

    @Override
    public Object getCellEditorValue() {

        return Integer.parseInt(
                textField.getText().trim()
        );
    }

    @Override
    public boolean stopCellEditing() {

        try {

            int quantity = Integer.parseInt(
                    textField.getText().trim()
            );

            if (quantity <= 0) {
                throw new NumberFormatException();
            }

            return super.stopCellEditing();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    OrderFormPanel.this,
                    "Quantity must be a positive integer.",
                    "Invalid Quantity",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }
    }
}
    
    // Gets the selected furniture object from a row.
private FurnitureClass getSelectedFurniture(int row) {

    Object value = tableModel.getValueAt(row, 1);

    if (value instanceof FurnitureClass) {
        return (FurnitureClass) value;
    }

    return null;
}


// Gets the requested quantity from a row.
private int getRequestedQuantity(int row) {

    Object value = tableModel.getValueAt(row, 4);

    if (value instanceof Number) {
        return ((Number) value).intValue();
    }

    try {
        return Integer.parseInt(value.toString());

    } catch (Exception ex) {
        return 0;
    }
}


// Finds a warehouse using its ID.
private WarehouseClass findWarehouseById(int warehouseId) {

    for (WarehouseClass warehouse : warehouseOptions) {

        if (warehouse.getWarehouseId() == warehouseId) {
            return warehouse;
        }
    }

    return null;
}


// Finds the matching inventory record for a row and warehouse.
private InventoryClass findInventoryRecord(
        int row,
        int warehouseId) {

    FurnitureClass furniture =
            getSelectedFurniture(row);

    Object colorValue =
            tableModel.getValueAt(row, 2);

    Object sizeValue =
            tableModel.getValueAt(row, 3);

    int quantity =
            getRequestedQuantity(row);

    if (furniture == null ||
            colorValue == null ||
            sizeValue == null ||
            quantity <= 0) {

        return null;
    }

    String color = colorValue.toString();
    String size = sizeValue.toString();

    for (InventoryClass inventory : inventoryOptions) {

        if (inventory.getFurnitureId()
                    == furniture.getFurnitureId()
                && inventory.getWarehouseId() == warehouseId
                && inventory.getInventoryColor().equals(color)
                && inventory.getInventorySize().equals(size)
                && inventory.getInventoryCurrentQuantity() >= quantity) {

            return inventory;
        }
    }

    return null;
}


// Updates unit price and total price after warehouse selection.
private void updateRowPrice(int row) {

    Object warehouseValue =
            tableModel.getValueAt(row, 5);

    if (!(warehouseValue instanceof WarehouseClass)) {

        clearRowCells(row, 6, 7);

        return;
    }

    WarehouseClass warehouse =
            (WarehouseClass) warehouseValue;

    InventoryClass inventory =
            findInventoryRecord(
                    row,
                    warehouse.getWarehouseId()
            );

    if (inventory == null) {

        clearRowCells(row, 5, 6, 7);

        return;
    }

    BigDecimal unitPrice =
            inventory.getInventorySellingPrice();

    int quantity =
            getRequestedQuantity(row);

    if (unitPrice == null || quantity <= 0) {

        clearRowCells(row, 6, 7);

        return;
    }

    BigDecimal totalPrice =
            unitPrice.multiply(
                    BigDecimal.valueOf(quantity)
            ).setScale(2, RoundingMode.HALF_UP);

    setModelValueSilently(row, 6, unitPrice);
    setModelValueSilently(row, 7, totalPrice);
}


// Clears dependent cells without triggering another update cycle.
private void clearRowCells(
        int row,
        int... columns) {

    updatingTableModel = true;

    try {

        for (int column : columns) {
            tableModel.setValueAt(null, row, column);
        }

    } finally {

        updatingTableModel = false;
    }
}


// Sets a model value without triggering dependency handling.
private void setModelValueSilently(
        int row,
        int column,
        Object value) {

    updatingTableModel = true;

    try {

        tableModel.setValueAt(value, row, column);

    } finally {

        updatingTableModel = false;
    }
}

// Checks whether a furniture row has all required values.
private boolean isFurnitureRowComplete(int row) {

    if (row < 0 || row >= tableModel.getRowCount()) {
        return false;
    }

    Object furniture =
            tableModel.getValueAt(row, 1);

    Object color =
            tableModel.getValueAt(row, 2);

    Object size =
            tableModel.getValueAt(row, 3);

    Object warehouse =
            tableModel.getValueAt(row, 5);

    int quantity =
            getRequestedQuantity(row);

    return furniture instanceof FurnitureClass
            && color != null
            && size != null
            && warehouse instanceof WarehouseClass
            && quantity > 0;
}


// Adds an empty row after completing the current row.
private void ensureEmptyFurnitureRow() {

    int lastRow = tableModel.getRowCount() - 1;

    if (lastRow < 0 ||
            isFurnitureRowComplete(lastRow)) {

        tableModel.addRow(
                new Object[]{
                    tableModel.getRowCount() + 1,
                    null,
                    null,
                    null,
                    1,
                    null,
                    null,
                    null,
                    "Delete"
                }
        );
    }
}


// Keeps row numbers sequential after adding or deleting rows.
private void updateFurnitureRowNumbers() {

    for (int row = 0; row < tableModel.getRowCount(); row++) {

        tableModel.setValueAt(
                row + 1,
                row,
                0
        );
    }
}

private class DeleteButtonRenderer extends JButton
        implements TableCellRenderer {

    public DeleteButtonRenderer() {

        setText("Delete");

        UITheme.styleButton(this);
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean isSelected,
            boolean hasFocus,
            int row,
            int column) {

        return this;
    }
}

private class DeleteButtonEditor
        extends AbstractCellEditor
        implements TableCellEditor {

    private final JButton button = new JButton("Delete");

    private int editingRow;

    public DeleteButtonEditor() {

        UITheme.styleButton(button);

        button.addActionListener(e -> {

            fireEditingStopped();

            SwingUtilities.invokeLater(() -> {

                if (editingRow >= 0 &&
                        editingRow < tableModel.getRowCount()) {

                    tableModel.removeRow(editingRow);

                    updateFurnitureRowNumbers();

                    ensureEmptyFurnitureRow();
                }
            });
        });
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable table,
            Object value,
            boolean isSelected,
            int row,
            int column) {

        editingRow =
                table.convertRowIndexToModel(row);

        return button;
    }

    @Override
    public Object getCellEditorValue() {
        return "Delete";
    }
}

// Displays a placeholder inside an empty ComboBox.
private <T> void configureComboPlaceholder(
        JComboBox<T> combo,
        String placeholder) {

    combo.setRenderer(new DefaultListCellRenderer() {

        @Override
        public Component getListCellRendererComponent(
                JList<?> list,
                Object value,
                int index,
                boolean isSelected,
                boolean cellHasFocus) {

            JLabel label = (JLabel)
                    super.getListCellRendererComponent(
                            list,
                            value,
                            index,
                            isSelected,
                            cellHasFocus
                    );

            if (value == null) {
                label.setText(placeholder);
            }

            return label;
        }
    });
}


// Displays a placeholder in an empty table cell.
private TableCellRenderer createPlaceholderRenderer(
        String placeholder) {

    return new DefaultTableCellRenderer() {

        @Override
        public Component getTableCellRendererComponent(
                JTable table,
                Object value,
                boolean isSelected,
                boolean hasFocus,
                int row,
                int column) {

            Object displayValue =
                    value == null ? placeholder : value;

            return super.getTableCellRendererComponent(
                    table,
                    displayValue,
                    isSelected,
                    hasFocus,
                    row,
                    column
            );
        }
    };
}

}