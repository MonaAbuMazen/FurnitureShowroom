/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.furnitureshowroom.gui;

import com.mycompany.furnitureshowroom.classes.WarehouseClass;
import com.mycompany.furnitureshowroom.db_access.WarehouseDB;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Home
 */
public class WarehousePanel extends javax.swing.JPanel {

    private String oldcity, oldstreet, oldphone;
    private int oldbuildingNo;
    JLabel[] labels;
    JTextField[] fields;
/**
     * Creates new form WarehousePanel
     */
    
    public WarehousePanel() {
        initComponents();
        this.fields = new JTextField[]{warehouse_id_textfield, warehouse_city_textfield, warehouse_street_textfield, warehouse_building_No_textfield, warehouse_phone_textfield};
        this.labels = new JLabel[]{warehouse_id_label, warehouse_city_label, warehouse_street_label, warehouse_building_No_label, warehouse_phone_label};
      
        buildCreativeLayout();   
        setBorder(null);
        setPreferredSize(null);
        applyTheme();
        
        DefaultTableModel table = (DefaultTableModel) warehouse_show_table.getModel();
        table.setRowCount(0);
        
        int[] widths = {60, 150, 150, 60, 140};
        for(int i = 0; i < warehouse_show_table.getColumnCount(); i++)
            warehouse_show_table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        
        UITheme.styleTable(warehouse_show_table);
        
    }
    
    private void applyTheme(){
        
        UITheme.stylePanel(this);
        
        for(JLabel label: labels)
            UITheme.styleLabel(label);
        
        for(JTextField field: fields)
            UITheme.styleTextField(field);
        
        JButton[] buttons = {warehouse_add_button, warehouse_show_all_button, warehouse_search_button
                , warehouse_update_button, warehouse_delete_button, warehouse_clear_button};
     
        for(JButton button : buttons)
            UITheme.styleButton(button);
                
        warehouse_buttons_panel.setBackground(UITheme.BACKGROUND);
        warehouse_buttons_panel.setOpaque(false);
        UITheme.stylePanel(warehouse_buttons_panel);
        warehouse_buttons_panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        
        jScrollPane1.setBackground(UITheme.FIELD_BACKGROUND);
        jScrollPane1.getViewport().setBackground(UITheme.FIELD_BACKGROUND);
        jScrollPane1.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        jScrollPane1.setBorder(BorderFactory.createLineBorder(UITheme.LIGHT_BEIGE, 2, true));
        
    }
    
    private void buildCreativeLayout() {

        removeAll();
        setLayout(new BorderLayout(0, 15));

        // ===== بطاقة الحقول =====
        JPanel card = new JPanel(new GridBagLayout());
        UITheme.styleCard(card);

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 8, 6, 8);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.anchor = GridBagConstraints.WEST;

        // 4 حقول بكل صف: label فوق، textfield تحته
        for (int i = 0; i < labels.length; i++) {
            int row = i / 4;
            g.gridx = i % 4;
            g.weightx = 1;
            g.gridwidth = 1;

            g.gridy = row * 2;
            card.add(labels[i], g);

            g.gridy = row * 2 + 1;
            card.add(fields[i], g);
        }
        
