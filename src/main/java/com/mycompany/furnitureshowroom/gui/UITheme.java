/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.gui;

/**
 *
 * @author Home
 */

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.table.JTableHeader;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.Component;
import java.awt.Dimension;
import javax.swing.JComboBox;
import javax.swing.SwingConstants;

public class UITheme {
    
    public static final Color DARK_BROWN = new Color(91, 56, 37);
    public static final Color ACTIVE_BROWN = new Color(145, 108, 75);
    public static final Color BACKGROUND = new Color(244, 227, 207);
    public static final Color LIGHT_BEIGE = new Color(232, 206, 179);
    public static final Color TEXT_COLOR = new Color(65, 43, 29);
    public static final Color FIELD_BACKGROUND = new Color(255, 250, 243);
    public static final Color ALTERNATE_ROW = new Color(239, 220, 197);
    
    public static final Font TITLE_FONT = new Font("serif", Font.BOLD, 17);
    public static final Font BUTTON_FONT = new Font("serif", Font.BOLD, 17);
    public static final Font FIELD_FONT = new Font("serif", Font.BOLD, 17);
    public static final Font TABLE_FONT = new Font("Georgia", Font.PLAIN, 15);

    public static void stylePanel(JPanel panel){
        
        panel.setBackground(BACKGROUND);
        panel.setOpaque(true);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
    }
    
    public static void styleLabel(JLabel label){
        
        label.setForeground(TEXT_COLOR);
        label.setFont(TITLE_FONT);
        
    }
    
    public static void styleTextField(JTextField field){
        
        field.setBackground(FIELD_BACKGROUND);
        field.setForeground(TEXT_COLOR);
        field.setFont(FIELD_FONT);
        field.setMargin(new java.awt.Insets(8, 10, 8, 10));          

    }
    
    public static void styleComboBox(JComboBox combo){
        
        combo.setBackground(FIELD_BACKGROUND);
        combo.setForeground(TEXT_COLOR);
        combo.setFont(FIELD_FONT);
        
    }
    
    public static void styleButton(JButton button){
        
        button.setMargin(new java.awt.Insets(10, 22, 10, 22));
        button.setFont(new Font("serif", Font.BOLD, 18));
        button.setBackground(DARK_BROWN);
        button.setForeground(Color.WHITE);
        button.setFont(BUTTON_FONT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseEntered(java.awt.event.MouseEvent e) { button.setBackground(ACTIVE_BROWN); }
            @Override public void mouseExited(java.awt.event.MouseEvent e)  { button.setBackground(DARK_BROWN); }
        });
    
    }
    
    
    public static void styleTable(JTable table) {
                
        table.setBackground(FIELD_BACKGROUND);
        table.setForeground(TEXT_COLOR);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(32);

        table.setSelectionBackground(ACTIVE_BROWN);
        table.setSelectionForeground(Color.WHITE);

        table.setShowHorizontalLines(false);
        table.setShowVerticalLines(true);
        table.setGridColor(LIGHT_BEIGE);
        table.setIntercellSpacing(new Dimension(1, 0));

        table.setFillsViewportHeight(true);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JTableHeader header = table.getTableHeader();
        header.setBackground(DARK_BROWN);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Georgia", Font.BOLD, 15));
        header.setReorderingAllowed(false);
        header.setBorder(BorderFactory.createEmptyBorder());
        header.setPreferredSize(new Dimension(0, 38));
        header.setOpaque(true);
        
        DefaultTableCellRenderer renderer =
            new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {

                super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column
                );
                
                setFont(TABLE_FONT);

                if (isSelected) {
                    setBackground(LIGHT_BEIGE);
                    setForeground(TEXT_COLOR);
                } else {
                    setBackground(row % 2 == 0
                            ? FIELD_BACKGROUND
                            : ALTERNATE_ROW);

                    setForeground(TEXT_COLOR);
                }

                setHorizontalAlignment(SwingConstants.CENTER);
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));

                return this;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }
    }
    
    public static void styleCard(JPanel p) {
        
        p.setBackground(FIELD_BACKGROUND);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(LIGHT_BEIGE, 1, true),   // true = زوايا مدوّرة
            BorderFactory.createEmptyBorder(15, 20, 15, 20)));
    
    }

}
