/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.furnitureshowroom.gui;

/**
 *
 * @author Home
 */

import com.mycompany.furnitureshowroom.classes.SupplierClass;
import com.mycompany.furnitureshowroom.db_access.SupplierDB;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JPanel;
import javax.swing.JTable;
import static javax.swing.JTable.AUTO_RESIZE_OFF;
import javax.swing.UIManager;

public class SupplierPanel extends javax.swing.JPanel {

    /**
     * Creates new form SupplierPanel
     */
    
    private String oldname, oldphone, oldemail, oldcity, oldstreet, oldtaxnumber;
    private JLabel[] labels;

    private JTextField[] fields;
    
    
    public SupplierPanel() {
        
        initComponents();
        this.fields = new JTextField[]{supplier_id_textfield, supplier_name_textfield, supplier_phone_textfield, supplier_email_address_textfield, supplier_city_textfield, supplier_street_textfield, supplier_tax_number_textfield};
        this.labels = new JLabel[]{supplier_id_label, supplier_name_label, supplier_phone_label, supplier_email_address_label, supplier_city_label, supplier_street_label, supplier_tax_number_label};
        buildCreativeLayout();   
        setBorder(null);
        setPreferredSize(null);
        applyTheme();
        
        DefaultTableModel table = (DefaultTableModel) supplier_show_table.getModel();
        table.setRowCount(0);
        
        int[] widths = {60, 150, 120, 220, 110, 150, 130};
        for(int i = 0; i < supplier_show_table.getColumnCount(); i++)
            supplier_show_table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        
        UITheme.styleTable(supplier_show_table);
         
    }
    
