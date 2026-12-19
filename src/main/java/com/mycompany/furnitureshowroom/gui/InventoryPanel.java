/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.furnitureshowroom.gui;

/**
 *
 * @author Home
 */

import com.mycompany.furnitureshowroom.classes.FurnitureClass;
import com.mycompany.furnitureshowroom.classes.InventoryClass;
import com.mycompany.furnitureshowroom.classes.WarehouseClass;
import com.mycompany.furnitureshowroom.db_access.FurnitureDB;
import com.mycompany.furnitureshowroom.db_access.InventoryDB;
import com.mycompany.furnitureshowroom.db_access.WarehouseDB;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import com.mycompany.furnitureshowroom.classes.SizeandColorOptions;


public class InventoryPanel extends javax.swing.JPanel {

    /**
     * Creates new form InventoryPanel
     */
    
    private JLabel[] labels;
    private InventoryDB idb;
    private String[] allSizes = new String[0];
    
    public InventoryPanel() {
        
        initComponents();

        labels = new JLabel[]{furniture_id_label, warehouse_id_label, inventory_color_label,
            inventory_size_label, inventory_id_label, price_label};

        idb = new InventoryDB();

        inventory_show_table.setModel(new DefaultTableModel(new Object[][]{},
                new String[]{"ID", "Furniture", "Warehouse", "Color", "Size", "Price", "Quantity"}));

        buildLayout();
        applyTheme();
        wireEvents();
        refreshAll();
    
    }
    
    private void buildLayout(){

        setLayout(new BorderLayout(0, 15));

        GridBagLayout gl = new GridBagLayout();
        gl.columnWidths = new int[]{300, 230, 230, 230};
        JPanel card = new JPanel(gl);
        UITheme.styleCard(card);

        inventory_id_textfield.setEditable(false);

        JComponent[] row1 = {furniture_combo, warehouse_combo, color_combo, size_combo};
        JComponent[] row2 = {inventory_id_textfield, price_textfield};

        for (JComponent c : row1) c.setPreferredSize(new Dimension(0, 38));
        for (JComponent c : row2) c.setPreferredSize(new Dimension(0, 38));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 8, 6, 8);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.anchor = GridBagConstraints.WEST;
        g.weightx = 1;

        for (int i = 0; i < 4; i++) {
            g.gridx = i; g.gridwidth = 1;
            g.gridy = 0; card.add(labels[i], g);
            g.gridy = 1; card.add(row1[i], g);
        }
        for (int i = 0; i < 2; i++) {
            g.gridx = i; g.gridwidth = 1;
            g.gridy = 2; card.add(labels[4 + i], g);
            g.gridy = 3; card.add(row2[i], g);
        }

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.setOpaque(false);
        buttons.add(inventory_search_button);
        buttons.add(inventory_show_all_button);
        buttons.add(inventory_update_price_button);

        g.gridx = 0; g.gridy = 4; g.gridwidth = 4;
        g.weightx = 0;
        g.fill = GridBagConstraints.NONE;
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(15, 8, 0, 8);
        card.add(buttons, g);

