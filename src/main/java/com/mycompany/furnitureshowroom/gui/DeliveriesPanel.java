
package com.mycompany.furnitureshowroom.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import com.mycompany.furnitureshowroom.db_access.DeliveryDB;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;


public class DeliveriesPanel extends JPanel {

    // =========================================
    // MAIN SECTIONS
    // =========================================

    private final JPanel deliveriesSection =
            new JPanel(new BorderLayout(8, 8));

    private final JPanel detailsSection =
            new JPanel(new BorderLayout(8, 8));


    // =========================================
    // SEARCH AND STATUS FILTERS
    // =========================================

    private final JTextField searchField =
            new JTextField(20);

    private final JButton notDeliveredButton =
            new JButton("Not Delivered");

    private final JButton deliveredButton =
            new JButton("Delivered");

    private JButton activeFilterButton;

    // Null means that all deliveries are displayed.
    private String statusFilter = null;


    // =========================================
    // DELIVERIES TABLE
    // =========================================

    private final String[] deliveryColumns = {
        "Delivery ID",
        "Order ID",
        "Customer",
        "Customer Phone",
        "Delivery Date",
        "City",
        "Street",
        "Building No.",
        "Floor No.",
        "Delivery Team",
        "Status"
    };

    private final DefaultTableModel deliveryTableModel =
            new DefaultTableModel(deliveryColumns, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable deliveriesTable =
            new JTable(deliveryTableModel);

    private TableRowSorter<DefaultTableModel> tableSorter;


    // =========================================
    // DELIVERY DETAILS FIELDS
    // =========================================

    private final JTextField deliveryIdField =
            new JTextField(8);

    private final JTextField orderIdField =
            new JTextField(8);

    private final JTextField customerNameField =
            new JTextField(18);

    private final JTextField customerPhoneField =
            new JTextField(12);

    private final JTextField deliveryDateField =
            new JTextField(12);

    private final JTextField cityField =
            new JTextField(12);

    private final JTextField streetField =
            new JTextField(15);

    private final JTextField buildingNoField =
            new JTextField(8);

    private final JTextField floorNoField =
            new JTextField(8);

    private final JTextField deliveryTeamField =
            new JTextField(15);


    // =========================================
    // DELIVERY STATUS RADIO BUTTONS
    // =========================================

    private final JRadioButton notDeliveredRadioButton =
            new JRadioButton("Not Delivered");

    private final JRadioButton deliveredRadioButton =
            new JRadioButton("Delivered");

    // Ensures that only one status can be selected.
    private final ButtonGroup deliveryStatusGroup =
            new ButtonGroup();


    // =========================================
    // DETAILS SECTION CONTROLS
    // =========================================

    private final JLabel selectedDeliveryLabel =
            new JLabel(
                    "Select a delivery from the table to view its details."
            );

    private final JButton updateStatusButton =
            new JButton("Update Status");


    // =========================================
    // CONSTRUCTOR
    // =========================================

    public DeliveriesPanel() {

        setLayout(new BorderLayout());

        setBackground(UITheme.BACKGROUND);

        // Build both sections.
        buildDeliveriesSection();
        buildDetailsSection();

        // Place both sections vertically.
        JPanel pageContent = new JPanel();

        pageContent.setLayout(
                new BoxLayout(pageContent, BoxLayout.Y_AXIS)
        );

        pageContent.setBackground(UITheme.BACKGROUND);

        pageContent.setBorder(
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        );

        deliveriesSection.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        detailsSection.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        pageContent.add(deliveriesSection);

        pageContent.add(
                Box.createVerticalStrut(12)
        );

        pageContent.add(detailsSection);

        // The entire page has a vertical scrollbar.
        JScrollPane pageScrollPane =
                new JScrollPane(pageContent);

        pageScrollPane.setVerticalScrollBarPolicy(
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        pageScrollPane.setHorizontalScrollBarPolicy(
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER
        );

        pageScrollPane.setBorder(null);

        pageScrollPane.getViewport().setBackground(
                UITheme.BACKGROUND
        );

        pageScrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(
                pageScrollPane,
                BorderLayout.CENTER
        );
        // Load deliveries when the panel is first opened.
refreshDeliveries();

// Reload deliveries whenever the panel is shown again.
addComponentListener(new ComponentAdapter() {

    @Override
    public void componentShown(ComponentEvent e) {
        refreshDeliveries();
    }
});
    }


    // =========================================
    // DELIVERIES LIST SECTION
    // =========================================

    private void buildDeliveriesSection() {

        UITheme.styleCard(deliveriesSection);

        deliveriesSection.setLayout(
                new BorderLayout(8, 8)
        );

        JLabel sectionTitle =
                new JLabel("1. Deliveries List");

        UITheme.styleLabel(sectionTitle);

        JPanel topPanel = new JPanel(
                new BorderLayout(0, 8)
        );

        topPanel.setOpaque(false);

        topPanel.add(
                sectionTitle,
                BorderLayout.NORTH
        );

        topPanel.add(
                createSearchAndFilters(),
                BorderLayout.CENTER
        );

        deliveriesSection.add(
                topPanel,
                BorderLayout.NORTH
        );

        deliveriesSection.add(
                createDeliveriesTable(),
                BorderLayout.CENTER
        );
    }


    // =========================================
    // SEARCH AND FILTERS
    // =========================================

    private JPanel createSearchAndFilters() {

        JPanel panel = new JPanel(
                new BorderLayout(10, 0)
        );

        panel.setOpaque(false);

        UITheme.styleTextField(searchField);

        searchField.putClientProperty(
                "JTextField.placeholderText",
                "Search by Delivery ID, Order ID or Customer..."
        );

        JPanel filtersPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 6, 0)
        );

        filtersPanel.setOpaque(false);

        styleFilterButton(notDeliveredButton);
        styleFilterButton(deliveredButton);

        filtersPanel.add(notDeliveredButton);
        filtersPanel.add(deliveredButton);

        notDeliveredButton.addActionListener(
                e -> toggleStatusFilter(
                        "Not Delivered",
                        notDeliveredButton
                )
        );

        deliveredButton.addActionListener(
                e -> toggleStatusFilter(
                        "Delivered",
                        deliveredButton
                )
        );

        // Search updates the table while typing.
        searchField.getDocument().addDocumentListener(
                new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                applyFilters();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                applyFilters();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                applyFilters();
            }
        });

        panel.add(
                searchField,
                BorderLayout.CENTER
        );

        panel.add(
                filtersPanel,
                BorderLayout.EAST
        );

        return panel;
    }


    // =========================================
    // STATUS FILTER LOGIC
    // =========================================

    private void toggleStatusFilter(
            String selectedStatus,
            JButton selectedButton) {

        // Clicking the same filter again clears it.
        if (selectedStatus.equals(statusFilter)) {

            statusFilter = null;
            activeFilterButton = null;

        } else {

            statusFilter = selectedStatus;
            activeFilterButton = selectedButton;
        }

        updateFilterButtonStyles();

        applyFilters();
    }


    // =========================================
    // APPLY SEARCH AND STATUS FILTERS
    // =========================================

    private void applyFilters() {

        if (tableSorter == null) {
            return;
        }

        List<RowFilter<Object, Object>> filters =
                new ArrayList<>();

        String searchText = searchField.getText().trim();

        // Search across all table columns.
        if (!searchText.isEmpty()) {

            filters.add(
                    RowFilter.regexFilter(
                            "(?i)" + Pattern.quote(searchText)
                    )
            );
        }

        // Filter by delivery status.
        if (statusFilter != null) {

            filters.add(
                    RowFilter.regexFilter(
                            "(?i)^" +
                            Pattern.quote(statusFilter) +
                            "$",
                            10
                    )
            );
        }

        if (filters.isEmpty()) {

            tableSorter.setRowFilter(null);

        } else {

            tableSorter.setRowFilter(
                    RowFilter.andFilter(filters)
            );
        }
    }


    // =========================================
    // DELIVERIES TABLE
    // =========================================

    private JPanel createDeliveriesTable() {

        JPanel panel = new JPanel(
                new BorderLayout()
        );

        panel.setOpaque(false);

        UITheme.styleTable(deliveriesTable);

        deliveriesTable.setRowHeight(30);

        deliveriesTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        deliveriesTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS
        );

        // Enables sorting and filtering.
        tableSorter = new TableRowSorter<>(
                deliveryTableModel
        );

        deliveriesTable.setRowSorter(tableSorter);

        // Hide details displayed in the lower section.
        // The information remains in the table model.
        int[] hiddenColumns = {8, 7, 6, 3};

        for (int columnIndex : hiddenColumns) {

            deliveriesTable.removeColumn(
                    deliveriesTable.getColumnModel()
                            .getColumn(columnIndex)
            );
        }

        // Set suitable widths for the visible columns.
        deliveriesTable.getColumnModel()
                .getColumn(0).setPreferredWidth(85);

        deliveriesTable.getColumnModel()
                .getColumn(1).setPreferredWidth(85);

        deliveriesTable.getColumnModel()
                .getColumn(2).setPreferredWidth(180);

        deliveriesTable.getColumnModel()
                .getColumn(3).setPreferredWidth(110);

        deliveriesTable.getColumnModel()
                .getColumn(4).setPreferredWidth(110);

        deliveriesTable.getColumnModel()
                .getColumn(5).setPreferredWidth(110);

        deliveriesTable.getColumnModel()
                .getColumn(6).setPreferredWidth(125);

        // Load details when a delivery is selected.
        deliveriesTable.getSelectionModel()
                .addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                loadSelectedDelivery();
            }
        });

        JScrollPane scrollPane =
                new JScrollPane(deliveriesTable);

        scrollPane.setVerticalScrollBarPolicy(
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setHorizontalScrollBarPolicy(
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        UITheme.LIGHT_BEIGE
                )
        );

        scrollPane.getViewport().setBackground(
                UITheme.FIELD_BACKGROUND
        );

        scrollPane.setPreferredSize(
                new Dimension(1, 180)
        );

        panel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        return panel;
    }


    // =========================================
    // DELIVERY DETAILS SECTION
    // =========================================

    private void buildDetailsSection() {

        UITheme.styleCard(detailsSection);

        detailsSection.setLayout(
                new BorderLayout(8, 8)
        );

        JPanel headingPanel = new JPanel(
                new BorderLayout(0, 4)
        );

        headingPanel.setOpaque(false);

        JLabel sectionTitle =
                new JLabel("2. Delivery Details");

        UITheme.styleLabel(sectionTitle);

        selectedDeliveryLabel.setForeground(
                UITheme.ACTIVE_BROWN
        );

        selectedDeliveryLabel.setFont(
                UITheme.FIELD_FONT
        );

        headingPanel.add(
                sectionTitle,
                BorderLayout.NORTH
        );

        headingPanel.add(
                selectedDeliveryLabel,
                BorderLayout.CENTER
        );

        detailsSection.add(
                headingPanel,
                BorderLayout.NORTH
        );

        detailsSection.add(
                createDetailsForm(),
                BorderLayout.CENTER
        );

        detailsSection.add(
                createDetailsActionButtons(),
                BorderLayout.SOUTH
        );
    }


    // =========================================
    // DELIVERY DETAILS FORM
    // =========================================

    private JPanel createDetailsForm() {

        JPanel fieldsPanel = new JPanel(
                new GridBagLayout()
        );

        fieldsPanel.setOpaque(false);

        // All delivery information is read-only here.
        JTextField[] textFields = {
            deliveryIdField,
            orderIdField,
            customerNameField,
            customerPhoneField,
            deliveryDateField,
            cityField,
            streetField,
            buildingNoField,
            floorNoField,
            deliveryTeamField
        };

        for (JTextField field : textFields) {

            field.setEditable(false);

            UITheme.styleTextField(field);
        }

        // First row.
        addFormField(
                fieldsPanel,
                "Delivery ID",
                deliveryIdField,
                0, 0, 0.75, 1
        );

        addFormField(
                fieldsPanel,
                "Order ID",
                orderIdField,
                0, 1, 0.8, 1
        );

        addFormField(
                fieldsPanel,
                "Customer Name",
                customerNameField,
                0, 2, 1.5, 1
        );

        addFormField(
                fieldsPanel,
                "Customer Phone",
                customerPhoneField,
                0, 3, 1.1, 1
        );

        // Second row.
        addFormField(
                fieldsPanel,
                "Delivery Date",
                deliveryDateField,
                1, 0, 0.75, 1
        );

        addFormField(
                fieldsPanel,
                "City",
                cityField,
                1, 1, 0.8, 1
        );

        addFormField(
                fieldsPanel,
                "Street",
                streetField,
                1, 2, 1.5, 1
        );

        addFormField(
                fieldsPanel,
                "Building No.",
                buildingNoField,
                1, 3, 1.1, 1
        );

        // Third row.
        addFormField(
                fieldsPanel,
                "Floor No.",
                floorNoField,
                2, 0, 0.75, 1
        );

        addFormField(
                fieldsPanel,
                "Delivery Team",
                deliveryTeamField,
                2, 1, 0.8, 1
        );

        addFormField(
                fieldsPanel,
                "Delivery Status",
                createDeliveryStatusPanel(),
                2, 2, 2.6, 2
        );

        return fieldsPanel;
    }


    // =========================================
    // DELIVERY STATUS RADIO BUTTONS PANEL
    // =========================================

    private JPanel createDeliveryStatusPanel() {

        JPanel panel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 12, 0)
        );

        panel.setOpaque(false);

        // Put both radio buttons in the same group.
        deliveryStatusGroup.add(notDeliveredRadioButton);
        deliveryStatusGroup.add(deliveredRadioButton);

        JRadioButton[] buttons = {
            notDeliveredRadioButton,
            deliveredRadioButton
        };

        for (JRadioButton button : buttons) {

            button.setOpaque(false);

            button.setForeground(UITheme.TEXT_COLOR);

            button.setFont(UITheme.FIELD_FONT);

            button.setFocusPainted(false);

            button.setCursor(
                    new Cursor(Cursor.HAND_CURSOR)
            );

            button.setEnabled(false);

            panel.add(button);
        }

        // Default status before selecting a delivery.
        notDeliveredRadioButton.setSelected(true);

        return panel;
    }


    // =========================================
    // ADD ONE FIELD TO THE DETAILS FORM
    // =========================================

    private void addFormField(
            JPanel panel,
            String label,
            JComponent input,
            int row,
            int column,
            double weight,
            int columnSpan) {

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.gridx = column;
        gbc.gridy = row;

        gbc.gridwidth = columnSpan;

        gbc.weightx = weight;
        gbc.weighty = 0;

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.anchor = GridBagConstraints.NORTHWEST;

        gbc.insets = new Insets(0, 0, 10, 12);

        panel.add(
                createFieldGroup(label, input),
                gbc
        );
    }


    // =========================================
    // DETAILS ACTION BUTTON
    // =========================================

    private JPanel createDetailsActionButtons() {

        JPanel panel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0)
        );

        panel.setOpaque(false);

        styleActionButton(updateStatusButton);

        updateStatusButton.setEnabled(false);

        updateStatusButton.addActionListener(
                e -> updateSelectedDeliveryStatus()
        );

        panel.add(updateStatusButton);

        return panel;
    }


    // =========================================
    // LOAD SELECTED DELIVERY
    // =========================================

    private void loadSelectedDelivery() {

        int viewRow = deliveriesTable.getSelectedRow();

        if (viewRow == -1) {

            clearDetails();

            return;
        }

        // Convert visible row index to model row index.
        int modelRow =
                deliveriesTable.convertRowIndexToModel(viewRow);

        deliveryIdField.setText(
                getCellValue(modelRow, 0)
        );

        orderIdField.setText(
                getCellValue(modelRow, 1)
        );

        customerNameField.setText(
                getCellValue(modelRow, 2)
        );

        customerPhoneField.setText(
                getCellValue(modelRow, 3)
        );

        deliveryDateField.setText(
                getCellValue(modelRow, 4)
        );

        cityField.setText(
                getCellValue(modelRow, 5)
        );

        streetField.setText(
                getCellValue(modelRow, 6)
        );

        buildingNoField.setText(
                getCellValue(modelRow, 7)
        );

        floorNoField.setText(
                getCellValue(modelRow, 8)
        );

        deliveryTeamField.setText(
                getCellValue(modelRow, 9)
        );

        String status = normalizeStatus(
                getCellValue(modelRow, 10)
        );

        if (status.equals("Delivered")) {

            deliveredRadioButton.setSelected(true);

        } else {

            notDeliveredRadioButton.setSelected(true);
        }

        notDeliveredRadioButton.setEnabled(true);
        deliveredRadioButton.setEnabled(true);

        updateStatusButton.setEnabled(true);

        selectedDeliveryLabel.setText(
                "Selected Delivery: #" +
                getCellValue(modelRow, 0)
        );
    }


    // =========================================
    // CLEAR DETAILS
    // =========================================

    private void clearDetails() {

        deliveryIdField.setText("");
        orderIdField.setText("");
        customerNameField.setText("");
        customerPhoneField.setText("");
        deliveryDateField.setText("");
        cityField.setText("");
        streetField.setText("");
        buildingNoField.setText("");
        floorNoField.setText("");
        deliveryTeamField.setText("");

        notDeliveredRadioButton.setSelected(true);

        notDeliveredRadioButton.setEnabled(false);
        deliveredRadioButton.setEnabled(false);

        updateStatusButton.setEnabled(false);

        selectedDeliveryLabel.setText(
                "Select a delivery from the table to view its details."
        );
    }


    // =========================================
    // UPDATE SELECTED DELIVERY STATUS
    // =========================================

    // =========================================