        // ===== الأزرار =====
        warehouse_buttons_panel.removeAll();
        warehouse_buttons_panel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));
        warehouse_buttons_panel.add(warehouse_add_button);
        warehouse_buttons_panel.add(warehouse_show_all_button);
        warehouse_buttons_panel.add(warehouse_search_button);
        warehouse_buttons_panel.add(warehouse_update_button);
        warehouse_buttons_panel.add(warehouse_delete_button);
        warehouse_buttons_panel.add(warehouse_clear_button);

        g.gridx = 0;
        g.gridy = 4;
        g.gridwidth = 4;
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(15, 8, 0, 8);
        card.add(warehouse_buttons_panel, g);

        // ===== الجدول =====
        jScrollPane1.setPreferredSize(null);
        jScrollPane1.setBorder(BorderFactory.createLineBorder(UITheme.LIGHT_BEIGE, 2, true));
        String[] heads = {"ID", "City", "Street", "Building No.", "Phone"};
        for (int i = 0; i < heads.length; i++)
            warehouse_show_table.getColumnModel().getColumn(i).setHeaderValue(heads[i]);
        warehouse_show_table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        add(card, BorderLayout.NORTH);
        add(jScrollPane1, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        warehouse_id_label = new javax.swing.JLabel();
        warehouse_id_textfield = new javax.swing.JTextField();
        warehouse_phone_label = new javax.swing.JLabel();
        warehouse_phone_textfield = new javax.swing.JTextField();
        warehouse_city_label = new javax.swing.JLabel();
        warehouse_city_textfield = new javax.swing.JTextField();
        warehouse_street_label = new javax.swing.JLabel();
        warehouse_street_textfield = new javax.swing.JTextField();
        warehouse_building_No_label = new javax.swing.JLabel();
        warehouse_building_No_textfield = new javax.swing.JTextField();
        warehouse_buttons_panel = new javax.swing.JPanel();
        warehouse_add_button = new javax.swing.JButton();
        warehouse_show_all_button = new javax.swing.JButton();
        warehouse_search_button = new javax.swing.JButton();
        warehouse_update_button = new javax.swing.JButton();
        warehouse_delete_button = new javax.swing.JButton();
        warehouse_clear_button = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        warehouse_show_table = new javax.swing.JTable();

        warehouse_id_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        warehouse_id_label.setText("ID");

        warehouse_id_textfield.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        warehouse_phone_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        warehouse_phone_label.setText("Phone");

        warehouse_phone_textfield.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        warehouse_city_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        warehouse_city_label.setText("City");

        warehouse_city_textfield.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        warehouse_street_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        warehouse_street_label.setText("Street");

        warehouse_street_textfield.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        warehouse_building_No_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        warehouse_building_No_label.setText("Building No.");

        warehouse_building_No_textfield.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        warehouse_add_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        warehouse_add_button.setText("add");
        warehouse_add_button.addActionListener(this::warehouse_add_buttonActionPerformed);

        warehouse_show_all_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        warehouse_show_all_button.setText("show all");
        warehouse_show_all_button.addActionListener(this::warehouse_show_all_buttonActionPerformed);

        warehouse_search_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        warehouse_search_button.setText("search");
        warehouse_search_button.addActionListener(this::warehouse_search_buttonActionPerformed);

        warehouse_update_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        warehouse_update_button.setText("update");
        warehouse_update_button.addActionListener(this::warehouse_update_buttonActionPerformed);

        warehouse_delete_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        warehouse_delete_button.setText("delete");
        warehouse_delete_button.addActionListener(this::warehouse_delete_buttonActionPerformed);

        warehouse_clear_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        warehouse_clear_button.setText("clear");
        warehouse_clear_button.addActionListener(this::warehouse_clear_buttonActionPerformed);

        javax.swing.GroupLayout warehouse_buttons_panelLayout = new javax.swing.GroupLayout(warehouse_buttons_panel);
        warehouse_buttons_panel.setLayout(warehouse_buttons_panelLayout);
        warehouse_buttons_panelLayout.setHorizontalGroup(
            warehouse_buttons_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(warehouse_buttons_panelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(warehouse_add_button)
                .addGap(18, 18, 18)
                .addComponent(warehouse_show_all_button)
                .addGap(18, 18, 18)
                .addComponent(warehouse_search_button)
                .addGap(18, 18, 18)
                .addComponent(warehouse_update_button)
                .addGap(18, 18, 18)
                .addComponent(warehouse_delete_button)
                .addGap(18, 18, 18)
                .addComponent(warehouse_clear_button)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        warehouse_buttons_panelLayout.setVerticalGroup(
            warehouse_buttons_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(warehouse_buttons_panelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(warehouse_buttons_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(warehouse_add_button)
                    .addComponent(warehouse_show_all_button)
                    .addComponent(warehouse_search_button)
                    .addComponent(warehouse_update_button)
                    .addComponent(warehouse_delete_button)
                    .addComponent(warehouse_clear_button))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        warehouse_show_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "City", "Street", "Building No.", "Phone"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        warehouse_show_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                warehouse_show_tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(warehouse_show_table);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(warehouse_city_label)
                                .addGap(18, 18, 18)
                                .addComponent(warehouse_city_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(warehouse_id_label)
                                .addGap(30, 30, 30)
                                .addComponent(warehouse_id_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(13, 13, 13)))
                        .addGap(65, 65, 65)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(warehouse_phone_label)
                            .addComponent(warehouse_street_label))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(warehouse_street_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(76, 76, 76)
                                .addComponent(warehouse_building_No_label)
                                .addGap(18, 18, 18)
                                .addComponent(warehouse_building_No_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(warehouse_phone_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(277, 277, 277)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(245, 245, 245)
                        .addComponent(warehouse_buttons_panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(56, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(warehouse_id_label)
                    .addComponent(warehouse_id_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(warehouse_phone_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(warehouse_phone_label))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(warehouse_city_label)
                    .addComponent(warehouse_city_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(warehouse_street_label)
                    .addComponent(warehouse_street_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(warehouse_building_No_label)
                    .addComponent(warehouse_building_No_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addComponent(warehouse_buttons_panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(66, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void warehouse_add_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_warehouse_add_buttonActionPerformed
        // TODO add your handling code here:
        
    String city, street, phone;
    int building_No;
    
    city = warehouse_city_textfield.getText().trim();
    street = warehouse_street_textfield.getText().trim();
    String bn = warehouse_building_No_textfield.getText().trim();
    building_No = bn.isEmpty() ? 0 : Integer.parseInt(bn);   
    phone = warehouse_phone_textfield.getText().trim();
    
    if(city.isEmpty() && phone.isEmpty() && street.isEmpty() && city.isEmpty() && building_No == 0 && phone.isEmpty()){
        
        JOptionPane.showMessageDialog(this, "Fields are requiered");
        return;
        
    }
        
    try{
        
        WarehouseClass w = new WarehouseClass(city, street, building_No, phone);       
        WarehouseDB wdb = new WarehouseDB();
        wdb.insertWarehouse(w);
        JOptionPane.showMessageDialog(this, "Warehouse add Successfully (ID is already serial generated)", "Success", JOptionPane.INFORMATION_MESSAGE);
        fillTable(wdb.getAllWarehouses());
        clearFields();
        
    }
    
    catch(NumberFormatException ex){
        
        JOptionPane.showMessageDialog(this, "Building Number muse be a number", city, HEIGHT);
        
    }
    
    catch(IllegalArgumentException ex){
        
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Failure", JOptionPane.ERROR_MESSAGE);
    
    }
    
    catch(SQLException ex){
        
        JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "DataBase Error", JOptionPane.ERROR_MESSAGE);            
        return;
        
    }
    
    catch(Exception ex){
        
        JOptionPane.showMessageDialog(this, "Connection to DataBase Failed", "Connection Failure", JOptionPane.ERROR_MESSAGE);
        clearFields();
        return;
        
    }
    
        
    }//GEN-LAST:event_warehouse_add_buttonActionPerformed

    private void warehouse_show_all_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_warehouse_show_all_buttonActionPerformed
        // TODO add your handling code here:
        
        try{
           
          List<WarehouseClass> list = new WarehouseDB().getAllWarehouses();
          
          fillTable(list);
        
        }
        
        catch(SQLException ex){
        
            JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "DataBase Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
            DefaultTableModel table = (DefaultTableModel) warehouse_show_table.getModel();
            table.setRowCount(0);            
            return;
        
        }
        
        catch(Exception ex){
        
            JOptionPane.showMessageDialog(this, "Connection to DataBase Failed", "Connection Failure", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
            DefaultTableModel table = (DefaultTableModel) warehouse_show_table.getModel();
            table.setRowCount(0);
            return;
        
        }
        
        
    }//GEN-LAST:event_warehouse_show_all_buttonActionPerformed

    private void warehouse_search_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_warehouse_search_buttonActionPerformed
        // TODO add your handling code here:
        
        int id, buildingNo;
        String city, street, phone;
        
        city = warehouse_city_textfield.getText().trim();
        street = warehouse_street_textfield.getText().trim();
        phone = warehouse_phone_textfield.getText().trim();
       
        try{ 
            
            id = (warehouse_id_textfield.getText().trim().isEmpty()) ? 0 : Integer.parseInt(warehouse_id_textfield.getText().trim());
            buildingNo = (warehouse_building_No_textfield.getText().trim().isEmpty()) ? 0 : Integer.parseInt(warehouse_building_No_textfield.getText().trim());

            if(id == 0 && city.isEmpty() && street.isEmpty() && buildingNo == 0 && phone.isEmpty()){

                JOptionPane.showMessageDialog(this, "Enter at least one field to search", "Error", JOptionPane.ERROR_MESSAGE);
                return;

            }

            if(id < 0)
                throw new IllegalArgumentException("ID must not be negative or zero");
                
            if(!city.isEmpty() && !city.matches("[\\p{L}\\d _.'&-]+"))
                throw new IllegalArgumentException("City must not contain digits or symbols");

            if(!street.isEmpty() && !street.matches("[\\p{L}\\d _.'&-]+"))
                throw new IllegalArgumentException("Street must not contain digits or symbols");

            if(!phone.isEmpty() && !phone.matches("\\d{9,10}"))
                throw new IllegalArgumentException("Phone must be 9-10 digits");
            
            if(buildingNo < 0)
                throw new IllegalArgumentException("Building Number must not be negative or zero");

            WarehouseClass w = new WarehouseClass(0, city, street, buildingNo, phone);

            WarehouseDB wdb = new WarehouseDB();
            List<WarehouseClass> list = wdb.searchWarehouse(w);

            if(list.isEmpty())
                JOptionPane.showMessageDialog(this, "Searched records are not found");

            else{

                fillTable(list);

            }
                    
        }
        
        catch(NumberFormatException ex){
            
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Failure", JOptionPane.ERROR_MESSAGE);
            DefaultTableModel table = (DefaultTableModel) warehouse_show_table.getModel();
            table.setRowCount(0);
            return;
            
        }
        
        catch(IllegalArgumentException ex){
            
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Failure", JOptionPane.ERROR_MESSAGE);
            DefaultTableModel table = (DefaultTableModel) warehouse_show_table.getModel();
            table.setRowCount(0);
            return;
            
        }
        
        catch(SQLException ex){
        
            if("23505".equals(ex.getSQLState())){

                String msg = ex.getMessage();

                if(msg.contains("uq_warehouse_phone"))
                    JOptionPane.showMessageDialog(this, "This phone number already belongs to another warehouse", "Failure", JOptionPane.ERROR_MESSAGE);DefaultTableModel table = (DefaultTableModel) warehouse_show_table.getModel();
            
            }              
            
            DefaultTableModel table = (DefaultTableModel) warehouse_show_table.getModel();
            table.setRowCount(0);
            return;
        
        }
        
        catch(Exception ex){
            
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            DefaultTableModel table = (DefaultTableModel) warehouse_show_table.getModel();
            table.setRowCount(0);
            return;
            
        }
        
        
    }//GEN-LAST:event_warehouse_search_buttonActionPerformed

    private void warehouse_update_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_warehouse_update_buttonActionPerformed
        // TODO add your handling code here:
        
        String idText = warehouse_id_textfield.getText().trim();
        if(idText.isEmpty() || idText.equals("0")){
            
            JOptionPane.showMessageDialog(this, "Select a record to update");
            return;
        
        }
        
        String city, street, phone;
        int buildingNo;
        
        try{ 

            city = warehouse_city_textfield.getText().trim();
            street = warehouse_street_textfield.getText().trim();
            buildingNo = Integer.parseInt(warehouse_building_No_textfield.getText().trim());
            phone = warehouse_phone_textfield.getText().trim();
            
            if(city.equals(oldcity) && street.equals(oldstreet) && buildingNo == oldbuildingNo && phone.equals(oldphone)){
                
                JOptionPane.showMessageDialog(this, "No changes to update");
                return;
            
            }
            
            WarehouseClass w = new WarehouseClass();
            
            w.setWarehouseId(Integer.parseInt(warehouse_id_textfield.getText().trim()));
            w.setWarehouseCity(city);
            w.setWarehouseStreet(street);
            w.setWarehouseBuildingNo(buildingNo);
            w.setWarehousePhone(phone);
            
            WarehouseDB sdb = new WarehouseDB();
            int isfound = sdb.updateWarehouse(w);
            if(isfound == 0){
                
                JOptionPane.showMessageDialog(this, "Warehouse Not Found", "Failure", JOptionPane.ERROR_MESSAGE);
                return;
                
            }
            JOptionPane.showMessageDialog(this, "Record is updated successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
            
            List<WarehouseClass> list = sdb.getAllWarehouses();
            
            fillTable(list);
            
            clearFields();
            
        }
        
        catch(IllegalArgumentException ex){
            
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Failure", JOptionPane.ERROR_MESSAGE);
            return;
            
        }
        
        catch(SQLException ex){
        
            if("23505".equals(ex.getSQLState())){

                String msg = ex.getMessage();

                if(msg.contains("uq_warehouse_phone"))
                    JOptionPane.showMessageDialog(this, "This phone number already belongs to another warehouse", "Failure", JOptionPane.ERROR_MESSAGE);DefaultTableModel table = (DefaultTableModel) warehouse_show_table.getModel();
            
            }             
            
            return;
        
        }
        
        catch(Exception ex){
            
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
            
        }
        
        
    }//GEN-LAST:event_warehouse_update_buttonActionPerformed

    private void warehouse_delete_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_warehouse_delete_buttonActionPerformed
        // TODO add your handling code here:
        
        String idText = warehouse_id_textfield.getText().trim();
        int id = idText.isEmpty() ? 0 : Integer.parseInt(idText);
        
        if(id == 0){
            
            JOptionPane.showMessageDialog(this, "Select a record to delete");
            return;
            
        }
        
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete the selected warehouse?", "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if(choice != JOptionPane.YES_OPTION)
            return;
                
        try{
            
            WarehouseDB wdb = new WarehouseDB();
            int isfound = wdb.deleteWarehouse(id);  
            clearFields();
            if(isfound == 0){
                
                JOptionPane.showMessageDialog(this, "Warehouse Not Found", "Failure", JOptionPane.ERROR_MESSAGE);
                return;
                
            }
            clearFields();
            JOptionPane.showMessageDialog(this, "Selected record deleted successfully", "Success", JOptionPane.PLAIN_MESSAGE);
            fillTable(wdb.getAllWarehouses());
            
        }
        
        catch (SQLException ex) {
            
            if ("23503".equals(ex.getSQLState())) {
                
                JOptionPane.showMessageDialog(this,
                    "Cannot delete this warehouse because it has related supplyments.\n"
                  + "Delete its supplyments first.",
                    "Delete Failure", JOptionPane.ERROR_MESSAGE);
                
            } 
            
            else {
                
                JOptionPane.showMessageDialog(this,
                    "DataBase Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
                
            }
            
            ex.printStackTrace();
            return;
            
        }
        
        catch(Exception ex){
            
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
            
        }
        
        
    }//GEN-LAST:event_warehouse_delete_buttonActionPerformed

    private void warehouse_clear_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_warehouse_clear_buttonActionPerformed
        // TODO add your handling code here:
        
        clearFields();
        
    }//GEN-LAST:event_warehouse_clear_buttonActionPerformed

    private void warehouse_show_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_warehouse_show_tableMouseClicked
        // TODO add your handling code here:
        
        int row = warehouse_show_table.getSelectedRow();

        if(row < 0){

            return;

        }

        warehouse_id_textfield.setText(warehouse_show_table.getValueAt(row, 0).toString());
        warehouse_id_textfield.setEditable(false);
        warehouse_city_textfield.setText(warehouse_show_table.getValueAt(row, 1).toString());
        warehouse_street_textfield.setText(warehouse_show_table.getValueAt(row, 2).toString());
        warehouse_building_No_textfield.setText(warehouse_show_table.getValueAt(row, 3).toString());
        warehouse_phone_textfield.setText(warehouse_show_table.getValueAt(row, 4).toString());
        
        setOldFields(warehouse_city_textfield.getText(), warehouse_street_textfield.getText(), Integer.parseInt(warehouse_building_No_textfield.getText())
            , warehouse_phone_textfield.getText());

        
    }//GEN-LAST:event_warehouse_show_tableMouseClicked

    public void clearFields(){
        
        warehouse_id_textfield.setText("");
        warehouse_id_textfield.setEditable(true);
        warehouse_city_textfield.setText("");
        warehouse_street_textfield.setText("");
        warehouse_building_No_textfield.setText("");
        warehouse_phone_textfield.setText("");
        
    }
    
    public void setOldFields(String oldcity, String oldstreet, int oldbuildingNo, String oldphone){
        
        this.oldcity = oldcity;
        this.oldstreet = oldstreet;
        this.oldbuildingNo = oldbuildingNo;
        this.oldphone = oldphone;
        
    }
    
    private void fillTable(List<WarehouseClass> list) {
        
        DefaultTableModel m = (DefaultTableModel) warehouse_show_table.getModel();
        m.setRowCount(0);
        for (WarehouseClass w : list)
            m.addRow(new Object[]{w.getWarehouseId(), w.getWarehouseCity(), w.getWarehouseStreet(),
                    w.getWarehouseBuildingNo(), w.getWarehousePhone()});
    
    }
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton warehouse_add_button;
    private javax.swing.JLabel warehouse_building_No_label;
    private javax.swing.JTextField warehouse_building_No_textfield;
    private javax.swing.JPanel warehouse_buttons_panel;
    private javax.swing.JLabel warehouse_city_label;
    private javax.swing.JTextField warehouse_city_textfield;
    private javax.swing.JButton warehouse_clear_button;
    private javax.swing.JButton warehouse_delete_button;
    private javax.swing.JLabel warehouse_id_label;
    private javax.swing.JTextField warehouse_id_textfield;
    private javax.swing.JLabel warehouse_phone_label;
    private javax.swing.JTextField warehouse_phone_textfield;
    private javax.swing.JButton warehouse_search_button;
    private javax.swing.JButton warehouse_show_all_button;
    private javax.swing.JTable warehouse_show_table;
    private javax.swing.JLabel warehouse_street_label;
    private javax.swing.JTextField warehouse_street_textfield;
    private javax.swing.JButton warehouse_update_button;
    // End of variables declaration//GEN-END:variables
}
