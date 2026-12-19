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

import java.util.ArrayList;
import java.time.LocalDate;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import com.mycompany.furnitureshowroom.classes.InstallmentPaymentClass;
import com.mycompany.furnitureshowroom.db_access.InstallmentDB;
import com.mycompany.furnitureshowroom.db_access.InstallmentPaymentDB;

import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;


public class InstallmentsPanel extends JPanel {

    private String selectedStatusFilter = null;

    private static final Color TEXT_COLOR = UITheme.TEXT_COLOR;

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


    // =========================================
    // PLAN ACTION BUTTONS
    // =========================================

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


    // Only adding a payment is allowed.
    // Recorded payments cannot be edited or deleted.

    private final JButton addPaymentButton =
            new JButton("Add Payment");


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

        buildPlansSection();
        buildPaymentsSection();

        JPanel pageContent = new JPanel();

        pageContent.setLayout(
                new BoxLayout(pageContent, BoxLayout.Y_AXIS)
        );

        pageContent.setBackground(UITheme.BACKGROUND);

        pageContent.setBorder(
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        );

        plansSection.setAlignmentX(Component.LEFT_ALIGNMENT);
        paymentsSection.setAlignmentX(Component.LEFT_ALIGNMENT);

        pageContent.add(plansSection);
        pageContent.add(Box.createVerticalStrut(12));
        pageContent.add(paymentsSection);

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

        add(pageScrollPane, BorderLayout.CENTER);

        setPaymentControlsEnabled(false);

        configurePlanTableLoading();

        // Add payment listener.
        addPaymentButton.addActionListener(
                e -> addPayment()
        );

        // Update installment plan listener.
        updateInstallmentButton.addActionListener(
                e -> updateSelectedInstallment()
        );

        // Delete installment plan listener.
        deleteInstallmentButton.addActionListener(
                e -> deleteSelectedInstallment()
        );

        // Refresh installment data whenever the page is shown again.
        addComponentListener(new ComponentAdapter() {

            @Override
            public void componentShown(ComponentEvent e) {
                refreshInstallments();
            }
        });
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