// UPDATE SELECTED DELIVERY STATUS
// =========================================

private void updateSelectedDeliveryStatus() {

    int viewRow = deliveriesTable.getSelectedRow();

    if (viewRow == -1) {
        return;
    }

    int modelRow =
            deliveriesTable.convertRowIndexToModel(viewRow);

    int deliveryId = Integer.parseInt(
            getCellValue(modelRow, 0)
    );

    String newStatus;
    String databaseStatus;

    if (deliveredRadioButton.isSelected()) {

        newStatus = "Delivered";
        databaseStatus = "Delivered";

    } else if (notDeliveredRadioButton.isSelected()) {

        newStatus = "Not Delivered";
        databaseStatus = "Pending";

    } else {

        return;
    }

    // Update the database first.
    boolean updated =
            new DeliveryDB().updateDeliveryStatus(
                    deliveryId,
                    databaseStatus
            );

    if (!updated) {

        JOptionPane.showMessageDialog(
                this,
                "Failed to update delivery status.",
                "Update Error",
                JOptionPane.ERROR_MESSAGE
        );

        return;
    }

    // Update the displayed table after database success.
    deliveryTableModel.setValueAt(
            newStatus,
            modelRow,
            10
    );

    // Reapply search and status filters.
    applyFilters();

    selectedDeliveryLabel.setText(
            "Selected Delivery: #" + deliveryId
    );

    JOptionPane.showMessageDialog(
            this,
            "Delivery status updated successfully."
    );
}
    // =========================================
    // STATUS MAPPING
    // =========================================

    private String normalizeStatus(String status) {

        if (status != null &&
                status.equalsIgnoreCase("Delivered")) {

            return "Delivered";
        }

        // Pending and On_Way are displayed as Not Delivered.
        return "Not Delivered";
    }


    // =========================================
    // GET TABLE CELL VALUE
    // =========================================

    private String getCellValue(
            int row,
            int column) {

        Object value =
                deliveryTableModel.getValueAt(row, column);

        return value == null ? "" : value.toString();
    }


    // =========================================
    // SHARED UI HELPERS
    // =========================================

    private JPanel createFieldGroup(
            String labelText,
            JComponent input) {

        JPanel panel = new JPanel();

        panel.setLayout(
                new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        panel.setOpaque(false);

        JLabel label = new JLabel(labelText);

        UITheme.styleLabel(label);

        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        input.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);

        panel.add(
                Box.createVerticalStrut(4)
        );

        panel.add(input);

        return panel;
    }


    // =========================================
    // BUTTON STYLING
    // =========================================

    private void styleActionButton(JButton button) {

        UITheme.styleButton(button);

        button.putClientProperty(
                "JButton.buttonType",
                "roundRect"
        );

        button.setMargin(
                new Insets(7, 14, 7, 14)
        );
    }


    private void styleFilterButton(JButton button) {

        button.setFont(UITheme.BUTTON_FONT);

        button.setForeground(UITheme.TEXT_COLOR);

        button.setBackground(UITheme.FIELD_BACKGROUND);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setOpaque(true);

        button.putClientProperty(
                "JButton.buttonType",
                "roundRect"
        );

        button.setMargin(
                new Insets(6, 12, 6, 12)
        );

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
    }


    // =========================================
    // UPDATE FILTER BUTTON APPEARANCE
    // =========================================

    private void updateFilterButtonStyles() {

        JButton[] filterButtons = {
            notDeliveredButton,
            deliveredButton
        };

        for (JButton button : filterButtons) {

            if (button == activeFilterButton) {

                button.setBackground(
                        UITheme.ACTIVE_BROWN
                );

                button.setForeground(Color.WHITE);

            } else {

                button.setBackground(
                        UITheme.FIELD_BACKGROUND
                );

                button.setForeground(
                        UITheme.TEXT_COLOR
                );
            }
        }
    }
// =========================================
// LOAD DELIVERIES FROM DATABASE
// =========================================

public void refreshDeliveries() {

    // Clear the previous table data.
    deliveryTableModel.setRowCount(0);

    // Clear previously selected delivery details.
    deliveriesTable.clearSelection();
    clearDetails();

    // Retrieve deliveries from the database.
    ArrayList<Object[]> rows =
            new DeliveryDB().getAllDeliveryRows();

    // Add the retrieved rows to the table.
    for (Object[] row : rows) {
        deliveryTableModel.addRow(row);
    }

    // Reapply the current search and status filters.
    applyFilters();
}
}
