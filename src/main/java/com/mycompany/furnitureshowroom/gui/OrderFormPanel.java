
package com.mycompany.furnitureshowroom.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Color;
import java.time.LocalDate;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.mycompany.furnitureshowroom.classes.CustomerClass;
import com.mycompany.furnitureshowroom.db_access.CustomerDB;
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

    private final JButton addFurnitureButton =
            new JButton("+ Add Furniture");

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
        "Unit Price",
        "Total Price",
        "Actions"
    };

    private final DefaultTableModel tableModel =
            new DefaultTableModel(columnNames, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable furnitureTable =
            new JTable(tableModel);

    // Constructor: receives the operation mode and return action.
    public OrderFormPanel(
            Mode mode,
            Integer orderId,
            Runnable onBack) {

        this.mode = mode;
        this.orderId = orderId;
        this.onBack = onBack;

        buildLayout();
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

        UITheme.styleButton(addFurnitureButton);

        JPanel headerPanel = new JPanel(
                new BorderLayout()
        );

        headerPanel.setOpaque(false);

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(addFurnitureButton, BorderLayout.EAST);

        UITheme.styleTable(furnitureTable);

        furnitureTable.setRowHeight(30);
        furnitureTable.setFont(UITheme.TABLE_FONT);

        JScrollPane tableScrollPane =
                new JScrollPane(furnitureTable);

        // The table has its own scrolling area.
        tableScrollPane.setPreferredSize(
                new Dimension(1000, 125)
        );

        tableScrollPane.setBorder(
                BorderFactory.createLineBorder(UITheme.LIGHT_BEIGE)
        );

        tableScrollPane.getViewport().setBackground(
                UITheme.FIELD_BACKGROUND
        );

        // Order totals area.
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
}