        plansSection.add(
                createPlansTable(),
                BorderLayout.CENTER
        );
    }


    // =========================================
    // INSTALLMENT PLAN FORM
    // =========================================

    private JPanel createPlanForm() {

        JPanel fieldsPanel =
                new JPanel(new GridBagLayout());

        fieldsPanel.setOpaque(false);

        installmentIdField.setEditable(false);
        customerNameField.setEditable(false);
        monthlyPaymentField.setEditable(false);
        installmentStatusField.setEditable(false);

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

        orderIdComboBox.setPrototypeDisplayValue("000000");

        // Order ID is displayed from the selected plan.
        orderIdComboBox.setEnabled(false);

        styleDateChooser(finalDateDueChooser);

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

        double[] columnWeights = {0.7, 0.85, 1.65, 1.0};

        GridBagConstraints gbc =
                new GridBagConstraints();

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
                        createFieldGroup(
                                labels[row][col],
                                inputs[row][col]
                        ),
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

        styleActionButton(updateInstallmentButton);
        styleActionButton(deleteInstallmentButton);

        updateInstallmentButton.setEnabled(false);
        deleteInstallmentButton.setEnabled(false);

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

        plansTable.getSelectionModel()
                .addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                loadSelectedPlan();
            }
        });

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

        JPanel panel = new JPanel(
                new GridBagLayout()
        );

        panel.setOpaque(false);

        paymentNumberField.setEditable(false);
        paymentAmountField.setEditable(false);

        paymentNumberField.setColumns(6);
        paymentAmountField.setColumns(9);

        UITheme.styleTextField(paymentNumberField);
        UITheme.styleTextField(paymentAmountField);

        styleDateChooser(paymentDateChooser);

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

        double[] columnWeights = {0.8, 1.2, 0.9};

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.insets = new Insets(0, 0, 0, 12);
        gbc.gridy = 0;

        for (int col = 0; col < 3; col++) {

            gbc.gridx = col;
            gbc.weightx = columnWeights[col];

            panel.add(
                    createFieldGroup(
                            labels[col],
                            inputs[col]
                    ),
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

        panel.add(addPaymentButton);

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
        panel.add(Box.createVerticalStrut(4));
        panel.add(input);

        return panel;
    }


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


    // =========================================
    // LOAD INSTALLMENT PLANS
    // =========================================

    private void configurePlanTableLoading() {

        searchField.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

            @Override
            public void insertUpdate(
                    javax.swing.event.DocumentEvent e) {

                loadInstallmentPlans();
            }

            @Override
            public void removeUpdate(
                    javax.swing.event.DocumentEvent e) {

                loadInstallmentPlans();
            }

            @Override
            public void changedUpdate(
                    javax.swing.event.DocumentEvent e) {

                loadInstallmentPlans();
            }
        });

        refreshInstallments();
    }


    public void loadInstallmentPlans() {

        planTableModel.setRowCount(0);

        try {

            ArrayList<Object[]> rows =
                    new InstallmentDB().getInstallmentRows(
                            selectedStatusFilter,
                            searchField.getText()
                    );

            for (Object[] row : rows) {
                planTableModel.addRow(row);
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Could not load installment plans:\n"
                    + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // =========================================
    // STATUS FILTER
    // =========================================

    private void setActiveFilter(JButton selectedButton) {

        if (activeFilterButton != null) {

            activeFilterButton.setBackground(
                    UITheme.FIELD_BACKGROUND
            );

            activeFilterButton.setForeground(TEXT_COLOR);
        }

        activeFilterButton = selectedButton;

        activeFilterButton.setBackground(
                UITheme.ACTIVE_BROWN
        );

        activeFilterButton.setForeground(Color.WHITE);

        if (selectedButton == activeButton) {

            selectedStatusFilter = "Active";

        } else if (selectedButton == completedButton) {

            selectedStatusFilter = "Completed";

        } else if (selectedButton == overdueButton) {

            selectedStatusFilter = "Overdue";
        }

        loadInstallmentPlans();
    }


    // =========================================
    // ENABLE / DISABLE PAYMENT CONTROLS
    // =========================================

    private void setPaymentControlsEnabled(boolean enabled) {

        // Keep the same visual appearance as Installment Details.
        paymentNumberField.setEnabled(true);
        paymentAmountField.setEnabled(true);
        paymentDateChooser.setEnabled(true);

        // Only the action depends on selecting a plan.
        addPaymentButton.setEnabled(enabled);
    }


    // =========================================
    // LOAD SELECTED INSTALLMENT PLAN
    // =========================================

    private void loadSelectedPlan() {

        int viewRow = plansTable.getSelectedRow();

        if (viewRow == -1) {

            clearSelectedPlan();
            return;
        }

        int modelRow =
                plansTable.convertRowIndexToModel(viewRow);

        int installmentId = Integer.parseInt(
                planTableModel.getValueAt(modelRow, 0).toString()
        );

        int orderId = Integer.parseInt(
                planTableModel.getValueAt(modelRow, 1).toString()
        );

        String customerName =
                planTableModel.getValueAt(modelRow, 2).toString();

        int totalMonths = Integer.parseInt(
                planTableModel.getValueAt(modelRow, 3).toString()
        );

        String downPayment =
                planTableModel.getValueAt(modelRow, 4).toString();

        String monthlyPayment =
                planTableModel.getValueAt(modelRow, 5).toString();

        Object finalDate =
                planTableModel.getValueAt(modelRow, 6);

        String status =
                planTableModel.getValueAt(modelRow, 7).toString();

        installmentIdField.setText(
                String.valueOf(installmentId)
        );

        orderIdComboBox.setSelectedItem(
                String.valueOf(orderId)
        );

        customerNameField.setText(customerName);

        totalInstallmentsField.setText(
                String.valueOf(totalMonths)
        );

        downPaymentField.setText(downPayment);

        monthlyPaymentField.setText(monthlyPayment);

        installmentStatusField.setText(status);

        finalDateDueChooser.setDate(null);

        if (finalDate instanceof LocalDate) {

            finalDateDueChooser.setDate(
                    java.sql.Date.valueOf((LocalDate) finalDate)
            );

        } else if (finalDate instanceof java.util.Date) {

            finalDateDueChooser.setDate(
                    (java.util.Date) finalDate
            );
        }

        selectedPlanLabel.setText(
                "Selected Plan: #" + installmentId
                + " | Order #" + orderId
        );

        setPaymentControlsEnabled(true);

        loadPaymentsForSelectedPlan(
                installmentId,
                totalMonths,
                monthlyPayment
        );

        updateInstallmentButton.setEnabled(true);
        deleteInstallmentButton.setEnabled(true);
    }


    // =========================================
    // LOAD PAYMENTS FOR SELECTED PLAN
    // =========================================

    private void loadPaymentsForSelectedPlan(
            int installmentId,
            int totalMonths,
            String monthlyPayment) {

        paymentTableModel.setRowCount(0);

        ArrayList<InstallmentPaymentClass> payments =
                new InstallmentPaymentDB()
                        .getPaymentsByInstallmentId(installmentId);

        java.time.format.DateTimeFormatter formatter =
                java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (InstallmentPaymentClass payment : payments) {

            int paymentNumber =
                    payment.getInstallmentPaymentNumber();

            LocalDate paymentDate =
                    payment.getPaymentDate();

            String formattedDate = paymentDate == null
                    ? "—"
                    : paymentDate.format(formatter);

            paymentTableModel.addRow(new Object[]{
                paymentNumber,
                formattedDate
            });
        }

        int paidCount = payments.size();

        int remainingCount = Math.max(
                0,
                totalMonths - paidCount
        );

        totalMonthsValue.setText(
                String.valueOf(totalMonths)
        );

        paidPaymentsValue.setText(
                String.valueOf(paidCount)
        );

        remainingPaymentsValue.setText(
                String.valueOf(remainingCount)
        );

        monthlyAmountValue.setText(monthlyPayment);

        int nextPaymentNumber =
                findNextAvailablePaymentNumber(totalMonths);

        paymentNumberField.setText(
                nextPaymentNumber == 0
                        ? ""
                        : String.valueOf(nextPaymentNumber)
        );

        paymentAmountField.setText(monthlyPayment);

        paymentDateChooser.setDate(
                new java.util.Date()
        );

        addPaymentButton.setEnabled(
                remainingCount > 0 && nextPaymentNumber > 0
        );
    }


    // =========================================
    // FIND NEXT AVAILABLE PAYMENT NUMBER
    // =========================================

    private int findNextAvailablePaymentNumber(
            int totalMonths) {

        boolean[] usedPaymentNumbers =
                new boolean[totalMonths + 1];

        for (int row = 0;
                row < paymentTableModel.getRowCount();
                row++) {

            int paymentNumber = Integer.parseInt(
                    paymentTableModel.getValueAt(row, 0).toString()
            );

            if (paymentNumber >= 1
                    && paymentNumber <= totalMonths) {

                usedPaymentNumbers[paymentNumber] = true;
            }
        }

        for (int i = 1; i <= totalMonths; i++) {

            if (!usedPaymentNumbers[i]) {
                return i;
            }
        }

        return 0;
    }


    // =========================================
    // CLEAR SELECTED PLAN
    // =========================================

    private void clearSelectedPlan() {

        installmentIdField.setText("");

        orderIdComboBox.setSelectedItem("Select Order...");

        customerNameField.setText("");
        totalInstallmentsField.setText("");
        downPaymentField.setText("");
        monthlyPaymentField.setText("");

        finalDateDueChooser.setDate(null);

        installmentStatusField.setText("");

        paymentTableModel.setRowCount(0);

        paymentNumberField.setText("");
        paymentDateChooser.setDate(null);
        paymentAmountField.setText("");

        totalMonthsValue.setText("—");
        paidPaymentsValue.setText("—");
        remainingPaymentsValue.setText("—");
        monthlyAmountValue.setText("—");

        selectedPlanLabel.setText(
                "Select an installment plan above to display its payments."
        );

        updateInstallmentButton.setEnabled(false);
        deleteInstallmentButton.setEnabled(false);

        setPaymentControlsEnabled(false);
    }


    // =========================================
    // UPDATE SELECTED INSTALLMENT
    // =========================================

    private void updateSelectedInstallment() {

        if (installmentIdField.getText().trim().isEmpty()) {
            return;
        }

        int installmentId;
        int totalMonths;
        int downPayment;

        try {

            installmentId = Integer.parseInt(
                    installmentIdField.getText().trim()
            );

            totalMonths = Integer.parseInt(
                    totalInstallmentsField.getText().trim()
            );

            downPayment = Integer.parseInt(
                    downPaymentField.getText().trim()
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numeric values.",
                    "Invalid Input",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        java.util.Date selectedDate =
                finalDateDueChooser.getDate();

        if (totalMonths <= 0
                || downPayment < 0
                || selectedDate == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid installment information."
            );

            return;
        }

        LocalDate finalDateDue =
                new java.sql.Date(
                        selectedDate.getTime()
                ).toLocalDate();

        boolean updated =
                new InstallmentDB().updateInstallment(
                        installmentId,
                        totalMonths,
                        downPayment,
                        finalDateDue
                );

        if (!updated) {

            JOptionPane.showMessageDialog(
                    this,
                    "Could not update the installment plan. "
                    + "Make sure the total installments are not "
                    + "less than the payments already recorded.",
                    "Update Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        refreshInstallments();

        JOptionPane.showMessageDialog(
                this,
                "Installment plan updated successfully."
        );
    }


    // =========================================
    // DELETE SELECTED INSTALLMENT
    // =========================================

    private void deleteSelectedInstallment() {

        if (installmentIdField.getText().trim().isEmpty()) {
            return;
        }

        int installmentId;

        try {

            installmentId = Integer.parseInt(
                    installmentIdField.getText().trim()
            );

        } catch (NumberFormatException ex) {

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this installment plan?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        boolean deleted =
                new InstallmentDB().deleteInstallment(installmentId);

        if (!deleted) {

            JOptionPane.showMessageDialog(
                    this,
                    "Could not delete this installment plan. "
                    + "A plan with recorded payments cannot be deleted.",
                    "Delete Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        plansTable.clearSelection();

        clearSelectedPlan();

        refreshInstallments();

        JOptionPane.showMessageDialog(
                this,
                "Installment plan deleted successfully."
        );
    }


    // =========================================
    // ADD INSTALLMENT PAYMENT
    // =========================================

    private void addPayment() {

        if (installmentIdField.getText().trim().isEmpty()) {
            return;
        }

        int installmentId = Integer.parseInt(
                installmentIdField.getText()
        );

        int totalMonths = Integer.parseInt(
                totalInstallmentsField.getText()
        );

        int nextPaymentNumber =
                findNextAvailablePaymentNumber(totalMonths);

        if (nextPaymentNumber == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "All installment payments have already been recorded."
            );

            return;
        }

        java.util.Date selectedDate =
                paymentDateChooser.getDate();

        if (selectedDate == null) {
            selectedDate = new java.util.Date();
        }

        LocalDate paymentDate =
                selectedDate.toInstant()
                        .atZone(java.time.ZoneId.systemDefault())
                        .toLocalDate();

        InstallmentPaymentClass payment =
                new InstallmentPaymentClass();

        payment.setInstallmentId(installmentId);

        payment.setInstallmentPaymentNumber(
                nextPaymentNumber
        );

        payment.setPaymentDate(paymentDate);

        boolean inserted =
                new InstallmentPaymentDB()
                        .insertInstallmentPayment(payment);

        if (!inserted) {

            JOptionPane.showMessageDialog(
                    this,
                    "Could not add the installment payment.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        refreshInstallments();

        JOptionPane.showMessageDialog(
                this,
                "Payment added successfully."
        );
    }


    // =========================================
    // REFRESH INSTALLMENT PLANS
    // =========================================

    public void refreshInstallments() {

        int selectedInstallmentId = -1;

        int selectedRow = plansTable.getSelectedRow();

        if (selectedRow != -1) {

            int modelRow =
                    plansTable.convertRowIndexToModel(selectedRow);

            selectedInstallmentId = Integer.parseInt(
                    planTableModel.getValueAt(modelRow, 0).toString()
            );
        }

        try {

            new InstallmentDB().refreshInstallmentStatuses();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Could not refresh installment statuses:\n"
                    + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        loadInstallmentPlans();

        // Restore the selected plan after reloading.
        if (selectedInstallmentId != -1) {

            for (int row = 0;
                    row < planTableModel.getRowCount();
                    row++) {

                int currentId = Integer.parseInt(
                        planTableModel.getValueAt(row, 0).toString()
                );

                if (currentId == selectedInstallmentId) {

                    plansTable.setRowSelectionInterval(row, row);
                    return;
                }
            }
        }
    }


    // =========================================
    // DATE CHOOSER STYLE
    // =========================================

    private void styleDateChooser(JDateChooser chooser) {

        chooser.setDateFormatString("dd/MM/yyyy");

        chooser.setPreferredSize(
                new Dimension(140, 36)
        );

        Component editor =
                chooser.getDateEditor().getUiComponent();

        if (editor instanceof JTextField) {
            UITheme.styleTextField((JTextField) editor);
        }
    }

}