        add(card, BorderLayout.NORTH);
        add(jScrollPane1, BorderLayout.CENTER);
    }

    private void applyTheme(){

        UITheme.stylePanel(this);

        for (JLabel l : labels)
            UITheme.styleLabel(l);

        UITheme.styleTextField(inventory_id_textfield);
        UITheme.styleTextField(price_textfield);

        UITheme.styleComboBox(furniture_combo);
        UITheme.styleComboBox(warehouse_combo);
        UITheme.styleComboBox(color_combo);
        UITheme.styleComboBox(size_combo);

        for (JButton b : new JButton[]{inventory_search_button, inventory_show_all_button, inventory_update_price_button}) {
            b.setFont(new Font("Times New Roman", Font.BOLD, 18));
            UITheme.styleButton(b);
        }

        jScrollPane1.getViewport().setBackground(UITheme.FIELD_BACKGROUND);
        jScrollPane1.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        jScrollPane1.setBorder(BorderFactory.createLineBorder(UITheme.LIGHT_BEIGE, 2, true));

        inventory_show_table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        inventory_show_table.setFillsViewportHeight(true);
        UITheme.styleTable(inventory_show_table);

        int[] widths = {50, 260, 90, 90, 100, 90, 90};
        for (int i = 0; i < widths.length; i++)
            inventory_show_table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);

        // الكمية صفر بالأحمر (نلف الـ renderer اللي حطه UITheme)
        final int QTY_COL = 6;
        final TableCellRenderer base = inventory_show_table.getColumnModel().getColumn(QTY_COL).getCellRenderer() != null
                ? inventory_show_table.getColumnModel().getColumn(QTY_COL).getCellRenderer()
                : inventory_show_table.getDefaultRenderer(Object.class);

        inventory_show_table.getColumnModel().getColumn(QTY_COL).setCellRenderer((t, value, sel, focus, row, col) -> {
            Component comp = base.getTableCellRendererComponent(t, value, sel, focus, row, col);
            boolean zero = value != null && value.toString().equals("0");
            comp.setForeground(zero ? new Color(190, 30, 30) : UITheme.TEXT_COLOR);
            comp.setFont(comp.getFont().deriveFont(zero ? Font.BOLD : Font.PLAIN));
            return comp;
        });
    }
    
    private void wireEvents(){
        
        inventory_show_table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = inventory_show_table.getSelectedRow();
                if (row < 0) return;
                inventory_id_textfield.setText(inventory_show_table.getValueAt(row, 0).toString());
                price_textfield.setText(plainPrice(inventory_show_table.getValueAt(row, 5)));
            }});
    
        furniture_combo.addActionListener(e -> {
            FurnitureClass f = (FurnitureClass) furniture_combo.getSelectedItem();
            String[] sizes = f == null ? allSizes : SizeandColorOptions.sizesFor(f.getFurnitureCategory());
            size_combo.setModel(new DefaultComboBoxModel<>(sizes));
            size_combo.setSelectedIndex(-1);});
        
    }

    // يحوّل 13000.00 إلى 13000
    private String plainPrice(Object v){
        if (v == null) return "";
        return new java.math.BigDecimal(v.toString()).stripTrailingZeros().toPlainString();
    }

    // يُستدعى من الداشبورد كل ما انفتحت الصفحة، وزر show all
    public void refreshAll(){
        
        loadCombos();
        clearFields();
        try {
            
            fillTable(idb.getAllInventory());
        
        }
        
        catch (SQLException ex) {
            
            JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "DataBase Error", JOptionPane.ERROR_MESSAGE);
            ((DefaultTableModel) inventory_show_table.getModel()).setRowCount(0);
        
        }
        
        catch (Exception ex) {
            
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Connection to DataBase Failed", "Connection Failure", JOptionPane.ERROR_MESSAGE);
            ((DefaultTableModel) inventory_show_table.getModel()).setRowCount(0);
        
        }
    
    }


    private void loadCombos(){
        try {
            InventoryDB db = new InventoryDB();

            furniture_combo.setModel(new DefaultComboBoxModel<>(new FurnitureDB().getAllFurniture().toArray(new FurnitureClass[0])));
            warehouse_combo.setModel(new DefaultComboBoxModel<>(new WarehouseDB().getAllWarehouses().toArray(new WarehouseClass[0])));
            color_combo.setModel(new DefaultComboBoxModel<>(db.getColors().toArray(new String[0])));
            size_combo.setModel(new DefaultComboBoxModel<>(db.getSizes().toArray(new String[0])));

            furniture_combo.setSelectedIndex(-1);
            furniture_combo.setSelectedIndex(-1);
            warehouse_combo.setSelectedIndex(-1);
            color_combo.setSelectedIndex(-1);
            size_combo.setModel(new DefaultComboBoxModel<>(allSizes));
            size_combo.setSelectedIndex(-1);
            allSizes = db.getSizes().toArray(new String[0]);
            
        }
        catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Connection to DataBase Failed", "Connection Failure", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        inventory_id_label = new javax.swing.JLabel();
        furniture_id_label = new javax.swing.JLabel();
        warehouse_id_label = new javax.swing.JLabel();
        inventory_color_label = new javax.swing.JLabel();
        inventory_size_label = new javax.swing.JLabel();
        inventory_current_quantity_label = new javax.swing.JLabel();
        price_label = new javax.swing.JLabel();
        inventory_id_textfield = new javax.swing.JTextField();
        inventory_current_quantity_textfield = new javax.swing.JTextField();
        price_textfield = new javax.swing.JTextField();
        inventory_show_all_button = new javax.swing.JButton();
        inventory_search_button = new javax.swing.JButton();
        inventory_update_price_button = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        inventory_show_table = new javax.swing.JTable();
        inventory_to_home_button = new javax.swing.JButton();
        furniture_combo = new javax.swing.JComboBox<>();
        warehouse_combo = new javax.swing.JComboBox<>();
        color_combo = new javax.swing.JComboBox<>();
        size_combo = new javax.swing.JComboBox<>();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        inventory_id_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        inventory_id_label.setText("Inventory ID");

        furniture_id_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        furniture_id_label.setText("Furniture");

        warehouse_id_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        warehouse_id_label.setText("Warehouse");

        inventory_color_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        inventory_color_label.setText("Inventory Color");

        inventory_size_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        inventory_size_label.setText("Inventory Size");

        inventory_current_quantity_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        inventory_current_quantity_label.setText("Inventory Current Quantity");

        price_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        price_label.setText("Inventory Price");

        inventory_id_textfield.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        inventory_current_quantity_textfield.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        price_textfield.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        inventory_show_all_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        inventory_show_all_button.setText("show all");
        inventory_show_all_button.addActionListener(this::inventory_show_all_buttonActionPerformed);

        inventory_search_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        inventory_search_button.setText("search");
        inventory_search_button.addActionListener(this::inventory_search_buttonActionPerformed);

        inventory_update_price_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        inventory_update_price_button.setText("update price");
        inventory_update_price_button.addActionListener(this::inventory_update_price_buttonActionPerformed);

        inventory_show_table.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        inventory_show_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Inventory ID", "Furniture", "Warehouse", "Color", "Size", "Current Quantity", "Price"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(inventory_show_table);

        furniture_combo.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N

        warehouse_combo.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N

        color_combo.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N

        size_combo.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(563, 563, 563)
                        .addComponent(inventory_show_all_button)
                        .addGap(18, 18, 18)
                        .addComponent(inventory_search_button)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(inventory_update_price_button))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(furniture_id_label)
                            .addComponent(inventory_id_label)
                            .addComponent(warehouse_id_label)
                            .addComponent(inventory_color_label)
                            .addComponent(inventory_size_label)
                            .addComponent(price_label)
                            .addComponent(inventory_current_quantity_label, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(inventory_to_home_button))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(inventory_current_quantity_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(inventory_id_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(price_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(furniture_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(warehouse_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(color_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(size_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1099, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(inventory_to_home_button)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(inventory_show_all_button)
                    .addComponent(inventory_search_button)
                    .addComponent(inventory_update_price_button))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(inventory_id_label)
                            .addComponent(inventory_id_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(furniture_id_label)
                            .addComponent(furniture_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(warehouse_id_label)
                            .addComponent(warehouse_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(inventory_color_label)
                            .addComponent(color_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(inventory_size_label)
                            .addComponent(size_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(inventory_current_quantity_label)
                            .addComponent(inventory_current_quantity_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(price_label)
                            .addComponent(price_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(56, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void inventory_search_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inventory_search_buttonActionPerformed
        // TODO add your handling code here:
        
        FurnitureClass f = (FurnitureClass) furniture_combo.getSelectedItem();
        WarehouseClass w = (WarehouseClass) warehouse_combo.getSelectedItem();
        String color = (String) color_combo.getSelectedItem();
        String size = (String) size_combo.getSelectedItem();

        int furId = f == null ? 0 : f.getFurnitureId();
        int whId = w == null ? 0 : w.getWarehouseId();
        color = color == null ? "" : color;
        size = size == null ? "" : size;

        if (furId == 0 && whId == 0 && color.isEmpty() && size.isEmpty()) {
            
            JOptionPane.showMessageDialog(this, "Select at least one filter to search", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        
        }

        try {
            
            List<InventoryClass> list = new InventoryDB().searchInventory(furId, whId, color, size);

            if (list.isEmpty()) {
                
                JOptionPane.showMessageDialog(this, "Searched records are not found");
                ((DefaultTableModel) inventory_show_table.getModel()).setRowCount(0);
            
            } 
            
            else
                fillTable(list);
        
        }
        
        catch (SQLException ex) {
           
            JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "DataBase Error", JOptionPane.ERROR_MESSAGE);
        
        }
        
        catch (Exception ex) {
           
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Connection to DataBase Failed", "Connection Failure", JOptionPane.ERROR_MESSAGE);
        
        }

    }//GEN-LAST:event_inventory_search_buttonActionPerformed

    private void inventory_show_all_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inventory_show_all_buttonActionPerformed
        // TODO add your handling code here:
        
        refreshAll();
        
    }//GEN-LAST:event_inventory_show_all_buttonActionPerformed

    private void inventory_update_price_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inventory_update_price_buttonActionPerformed
        // TODO add your handling code here:
        
        String idText = inventory_id_textfield.getText().trim();
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a record to update");
            return;
        }

        try {
            String p = price_textfield.getText().trim();
            if (p.isEmpty())
                throw new IllegalArgumentException("Selling Price is required");

            int price;
            try { price = Integer.parseInt(p); }
            catch (NumberFormatException e) { throw new IllegalArgumentException("Selling Price must be a whole number"); }

            if (price <= 0)
                throw new IllegalArgumentException("Selling Price must be greater than zero");

            if (new InventoryDB().updateSellingPrice(Integer.parseInt(idText), price) == 0) {
                JOptionPane.showMessageDialog(this, "Inventory record not found", "Failure", JOptionPane.ERROR_MESSAGE);
                return;
            }

            JOptionPane.showMessageDialog(this, "Selling price updated successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
            refreshAll();
        
        }
        
        catch (IllegalArgumentException ex) {
           
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Failure", JOptionPane.ERROR_MESSAGE);
        
        }
        
        catch (SQLException ex) {
            
            JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "DataBase Error", JOptionPane.ERROR_MESSAGE);
        
        }
        
        catch (Exception ex) {
            
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Connection to DataBase Failed", "Connection Failure", JOptionPane.ERROR_MESSAGE);
        
        }
        
    }//GEN-LAST:event_inventory_update_price_buttonActionPerformed

    private void clearFields(){
        inventory_id_textfield.setText("");
        price_textfield.setText("");
    }

    private void fillTable(List<InventoryClass> list){
        
        DefaultTableModel m = (DefaultTableModel) inventory_show_table.getModel();
        m.setRowCount(0);
        for (InventoryClass i : list)
            m.addRow(new Object[]{
                i.getInventoryId(),
                i.getFurnitureId() + " - " + i.getFurnitureCategory() + " (" + i.getFurnitureSection() + ")",
                i.getWarehouseId(), i.getInventoryColor(), i.getInventorySize(),
                i.getInventorySellingPrice(), i.getInventoryCurrentQuantity()});
    
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> color_combo;
    private javax.swing.JComboBox<FurnitureClass> furniture_combo;
    private javax.swing.JLabel furniture_id_label;
    private javax.swing.JLabel inventory_color_label;
    private javax.swing.JLabel inventory_current_quantity_label;
    private javax.swing.JTextField inventory_current_quantity_textfield;
    private javax.swing.JLabel inventory_id_label;
    private javax.swing.JTextField inventory_id_textfield;
    private javax.swing.JButton inventory_search_button;
    private javax.swing.JButton inventory_show_all_button;
    private javax.swing.JTable inventory_show_table;
    private javax.swing.JLabel inventory_size_label;
    private javax.swing.JButton inventory_to_home_button;
    private javax.swing.JButton inventory_update_price_button;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel price_label;
    private javax.swing.JTextField price_textfield;
    private javax.swing.JComboBox<String> size_combo;
    private javax.swing.JComboBox<WarehouseClass> warehouse_combo;
    private javax.swing.JLabel warehouse_id_label;
    // End of variables declaration//GEN-END:variables
}