    private void applyTheme(){
        
        UITheme.stylePanel(this);
        
        for(JLabel label: labels)
            UITheme.styleLabel(label);
        
        for(JTextField field: fields)
            UITheme.styleTextField(field);
        
        JButton[] buttons = {supplier_add_button, supplier_show_all_button, supplier_search_button
                , supplier_update_button, supplier_delete_button, supplier_clear_button};
     
        for(JButton button : buttons)
            UITheme.styleButton(button);
                
        supplier_buttons_panel.setBackground(UITheme.BACKGROUND);
        supplier_buttons_panel.setOpaque(false);
        UITheme.stylePanel(supplier_buttons_panel);
        supplier_buttons_panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        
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
        supplier_buttons_panel.removeAll();
        supplier_buttons_panel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));
        supplier_buttons_panel.add(supplier_add_button);
        supplier_buttons_panel.add(supplier_show_all_button);
        supplier_buttons_panel.add(supplier_search_button);
        supplier_buttons_panel.add(supplier_update_button);
        supplier_buttons_panel.add(supplier_delete_button);
        supplier_buttons_panel.add(supplier_clear_button);

        g.gridx = 0;
        g.gridy = 4;
        g.gridwidth = 4;
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(15, 8, 0, 8);
        card.add(supplier_buttons_panel, g);

        // ===== الجدول =====
        jScrollPane1.setPreferredSize(null);
        jScrollPane1.setBorder(BorderFactory.createLineBorder(UITheme.LIGHT_BEIGE, 2, true));
        String[] heads = {"ID", "Name", "Phone", "Email", "City", "Street", "Tax No."};
        for (int i = 0; i < heads.length; i++)
            supplier_show_table.getColumnModel().getColumn(i).setHeaderValue(heads[i]);
        supplier_show_table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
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

        supplier_id_label = new javax.swing.JLabel();
        supplier_name_label = new javax.swing.JLabel();
        supplier_phone_label = new javax.swing.JLabel();
        supplier_email_address_label = new javax.swing.JLabel();
        supplier_city_label = new javax.swing.JLabel();
        supplier_street_label = new javax.swing.JLabel();
        supplier_tax_number_label = new javax.swing.JLabel();
        supplier_id_textfield = new javax.swing.JTextField();
        supplier_name_textfield = new javax.swing.JTextField();
        supplier_phone_textfield = new javax.swing.JTextField();
        supplier_email_address_textfield = new javax.swing.JTextField();
        supplier_city_textfield = new javax.swing.JTextField();
        supplier_street_textfield = new javax.swing.JTextField();
        supplier_tax_number_textfield = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        supplier_show_table = new javax.swing.JTable();
        supplier_buttons_panel = new javax.swing.JPanel();
        supplier_add_button = new javax.swing.JButton();
        supplier_show_all_button = new javax.swing.JButton();
        supplier_search_button = new javax.swing.JButton();
        supplier_update_button = new javax.swing.JButton();
        supplier_delete_button = new javax.swing.JButton();
        supplier_clear_button = new javax.swing.JButton();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        setPreferredSize(new java.awt.Dimension(700, 500));

        supplier_id_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplier_id_label.setText("Supplier ID");

        supplier_name_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplier_name_label.setText("Supplier Name");

        supplier_phone_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplier_phone_label.setText("Supplier Phone");

        supplier_email_address_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplier_email_address_label.setText("Supplier Email Address");

        supplier_city_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplier_city_label.setText("Supplier City");

        supplier_street_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplier_street_label.setText("Supplier Street");

        supplier_tax_number_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplier_tax_number_label.setText("Supplier Tax Number");

        supplier_id_textfield.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        supplier_name_textfield.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        supplier_phone_textfield.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        supplier_email_address_textfield.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        supplier_city_textfield.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        supplier_street_textfield.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        supplier_tax_number_textfield.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        jScrollPane1.setPreferredSize(new java.awt.Dimension(800, 400));

        supplier_show_table.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        supplier_show_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Supplier ID", "Supplier Name", "Supplier Phone", "Supplier Email Address", "Supplier City", "Supplier Street", "Supplier Tax Number"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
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
        supplier_show_table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        supplier_show_table.setFillsViewportHeight(true);
        supplier_show_table.setPreferredSize(null);
        supplier_show_table.setShowGrid(false);
        supplier_show_table.setShowVerticalLines(true);
        supplier_show_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                supplier_show_tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(supplier_show_table);

        supplier_add_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplier_add_button.setText("add");
        supplier_add_button.addActionListener(this::supplier_add_buttonActionPerformed);

        supplier_show_all_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplier_show_all_button.setText("show all");
        supplier_show_all_button.addActionListener(this::supplier_show_all_buttonActionPerformed);

        supplier_search_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplier_search_button.setText("search");
        supplier_search_button.addActionListener(this::supplier_search_buttonActionPerformed);

        supplier_update_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplier_update_button.setText("update");
        supplier_update_button.addActionListener(this::supplier_update_buttonActionPerformed);

        supplier_delete_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplier_delete_button.setText("delete");
        supplier_delete_button.addActionListener(this::supplier_delete_buttonActionPerformed);

        supplier_clear_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplier_clear_button.setText("clear");
        supplier_clear_button.addActionListener(this::supplier_clear_buttonActionPerformed);

        javax.swing.GroupLayout supplier_buttons_panelLayout = new javax.swing.GroupLayout(supplier_buttons_panel);
        supplier_buttons_panel.setLayout(supplier_buttons_panelLayout);
        supplier_buttons_panelLayout.setHorizontalGroup(
            supplier_buttons_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(supplier_buttons_panelLayout.createSequentialGroup()
                .addComponent(supplier_add_button, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(supplier_show_all_button, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(supplier_search_button, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(supplier_update_button, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(supplier_delete_button, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(supplier_clear_button)
                .addContainerGap())
        );
        supplier_buttons_panelLayout.setVerticalGroup(
            supplier_buttons_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(supplier_buttons_panelLayout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(supplier_buttons_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(supplier_add_button)
                    .addComponent(supplier_show_all_button)
                    .addComponent(supplier_search_button)
                    .addComponent(supplier_update_button)
                    .addComponent(supplier_delete_button)
                    .addComponent(supplier_clear_button))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(supplier_id_label)
                    .addComponent(supplier_name_label)
                    .addComponent(supplier_phone_label)
                    .addComponent(supplier_street_label)
                    .addComponent(supplier_city_label)
                    .addComponent(supplier_tax_number_label)
                    .addComponent(supplier_email_address_label))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(supplier_email_address_textfield)
                        .addComponent(supplier_name_textfield)
                        .addComponent(supplier_phone_textfield)
                        .addComponent(supplier_city_textfield)
                        .addComponent(supplier_id_textfield)
                        .addComponent(supplier_street_textfield, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(supplier_tax_number_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(99, 99, 99)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 445, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addComponent(supplier_buttons_panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(supplier_id_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(supplier_id_label)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(supplier_name_label)
                            .addComponent(supplier_name_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(supplier_phone_label)
                            .addComponent(supplier_phone_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(supplier_email_address_label)
                            .addComponent(supplier_email_address_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(supplier_city_label)
                            .addComponent(supplier_city_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(supplier_street_label)
                            .addComponent(supplier_street_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(supplier_tax_number_label)
                            .addComponent(supplier_tax_number_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(supplier_buttons_panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        supplier_id_label.getAccessibleContext().setAccessibleName("");
    }// </editor-fold>//GEN-END:initComponents

    private void supplier_add_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_supplier_add_buttonActionPerformed
        // TODO add your handling code here:
    
    String name, phone, email, city, street, taxNumber;
    
    name = supplier_name_textfield.getText().trim();
    phone = supplier_phone_textfield.getText().trim();
    email = supplier_email_address_textfield.getText().trim();
    city = supplier_city_textfield.getText().trim();
    street = supplier_street_textfield.getText().trim();
    taxNumber = supplier_tax_number_textfield.getText().trim();
    
    if(name.isEmpty() && phone.isEmpty() && email.isEmpty() && city.isEmpty() && street.isEmpty() && taxNumber.isEmpty()){
        
        JOptionPane.showMessageDialog(this, "Fields are requiered");
        return;
        
    }
        
    try{
        
        SupplierClass s = new SupplierClass(name, phone, email, city, street, taxNumber);       
        SupplierDB sdb = new SupplierDB();
        sdb.insertSupplier(s);
        JOptionPane.showMessageDialog(this, "Supplier add Successfully (ID is already serial generated)", "Success", JOptionPane.INFORMATION_MESSAGE);
        fillTable(sdb.getAllSuppliers());
        clearFields();
        
    }
    
    catch(IllegalArgumentException ex){
        
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Failure", JOptionPane.ERROR_MESSAGE);
    
    }
    
    catch(SQLException ex){

        if("23505".equals(ex.getSQLState())){

            String msg = ex.getMessage();

            if(msg.contains("uq_supplier_phone"))
                JOptionPane.showMessageDialog(this, "This phone number already belongs to another supplier", "Failure", JOptionPane.ERROR_MESSAGE);
            else if(msg.contains("tax_number"))   
                JOptionPane.showMessageDialog(this, "This tax number already exists", "Failure", JOptionPane.ERROR_MESSAGE);
            else
                JOptionPane.showMessageDialog(this, "This record already exists", "Failure", JOptionPane.ERROR_MESSAGE);

            return;
        }
        
        else if ("22001".equals(ex.getSQLState()))
                JOptionPane.showMessageDialog(this, "A value is too long", "Failure", JOptionPane.ERROR_MESSAGE);

        JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "DataBase Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    catch(Exception ex){
        
        JOptionPane.showMessageDialog(this, "Connection to DataBase Failed", "Connection Failure", JOptionPane.ERROR_MESSAGE);
        clearFields();
        return;
        
    }
    
    }//GEN-LAST:event_supplier_add_buttonActionPerformed

    private void supplier_show_all_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_supplier_show_all_buttonActionPerformed
        // TODO add your handling code here:
                
        try{
           
          List<SupplierClass> list = new SupplierDB().getAllSuppliers();
          
          fillTable(list);
        
        }
        
        catch(SQLException ex){
        
            JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "DataBase Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
            DefaultTableModel table = (DefaultTableModel) supplier_show_table.getModel();
            table.setRowCount(0);            
            return;
        
        }
        
        catch(Exception ex){
        
            JOptionPane.showMessageDialog(this, "Connection to DataBase Failed", "Connection Failure", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
            DefaultTableModel table = (DefaultTableModel) supplier_show_table.getModel();
            table.setRowCount(0);
            return;
        
        }
        
    }//GEN-LAST:event_supplier_show_all_buttonActionPerformed

    private void supplier_search_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_supplier_search_buttonActionPerformed
        // TODO add your handling code here:
        
        int id;
        String name, phone, email, city, street, taxNumber;
        
        name = supplier_name_textfield.getText().trim();
        phone = supplier_phone_textfield.getText().trim();
        email = supplier_email_address_textfield.getText().trim();
        city = supplier_city_textfield.getText().trim();
        street = supplier_street_textfield.getText().trim();
        taxNumber = supplier_tax_number_textfield.getText().trim();
        
        try{ 
            
            id = (supplier_id_textfield.getText().trim().isEmpty()) ? 0 : Integer.parseInt(supplier_id_textfield.getText().trim());

            if(id == 0 && name.isEmpty() && phone.isEmpty() && email.isEmpty() && city.isEmpty() && street.isEmpty() && taxNumber.isEmpty()){

                JOptionPane.showMessageDialog(this, "Enter at least one field to search", "Error", JOptionPane.ERROR_MESSAGE);
                return;

            }

            if(!name.isEmpty() && !name.matches("[\\p{L}\\d _.'&-]+"))
                throw new IllegalArgumentException("Supplier Name must not contain digits or symbols");

            if(!phone.isEmpty() && !phone.matches("\\d{9,10}"))
                throw new IllegalArgumentException("Supplier Phone must be 9-10 digits");

            if(!email.isEmpty() && !email.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$"))
                throw new IllegalArgumentException("Invalid Email Address");

            if(!city.isEmpty() && !city.matches("[\\p{L} .'-]+"))
                throw new IllegalArgumentException("Supplier City must not contain digits or symbols");

            if(!street.isEmpty() && !street.matches("[\\p{L}\\d _.,'/-]+"))
                throw new IllegalArgumentException("Supplier street must not contain digits or symbols");

            if(!taxNumber.isEmpty() && !taxNumber.matches("\\d{9,10}"))
                throw new IllegalArgumentException("Supplier Tax Number must be 9-10 digits");

            SupplierClass s = new SupplierClass(0, name, phone, email, city, street, taxNumber);

            SupplierDB sdb = new SupplierDB();
            List<SupplierClass> list = sdb.searchSuppliers(s);

            if(list.isEmpty())
                JOptionPane.showMessageDialog(this, "Searched records are not found");

            else{

                fillTable(list);

            }
                    
        }
        
        catch(NumberFormatException ex){
            
            JOptionPane.showMessageDialog(this, "Supplier ID must contain only numbers", "Failure", JOptionPane.ERROR_MESSAGE);
            DefaultTableModel table = (DefaultTableModel) supplier_show_table.getModel();
            table.setRowCount(0);
            return;
            
        }
        
        catch(IllegalArgumentException ex){
            
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Failure", JOptionPane.ERROR_MESSAGE);
            DefaultTableModel table = (DefaultTableModel) supplier_show_table.getModel();
            table.setRowCount(0);
            return;
            
        }
        
        catch(SQLException ex){
        
            JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "DataBase Error", JOptionPane.ERROR_MESSAGE);            
            DefaultTableModel table = (DefaultTableModel) supplier_show_table.getModel();
            table.setRowCount(0);
            return;
        
        }
        
        catch(Exception ex){
            
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            DefaultTableModel table = (DefaultTableModel) supplier_show_table.getModel();
            table.setRowCount(0);
            return;
            
        }
        
    }//GEN-LAST:event_supplier_search_buttonActionPerformed

    private void supplier_update_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_supplier_update_buttonActionPerformed
        // TODO add your handling code here:
                
        String idText = supplier_id_textfield.getText().trim();
        if(idText.isEmpty() || idText.equals("0")){
            
            JOptionPane.showMessageDialog(this, "Select a record to update");
            return;
        
        }
        
        String name, phone, email, city, street, taxNumber;
        
        try{ 

            name = supplier_name_textfield.getText().trim();
            phone = supplier_phone_textfield.getText().trim();
            email = supplier_email_address_textfield.getText().trim();
            city = supplier_city_textfield.getText().trim();
            street = supplier_street_textfield.getText().trim();
            taxNumber = supplier_tax_number_textfield.getText().trim();
            
            if(name.equals(oldname) && phone.equals(oldphone) && email.equals(oldemail) && city.equals(oldcity)
               && street.equals(oldstreet) && taxNumber.equals(oldtaxnumber)){
                
                JOptionPane.showMessageDialog(this, "No changes to update");
                return;
            
            }
            
            SupplierClass s = new SupplierClass();
            
            s.setSupplierId(Integer.parseInt(supplier_id_textfield.getText().trim()));
            s.setSupplierName(name);
            s.setSupplierPhone(phone);
            s.setSupplierEmailAddress(email);
            s.setSupplierCity(city);
            s.setSupplierStreet(street);
            s.setSupplierTaxNumber(taxNumber);
            
            SupplierDB sdb = new SupplierDB();
            int isfound = sdb.updateSupplier(s);
            if(isfound == 0){
                
                JOptionPane.showMessageDialog(this, "Supplier Not Found", "Failure", JOptionPane.ERROR_MESSAGE);
                return;
                
            }
            JOptionPane.showMessageDialog(this, "Record is updated successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
            
            List<SupplierClass> list = sdb.getAllSuppliers();
            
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

                if(msg.contains("uq_supplier_phone"))
                    JOptionPane.showMessageDialog(this, "This phone number already belongs to another supplier", "Failure", JOptionPane.ERROR_MESSAGE);
                else if(msg.contains("tax_number"))      
                    JOptionPane.showMessageDialog(this, "This tax number already exists", "Failure", JOptionPane.ERROR_MESSAGE);
                else
                    JOptionPane.showMessageDialog(this, "This record already exists", "Failure", JOptionPane.ERROR_MESSAGE);

                return;
            }
            
            else if ("22001".equals(ex.getSQLState()))
                JOptionPane.showMessageDialog(this, "A value is too long", "Failure", JOptionPane.ERROR_MESSAGE);
            

            JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "DataBase Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        catch(Exception ex){
            
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
            
        }
        
    }//GEN-LAST:event_supplier_update_buttonActionPerformed

    private void supplier_delete_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_supplier_delete_buttonActionPerformed
        // TODO add your handling code here:
        
        String idText = supplier_id_textfield.getText().trim();
        int id = idText.isEmpty() ? 0 : Integer.parseInt(idText);
        
        if(id == 0){
            
            JOptionPane.showMessageDialog(this, "Select a record to delete");
            return;
            
        }
        
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete the selected supplier?", "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if(choice != JOptionPane.YES_OPTION)
            return;
                
        try{
            
            SupplierDB sdb = new SupplierDB();
            int isfound = sdb.deleteSupplier(id);  
            clearFields();
            if(isfound == 0){
                
                JOptionPane.showMessageDialog(this, "Supplier Not Found", "Failure", JOptionPane.ERROR_MESSAGE);
                return;
                
            }
            clearFields();
            JOptionPane.showMessageDialog(this, "Selected record deleted successfully", "Success", JOptionPane.PLAIN_MESSAGE);
            fillTable(sdb.getAllSuppliers());
            
        }
        
        catch (SQLException ex) {
            
            if ("23503".equals(ex.getSQLState())) {
                
                JOptionPane.showMessageDialog(this,
                    "Cannot delete this supplier because it has related supplyments.\n"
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
        
    }//GEN-LAST:event_supplier_delete_buttonActionPerformed

    private void supplier_show_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_supplier_show_tableMouseClicked
        // TODO add your handling code here:

        int row = supplier_show_table.getSelectedRow();

        if(row < 0){

            return;

        }

        supplier_id_textfield.setText(supplier_show_table.getValueAt(row, 0).toString());
        supplier_id_textfield.setEditable(false);
        JTextField[] textfields = {supplier_name_textfield,  supplier_phone_textfield
            , supplier_email_address_textfield, supplier_city_textfield, supplier_street_textfield
            , supplier_tax_number_textfield};

        for(int i = 1; i <= textfields.length; i++){

            textfields[i-1].setText((supplier_show_table.getValueAt(row, i) == null) ? "" : (supplier_show_table.getValueAt(row, i).toString()));

        }

        setOldFields(supplier_name_textfield.getText(), supplier_phone_textfield.getText(), supplier_email_address_textfield.getText()
            , supplier_city_textfield.getText(), supplier_street_textfield.getText(), supplier_tax_number_textfield.getText());

    }//GEN-LAST:event_supplier_show_tableMouseClicked

    private void supplier_clear_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_supplier_clear_buttonActionPerformed
        // TODO add your handling code here:
        
        clearFields();
        
    }//GEN-LAST:event_supplier_clear_buttonActionPerformed

    public void clearFields(){
        
        supplier_id_textfield.setText("");
        supplier_id_textfield.setEditable(true);
        supplier_name_textfield.setText("");
        supplier_phone_textfield.setText("");
        supplier_email_address_textfield.setText("");
        supplier_city_textfield.setText("");
        supplier_street_textfield.setText("");
        supplier_tax_number_textfield.setText("");
        
    }
    
    public void setOldFields(String oldname, String oldphone, String oldemail, String oldcity
                           , String oldstreet, String oldtaxnumber){
        
        this.oldname = oldname;
        this.oldphone = oldphone;
        this.oldemail = oldemail;
        this.oldcity = oldcity;
        this.oldstreet = oldstreet;
        this.oldtaxnumber = oldtaxnumber;
        
    }
    
    private void fillTable(List<SupplierClass> list) {
        
        DefaultTableModel m = (DefaultTableModel) supplier_show_table.getModel();
        m.setRowCount(0);
        for (SupplierClass s : list)
            m.addRow(new Object[]{s.getSupplierId(), s.getSupplierName(), s.getSupplierPhone(),
                    s.getSupplierEmailAddress(), s.getSupplierCity(), s.getSupplierStreet(), s.getSupplierTaxNumber()});
    
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton supplier_add_button;
    private javax.swing.JPanel supplier_buttons_panel;
    private javax.swing.JLabel supplier_city_label;
    private javax.swing.JTextField supplier_city_textfield;
    private javax.swing.JButton supplier_clear_button;
    private javax.swing.JButton supplier_delete_button;
    private javax.swing.JLabel supplier_email_address_label;
    private javax.swing.JTextField supplier_email_address_textfield;
    private javax.swing.JLabel supplier_id_label;
    private javax.swing.JTextField supplier_id_textfield;
    private javax.swing.JLabel supplier_name_label;
    private javax.swing.JTextField supplier_name_textfield;
    private javax.swing.JLabel supplier_phone_label;
    private javax.swing.JTextField supplier_phone_textfield;
    private javax.swing.JButton supplier_search_button;
    private javax.swing.JButton supplier_show_all_button;
    private javax.swing.JTable supplier_show_table;
    private javax.swing.JLabel supplier_street_label;
    private javax.swing.JTextField supplier_street_textfield;
    private javax.swing.JLabel supplier_tax_number_label;
    private javax.swing.JTextField supplier_tax_number_textfield;
    private javax.swing.JButton supplier_update_button;
    // End of variables declaration//GEN-END:variables
}
