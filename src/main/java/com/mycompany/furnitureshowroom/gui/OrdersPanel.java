package com.mycompany.furnitureshowroom.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import com.toedter.calendar.JDateChooser;

public class OrdersPanel extends JPanel {

private final Color BACKGROUND =
        new Color(247, 244, 237);

private final Color TEXT_COLOR =
        new Color(65, 49, 37);

public OrdersPanel() {

    setLayout(new BorderLayout(0, 20));
    setBackground(BACKGROUND);

    setBorder(
        BorderFactory.createEmptyBorder(10, 10, 10, 10)
    );

    add(createTopPanel(), BorderLayout.NORTH);
}

private JPanel createTopPanel() {

    JPanel panel = new JPanel(
        new FlowLayout(FlowLayout.LEFT, 12, 5)
    );

    panel.setOpaque(false);

    // Search by Order ID
    JLabel searchLabel = new JLabel("Search by Order ID:");

    JTextField searchField = new JTextField();
    searchField.setPreferredSize(new Dimension(200, 36));

    // Select a specific date
    JLabel dateLabel = new JLabel("Date:");

    JDateChooser dateChooser = new JDateChooser();
    dateChooser.setPreferredSize(new Dimension(150, 36));
    dateChooser.setDateFormatString("dd/MM/yyyy");

    panel.add(searchLabel);
    panel.add(searchField);
    panel.add(dateLabel);
    panel.add(dateChooser);

    return panel;
}
}