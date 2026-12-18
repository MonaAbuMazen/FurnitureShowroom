
package com.mycompany.furnitureshowroom.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Cursor;
import java.awt.Color;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.Component;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

public class InstallmentsPanel extends JPanel {

    // Shared project colors.
    private static final Color TEXT_COLOR = UITheme.TEXT_COLOR;

    // Main sections.
    private final JPanel plansSection =
            new JPanel(new BorderLayout(8, 8));

    private final JPanel paymentsSection =
            new JPanel(new BorderLayout(8, 8));


    // =========================================
    // INSTALLMENT PLAN FORM
    // =========================================

    private final JTextField installmentIdField =
            new JTextField(10);

    private final JComboBox<String> orderIdComboBox =
            new JComboBox<>(new String[]{"Select Order..."});

    private final JTextField customerNameField =
            new JTextField(15);

    private final JTextField totalInstallmentsField =
            new JTextField(10);

    private final JTextField downPaymentField =
            new JTextField(10);

    private final JTextField monthlyPaymentField =
            new JTextField(10);

    private final JDateChooser finalDateDueChooser =
            new JDateChooser();

    private final JTextField installmentStatusField =
            new JTextField(10);


    // Plan action buttons.
    private final JButton addInstallmentButton =
            new JButton("Add Installment");

    private final JButton updateInstallmentButton =
            new JButton("Update");

    private final JButton deleteInstallmentButton =
            new JButton("Delete");


    // =========================================
    // SEARCH AND STATUS FILTERS
    // =========================================

    private final JTextField searchField =
            new JTextField(25);

    private final JButton activeButton =
            new JButton("Active");

    private final JButton completedButton =
            new JButton("Completed");

    private final JButton overdueButton =
            new JButton("Overdue");

    private JButton activeFilterButton;


    // =========================================
    // INSTALLMENT PLANS TABLE
    // =========================================

    private final String[] planColumns = {
        "Installment ID",
        "Order ID",
        "Customer",
        "Total Months",
        "Down Payment",
        "Monthly Payment",
        "Final Date Due",
        "Status"
    };

