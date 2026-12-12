/*  
هو نافذة مؤقتة تفتح فوق الماين فريم ، 
حتى تظهرالنوافذالمسؤولة عن تعديل أو عرض أو إدخال طلب.
*/
package com.mycompany.furnitureshowroom.gui;

import java.awt.BorderLayout;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Color;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;


import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import com.mycompany.furnitureshowroom.classes.CustomerClass;
import com.mycompany.furnitureshowroom.db_access.CustomerDB;

import javax.swing.JComponent;
import com.toedter.calendar.JDateChooser;

public class OrderFormDialog extends JDialog {

    public enum Mode {
        ADD, VIEW, EDIT
    }

    private final Mode mode;
    private final Integer orderId;

    // Main scrollable area
    private final JPanel contentPanel = new JPanel();

    // Order Details - outside the main scroll pane
    private final JPanel orderDetailsPanel = new JPanel(new BorderLayout(8, 8));

    // Bottom buttons
    private final JPanel footerPanel =
            new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));

    private final JButton cancelButton = new JButton();
    private final JButton saveButton = new JButton("Save Order");

    // Payment options
    private final JRadioButton cashButton = new JRadioButton("$ Cash", true);
    private final JRadioButton installmentButton =
            new JRadioButton("▦ Installment");

    // Receiving options
    private final JRadioButton pickupButton = new JRadioButton("⌂ Pickup", true);
    private final JRadioButton deliveryButton = new JRadioButton("▰ Delivery");

    // Conditional information panels
    private final JPanel installmentPanel = new JPanel();
    private final JPanel deliveryPanel = new JPanel();

    // Furniture table
    private final String[] columnNames = {
        "#", "Furniture Item", "Color", "Size",
        "Quantity", "Unit Price", "Total Price", "Actions"
    };

    private final DefaultTableModel tableModel =
            new DefaultTableModel(columnNames, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable furnitureTable = new JTable(tableModel);

    public OrderFormDialog(Frame owner, Mode mode, Integer orderId) {

        super(owner, getDialogTitle(mode),
                Dialog.ModalityType.APPLICATION_MODAL);

        this.mode = mode;
        this.orderId = orderId;

        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        setSize(1100, 680);
        setMinimumSize(new Dimension(900, 600));
        setResizable(true);

        buildLayout();

        setLocationRelativeTo(owner);
    }

    private static String getDialogTitle(Mode mode) {

        switch (mode) {
            case ADD:
                return "New Order";
            case VIEW:
                return "View Order";
            case EDIT:
                return "Edit Order";
            default:
                return "Order";
        }
    }

    private void buildLayout() {

        JPanel rootPanel = new JPanel(new BorderLayout(10, 10));
        UITheme.stylePanel(rootPanel);

        // 1. Main scrollable content
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(UITheme.BACKGROUND);

        contentPanel.add(createCustomerInformation());
        contentPanel.add(Box.createVerticalStrut(10));

        contentPanel.add(createOrderInformation());
        contentPanel.add(Box.createVerticalStrut(10));

        JScrollPane mainScrollPane = new JScrollPane(contentPanel);
        mainScrollPane.setVerticalScrollBarPolicy(
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        mainScrollPane.setHorizontalScrollBarPolicy(
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        mainScrollPane.setBorder(null);
        mainScrollPane.getVerticalScrollBar().setUnitIncrement(16);

        // 2. Order Details outside the main scroll pane
        buildOrderDetails();

        // 3. Fixed bottom buttons
        footerPanel.setOpaque(false);

        cancelButton.setText(mode == Mode.VIEW ? "Close" : "Cancel");

        UITheme.styleButton(cancelButton);
        UITheme.styleButton(saveButton);

        cancelButton.addActionListener(e -> dispose());

        saveButton.setVisible(mode != Mode.VIEW);

        footerPanel.add(cancelButton);
        footerPanel.add(saveButton);

        // Bottom area contains Order Details and buttons
        JPanel bottomPanel = new JPanel(new BorderLayout(0, 8));
        bottomPanel.setOpaque(false);

        bottomPanel.add(orderDetailsPanel, BorderLayout.CENTER);
        bottomPanel.add(footerPanel, BorderLayout.SOUTH);

        rootPanel.add(mainScrollPane, BorderLayout.CENTER);
        rootPanel.add(bottomPanel, BorderLayout.SOUTH);

        setContentPane(rootPanel);
    }

    private JPanel createSection(String title) {

        JPanel section = new JPanel(new BorderLayout(8, 8));
        UITheme.styleCard(section);

        JLabel titleLabel = new JLabel(title);
        UITheme.styleLabel(titleLabel);

        section.add(titleLabel, BorderLayout.NORTH);

        return section;
    }

    private JPanel createOrderInformation() {

        JPanel section = createSection("2. Order Information");

        JPanel informationPanel = new JPanel(new BorderLayout(10, 10));
        informationPanel.setOpaque(false);

        // Order date
        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        datePanel.setOpaque(false);

        JLabel dateLabel = new JLabel(
                "Order Date: " + java.time.LocalDate.now());

        UITheme.styleLabel(dateLabel);
        datePanel.add(dateLabel);

        // Payment options
        ButtonGroup paymentGroup = new ButtonGroup();
        paymentGroup.add(cashButton);
        paymentGroup.add(installmentButton);

        JPanel paymentPanel = createChoicePanel(
                "Payment Type", cashButton, installmentButton);

        // Receiving options
        ButtonGroup receivingGroup = new ButtonGroup();
        receivingGroup.add(pickupButton);
        receivingGroup.add(deliveryButton);

        JPanel receivingPanel = createChoicePanel(
                "Receiving Type", pickupButton, deliveryButton);

        // Both choice groups side by side
        JPanel choicesPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        choicesPanel.setOpaque(false);

        choicesPanel.add(paymentPanel);
        choicesPanel.add(receivingPanel);

        JPanel upperPanel = new JPanel(new BorderLayout(0, 8));
        upperPanel.setOpaque(false);

        upperPanel.add(datePanel, BorderLayout.NORTH);
        upperPanel.add(choicesPanel, BorderLayout.CENTER);

        // Conditional panels
       // Installment information panel
installmentPanel.setLayout(new BorderLayout(8, 8));
UITheme.styleCard(installmentPanel);

JLabel installmentTitle = new JLabel("Installment Information");
UITheme.styleLabel(installmentTitle);

JPanel installmentFields = new JPanel(
        new GridLayout(1, 3, 12, 0)
);
installmentFields.setOpaque(false);

finalDateDueChooser.setDateFormatString("dd/MM/yyyy");
finalDateDueChooser.setPreferredSize(new Dimension(150, 38));

installmentFields.add(
        createInputGroup("Total Installments", totalInstallmentsField)
);
installmentFields.add(
        createInputGroup("Down Payment", downPaymentField)
);
installmentFields.add(
        createInputGroup("Final Date Due", finalDateDueChooser)
);

installmentPanel.add(installmentTitle, BorderLayout.NORTH);
installmentPanel.add(installmentFields, BorderLayout.CENTER);

installmentPanel.setVisible(false);


// Delivery information panel
deliveryPanel.setLayout(new BorderLayout(8, 8));
UITheme.styleCard(deliveryPanel);

JLabel deliveryTitle = new JLabel("Delivery Information");
UITheme.styleLabel(deliveryTitle);

JPanel deliveryFields = new JPanel(
        new GridLayout(1, 4, 12, 0)
);
deliveryFields.setOpaque(false);

deliveryFields.add(createInputGroup("City", cityField));
deliveryFields.add(createInputGroup("Street", streetField));
deliveryFields.add(createInputGroup("Building No.", buildingNoField));
deliveryFields.add(createInputGroup("Floor No.", floorNoField));

deliveryPanel.add(deliveryTitle, BorderLayout.NORTH);
deliveryPanel.add(deliveryFields, BorderLayout.CENTER);

deliveryPanel.setVisible(false);


// Container for conditional panels
JPanel conditionalPanel = new JPanel();
conditionalPanel.setLayout(
        new BoxLayout(conditionalPanel, BoxLayout.Y_AXIS)
);
conditionalPanel.setOpaque(false);

conditionalPanel.add(installmentPanel);
conditionalPanel.add(Box.createVerticalStrut(8));
conditionalPanel.add(deliveryPanel);

// Add upper and conditional panels
informationPanel.add(upperPanel, BorderLayout.NORTH);
informationPanel.add(conditionalPanel, BorderLayout.CENTER);

// Payment selection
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

// Receiving selection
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

// Add information panel to the section
section.add(informationPanel, BorderLayout.CENTER);

return section;
}
    private JPanel createInputGroup(String labelText, JComponent input) {

    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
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
    

    private JPanel createChoicePanel(
            String title,
            JRadioButton firstButton,
            JRadioButton secondButton) {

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

    private void buildOrderDetails() {

        UITheme.styleCard(orderDetailsPanel);

        JLabel titleLabel = new JLabel("3. Order Details");
        UITheme.styleLabel(titleLabel);

        JButton addFurnitureButton = new JButton("+ Add Furniture");
        UITheme.styleButton(addFurnitureButton);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(addFurnitureButton, BorderLayout.EAST);

        UITheme.styleTable(furnitureTable);

        JScrollPane tableScrollPane = new JScrollPane(furnitureTable);
        tableScrollPane.setPreferredSize(new Dimension(1000, 120));

        orderDetailsPanel.add(headerPanel, BorderLayout.NORTH);
        orderDetailsPanel.add(tableScrollPane, BorderLayout.CENTER);
    }
    
    //---------------The customer info. panel--------------------------------------
    // Customer search
private final JTextField customerIdField = new JTextField(15);
private final JButton newCustomerButton = new JButton("New Customer");

// Customer information fields
private final JTextField firstNameField = new JTextField(15);
private final JTextField middleNameField = new JTextField(15);
private final JTextField lastNameField = new JTextField(15);
private final JTextField primaryPhoneField = new JTextField(15);
private final JTextField secondaryPhoneField = new JTextField(15);

// Customer information container
private final JPanel customerFieldsPanel =
        new JPanel(new GridLayout(0, 3, 15, 12));

private Integer selectedCustomerId;
private boolean isNewCustomer = false;

private JPanel createCustomerInformation() {

    JPanel section = createSection("1. Customer Information");

    JPanel body = new JPanel(new BorderLayout(10, 10));
    body.setOpaque(false);

    // Search area
    JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
    searchPanel.setOpaque(false);

    JLabel searchLabel = new JLabel("Customer ID:");
    UITheme.styleLabel(searchLabel);
    UITheme.styleTextField(customerIdField);

    UITheme.styleButton(newCustomerButton);

    searchPanel.add(searchLabel);
    searchPanel.add(customerIdField);
    searchPanel.add(newCustomerButton);

    // Customer fields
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

    // Search when Enter is pressed
    customerIdField.addActionListener(e -> loadExistingCustomer());

    // New customer
    newCustomerButton.addActionListener(e -> prepareNewCustomer());

    return section;
}

private void addCustomerField(String labelText, JTextField field) {

    JPanel fieldPanel = new JPanel();
    fieldPanel.setLayout(new BoxLayout(fieldPanel, BoxLayout.Y_AXIS));
    fieldPanel.setOpaque(false);

    JLabel label = new JLabel(labelText);
    UITheme.styleLabel(label);
    UITheme.styleTextField(field);

    fieldPanel.add(label);
    fieldPanel.add(Box.createVerticalStrut(5));
    fieldPanel.add(field);

    customerFieldsPanel.add(fieldPanel);
}

private void loadExistingCustomer() {

    try {
        int customerId = Integer.parseInt(customerIdField.getText().trim());

        CustomerDB customerDB = new CustomerDB();
        CustomerClass customer = customerDB.getCustomerById(customerId);

        if (customer == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Customer not found.",
                    "Search Error",
                    JOptionPane.WARNING_MESSAGE
            );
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

        JOptionPane.showMessageDialog(this,
                "Please enter a valid Customer ID.");

    } catch (Exception ex) {

        JOptionPane.showMessageDialog(this,
                "Could not load customer: " + ex.getMessage());
    }
}

private void prepareNewCustomer() {

    customerIdField.setText("");

    firstNameField.setText("");
    middleNameField.setText("");
    lastNameField.setText("");
    primaryPhoneField.setText("");
    secondaryPhoneField.setText("");

    setCustomerFieldsEditable(true);

    selectedCustomerId = null;
    isNewCustomer = true;

    customerFieldsPanel.setVisible(true);
    customerFieldsPanel.revalidate();
    customerFieldsPanel.repaint();
}

private void setCustomerFieldsEditable(boolean editable) {

    firstNameField.setEditable(editable);
    middleNameField.setEditable(editable);
    lastNameField.setEditable(editable);
    primaryPhoneField.setEditable(editable);
    secondaryPhoneField.setEditable(editable);
} 

//------------Installment and delievery panels-------------

// Installment information
private final JTextField totalInstallmentsField = new JTextField(10);
private final JTextField downPaymentField = new JTextField(10);
private final JDateChooser finalDateDueChooser = new JDateChooser();

// Delivery information
private final JTextField cityField = new JTextField(10);
private final JTextField streetField = new JTextField(10);
private final JTextField buildingNoField = new JTextField(10);
private final JTextField floorNoField = new JTextField(10);






}