    private final DefaultTableModel planTableModel =
            new DefaultTableModel(planColumns, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable plansTable =
            new JTable(planTableModel);


    // =========================================
    // SELECTED INSTALLMENT SUMMARY
    // =========================================

    private final JLabel selectedPlanLabel =
            new JLabel(
                    "Select an installment plan above to display its payments."
            );

    private final JLabel totalMonthsValue =
            new JLabel("—");

    private final JLabel paidPaymentsValue =
            new JLabel("—");

    private final JLabel remainingPaymentsValue =
            new JLabel("—");

    private final JLabel monthlyAmountValue =
            new JLabel("—");


    // =========================================
    // INSTALLMENT PAYMENT FORM
    // =========================================

    private final JTextField paymentNumberField =
            new JTextField(10);

    private final JDateChooser paymentDateChooser =
            new JDateChooser();

    private final JTextField paymentAmountField =
            new JTextField(10);


    // Payment action buttons.
    private final JButton addPaymentButton =
            new JButton("Add Payment");

    private final JButton updatePaymentButton =
            new JButton("Update");

    private final JButton deletePaymentButton =
            new JButton("Delete");


    // =========================================
    // INSTALLMENT PAYMENTS TABLE
    // =========================================

    private final String[] paymentColumns = {
        "Payment Number",
        "Payment Date"
    };

    private final DefaultTableModel paymentTableModel =
            new DefaultTableModel(paymentColumns, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable paymentsTable =
            new JTable(paymentTableModel);


    // =========================================
    // CONSTRUCTOR
    // =========================================

  
public InstallmentsPanel() {

    setLayout(new BorderLayout());
    setBackground(UITheme.BACKGROUND);

    // Build both sections.
    buildPlansSection();
    buildPaymentsSection();

    // Main content holds both sections vertically.
    JPanel pageContent = new JPanel();

    pageContent.setLayout(
            new BoxLayout(pageContent, BoxLayout.Y_AXIS)
    );

    pageContent.setBackground(UITheme.BACKGROUND);

    pageContent.setBorder(
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
    );

    // Keep both sections aligned and displayed.
    plansSection.setAlignmentX(Component.LEFT_ALIGNMENT);
    paymentsSection.setAlignmentX(Component.LEFT_ALIGNMENT);

    pageContent.add(plansSection);
    pageContent.add(Box.createVerticalStrut(12));
    pageContent.add(paymentsSection);

    // The entire page gets its own vertical scrollbar.
    JScrollPane pageScrollPane = new JScrollPane(pageContent);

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

    add(pageScrollPane, BorderLayout.CENTER);

    // Payment controls are disabled until a plan is selected.
    // The payment section and its table remain visible.
    setPaymentControlsEnabled(false);
}


    // =========================================
    // INSTALLMENT PLANS SECTION
    // =========================================

    private void buildPlansSection() {

        UITheme.styleCard(plansSection);

        plansSection.setLayout(
                new BorderLayout(8, 8)
        );

        JLabel sectionTitle =
                new JLabel("1. Installment Plans");

        UITheme.styleLabel(sectionTitle);

        // Groups the form, buttons, search and filters together.
        JPanel topPanel = new JPanel(
                new BorderLayout(0, 8)
        );

        topPanel.setOpaque(false);

        JPanel controlsPanel = new JPanel();

        controlsPanel.setLayout(
                new BoxLayout(controlsPanel, BoxLayout.Y_AXIS)
        );

        controlsPanel.setOpaque(false);

        controlsPanel.add(createPlanForm());
        controlsPanel.add(Box.createVerticalStrut(6));

        controlsPanel.add(createPlanActionButtons());
        controlsPanel.add(Box.createVerticalStrut(6));

        controlsPanel.add(createPlanSearchAndFilters());

        topPanel.add(
                sectionTitle,
                BorderLayout.NORTH
        );

        topPanel.add(
                controlsPanel,
                BorderLayout.CENTER
        );

        plansSection.add(
                topPanel,
                BorderLayout.NORTH
        );

        // The table fills the remaining height of this section.
        plansSection.add(
                createPlansTable(),
                BorderLayout.CENTER
        );
    }


    // =========================================
    // INSTALLMENT PLAN FORM
    // =========================================

   private JPanel createPlanForm() {

    JPanel fieldsPanel = new JPanel(new GridBagLayout());
    fieldsPanel.setOpaque(false);

    // Automatically generated or calculated fields.
    installmentIdField.setEditable(false);
    customerNameField.setEditable(false);
    monthlyPaymentField.setEditable(false);
    installmentStatusField.setEditable(false);

    // Control the preferred widths of text fields.
    installmentIdField.setColumns(6);
    customerNameField.setColumns(18);
    totalInstallmentsField.setColumns(6);
    downPaymentField.setColumns(8);
    monthlyPaymentField.setColumns(9);
    installmentStatusField.setColumns(8);

    UITheme.styleTextField(installmentIdField);
    UITheme.styleTextField(customerNameField);
    UITheme.styleTextField(totalInstallmentsField);
    UITheme.styleTextField(downPaymentField);
    UITheme.styleTextField(monthlyPaymentField);
    UITheme.styleTextField(installmentStatusField);

    UITheme.styleComboBox(orderIdComboBox);

    // Controls the initial width of the Order ID combo box.
    orderIdComboBox.setPrototypeDisplayValue("000000");

    finalDateDueChooser.setDateFormatString("dd/MM/yyyy");
    finalDateDueChooser.setPreferredSize(
            new Dimension(140, 36)
    );

    String[][] labels = {
        {
            "Installment ID",
            "Order ID",
            "Customer Name",
            "Total Installments (Months)"
        },
        {
            "Down Payment",
            "Monthly Payment (Calculated)",
            "Final Date Due",
            "Installment Status"
        }
    };

    JComponent[][] inputs = {
        {
            installmentIdField,
            orderIdComboBox,
            customerNameField,
            totalInstallmentsField
        },
        {
            downPaymentField,
            monthlyPaymentField,
            finalDateDueChooser,
            installmentStatusField
        }
    };

    // Customer Name gets more width than ID and number fields.
    double[] columnWeights = {0.7, 0.85, 1.65, 1.0};

    GridBagConstraints gbc = new GridBagConstraints();

    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.anchor = GridBagConstraints.NORTHWEST;
    gbc.insets = new Insets(0, 0, 10, 12);
    gbc.weighty = 0;

    for (int row = 0; row < 2; row++) {

        for (int col = 0; col < 4; col++) {

            gbc.gridx = col;
            gbc.gridy = row;
            gbc.weightx = columnWeights[col];

            fieldsPanel.add(
                    createFieldGroup(labels[row][col], inputs[row][col]),
                    gbc
            );
        }
    }

    return fieldsPanel;
}

    // =========================================
    // PLAN ACTION BUTTONS
    // =========================================

    private JPanel createPlanActionButtons() {

        JPanel panel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0)
        );

        panel.setOpaque(false);

        styleActionButton(addInstallmentButton);
        styleActionButton(updateInstallmentButton);
        styleActionButton(deleteInstallmentButton);

        // Update and Delete require an existing selected plan.
        updateInstallmentButton.setEnabled(false);
        deleteInstallmentButton.setEnabled(false);

        panel.add(addInstallmentButton);
        panel.add(updateInstallmentButton);
        panel.add(deleteInstallmentButton);

        return panel;
    }


    // =========================================
    // SEARCH AND STATUS FILTERS
    // =========================================

    private JPanel createPlanSearchAndFilters() {

        JPanel panel = new JPanel(
                new BorderLayout(10, 0)
        );

        panel.setOpaque(false);

        UITheme.styleTextField(searchField);

        searchField.putClientProperty(
                "JTextField.placeholderText",
                "Search by Installment ID or Customer Name..."
        );

        JPanel filtersPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 6, 0)
        );

        filtersPanel.setOpaque(false);

        styleFilterButton(activeButton);
        styleFilterButton(completedButton);
        styleFilterButton(overdueButton);

        filtersPanel.add(activeButton);
        filtersPanel.add(completedButton);
        filtersPanel.add(overdueButton);

        activeButton.addActionListener(
                e -> setActiveFilter(activeButton)
        );

        completedButton.addActionListener(
                e -> setActiveFilter(completedButton)
        );

        overdueButton.addActionListener(
                e -> setActiveFilter(overdueButton)
        );

        // No All button is needed.
        // All plans will be displayed automatically at startup.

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
    // INSTALLMENT PLANS TABLE
    // =========================================

    private JPanel createPlansTable() {

        JPanel panel = new JPanel(
                new BorderLayout()
        );

        panel.setOpaque(false);

        UITheme.styleTable(plansTable);

        plansTable.setRowHeight(30);

        plansTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane =
                new JScrollPane(plansTable);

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

        // This preferred size belongs only to the plans table.
      scrollPane.setPreferredSize(
        new Dimension(1, 100)
);
        panel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        return panel;
    }


    // =========================================
    // INSTALLMENT PAYMENTS SECTION
    // =========================================

    private void buildPaymentsSection() {

        UITheme.styleCard(paymentsSection);

        paymentsSection.setLayout(
                new BorderLayout(8, 8)
        );

        // Section heading.
        JPanel headingPanel = new JPanel(
                new BorderLayout(0, 3)
        );

        headingPanel.setOpaque(false);

        JLabel sectionTitle =
                new JLabel("2. Installment Payments");

        UITheme.styleLabel(sectionTitle);

        selectedPlanLabel.setText(
                "Select an installment plan above to display its payments."
        );

        selectedPlanLabel.setFont(
                new java.awt.Font(
                        "SansSerif",
                        java.awt.Font.PLAIN,
                        13
                )
        );

        selectedPlanLabel.setForeground(
                UITheme.ACTIVE_BROWN
        );

        headingPanel.add(
                sectionTitle,
                BorderLayout.NORTH
        );

        headingPanel.add(
                selectedPlanLabel,
                BorderLayout.CENTER
        );


        // Payment information and action controls.
        JPanel controlsPanel = new JPanel();

        controlsPanel.setLayout(
                new BoxLayout(controlsPanel, BoxLayout.Y_AXIS)
        );

        controlsPanel.setOpaque(false);

        controlsPanel.add(createPaymentSummary());
        controlsPanel.add(Box.createVerticalStrut(6));

        controlsPanel.add(createPaymentForm());
        controlsPanel.add(Box.createVerticalStrut(5));

        controlsPanel.add(createPaymentActionButtons());


        // Keeps the payment controls above the history table.
        JPanel topPanel = new JPanel(
                new BorderLayout(0, 6)
        );

        topPanel.setOpaque(false);

        topPanel.add(
                headingPanel,
                BorderLayout.NORTH
        );

        topPanel.add(
                controlsPanel,
                BorderLayout.CENTER
        );

        paymentsSection.add(
                topPanel,
                BorderLayout.NORTH
        );

        // The payments table is ALWAYS displayed.
        // Only its data changes when another plan is selected.
        paymentsSection.add(
                createPaymentsTable(),
                BorderLayout.CENTER
        );
    }


    // =========================================
    // PAYMENT SUMMARY
    // =========================================

    private JPanel createPaymentSummary() {

        JPanel summaryPanel = new JPanel(
                new GridLayout(1, 4, 10, 0)
        );

        summaryPanel.setOpaque(false);

        summaryPanel.add(
                createSummaryCard(
                        "Total Months",
                        totalMonthsValue
                )
        );

        summaryPanel.add(
                createSummaryCard(
                        "Paid Payments",
                        paidPaymentsValue
                )
        );

        summaryPanel.add(
                createSummaryCard(
                        "Remaining Payments",
                        remainingPaymentsValue
                )
        );

        summaryPanel.add(
                createSummaryCard(
                        "Monthly Amount",
                        monthlyAmountValue
                )
        );

        return summaryPanel;
    }


    // Creates one summary card.
    private JPanel createSummaryCard(
            String title,
            JLabel valueLabel) {

        JPanel card = new JPanel(
                new BorderLayout(2, 4)
        );

        UITheme.styleCard(card);

        JLabel titleLabel = new JLabel(title);

        titleLabel.setForeground(TEXT_COLOR);
        titleLabel.setFont(UITheme.FIELD_FONT);

        valueLabel.setForeground(UITheme.DARK_BROWN);
        valueLabel.setFont(UITheme.TITLE_FONT);

        card.add(
                titleLabel,
                BorderLayout.NORTH
        );

        card.add(
                valueLabel,
                BorderLayout.CENTER
        );

        return card;
    }


    // =========================================
    // PAYMENT FORM
    // =========================================

    private JPanel createPaymentForm() {

    JPanel panel = new JPanel(new GridBagLayout());
    panel.setOpaque(false);

    // These values are generated or calculated automatically.
    paymentNumberField.setEditable(false);
    paymentAmountField.setEditable(false);

    paymentNumberField.setColumns(6);
    paymentAmountField.setColumns(8);

    UITheme.styleTextField(paymentNumberField);
    UITheme.styleTextField(paymentAmountField);

    paymentDateChooser.setDateFormatString("dd/MM/yyyy");
    paymentDateChooser.setPreferredSize(
            new Dimension(145, 36)
    );

    String[] labels = {
        "Payment Number (Automatic)",
        "Payment Date",
        "Payment Amount (Fixed)"
    };

    JComponent[] inputs = {
        paymentNumberField,
        paymentDateChooser,
        paymentAmountField
    };

    // Give the date field slightly more space.
    double[] columnWeights = {0.8, 1.2, 0.9};

    GridBagConstraints gbc = new GridBagConstraints();

    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.anchor = GridBagConstraints.NORTHWEST;
    gbc.insets = new Insets(0, 0, 0, 12);
    gbc.gridy = 0;

    for (int col = 0; col < 3; col++) {

        gbc.gridx = col;
        gbc.weightx = columnWeights[col];

        panel.add(
                createFieldGroup(labels[col], inputs[col]),
                gbc
        );
    }

    return panel;
}

    // =========================================
    // PAYMENT ACTION BUTTONS
    // =========================================

    private JPanel createPaymentActionButtons() {

        JPanel panel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0)
        );

        panel.setOpaque(false);

        styleActionButton(addPaymentButton);
        styleActionButton(updatePaymentButton);
        styleActionButton(deletePaymentButton);

        updatePaymentButton.setEnabled(false);
        deletePaymentButton.setEnabled(false);

        panel.add(addPaymentButton);
        panel.add(updatePaymentButton);
        panel.add(deletePaymentButton);

        return panel;
    }


    // =========================================
    // INSTALLMENT PAYMENTS TABLE
    // =========================================

    private JPanel createPaymentsTable() {

        JPanel panel = new JPanel(
                new BorderLayout()
        );

        panel.setOpaque(false);

        UITheme.styleTable(paymentsTable);

        paymentsTable.setRowHeight(28);

        paymentsTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane =
                new JScrollPane(paymentsTable);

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

        // This preferred size belongs only to the payments table.
       scrollPane.setPreferredSize(
        new Dimension(1, 85)
);

        panel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        return panel;
    }


    // =========================================
    // SHARED UI HELPERS
    // =========================================

    // Groups a label with its input component.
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

    // Align the label and input to the left.
    label.setAlignmentX(Component.LEFT_ALIGNMENT);
    input.setAlignmentX(Component.LEFT_ALIGNMENT);

    panel.add(label);
    panel.add(Box.createVerticalStrut(4));
    panel.add(input);

    return panel;
}


    // Applies the shared theme to action buttons.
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


    // Styles the status filter buttons.
    private void styleFilterButton(JButton button) {

        button.setFont(UITheme.BUTTON_FONT);
        button.setForeground(TEXT_COLOR);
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


    // Highlights the selected status filter.
    private void setActiveFilter(JButton selectedButton) {

        if (activeFilterButton != null) {

            activeFilterButton.setBackground(
                    UITheme.FIELD_BACKGROUND
            );

            activeFilterButton.setForeground(
                    TEXT_COLOR
            );
        }

        activeFilterButton = selectedButton;

        activeFilterButton.setBackground(
                UITheme.ACTIVE_BROWN
        );

        activeFilterButton.setForeground(
                Color.WHITE
        );
    }


    // Enables payment controls only after selecting a plan.
    private void setPaymentControlsEnabled(boolean enabled) {

        paymentNumberField.setEnabled(enabled);
        paymentDateChooser.setEnabled(enabled);
        paymentAmountField.setEnabled(enabled);

        addPaymentButton.setEnabled(enabled);

        updatePaymentButton.setEnabled(false);
        deletePaymentButton.setEnabled(false);
    }
}
