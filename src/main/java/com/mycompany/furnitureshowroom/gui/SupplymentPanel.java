/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.furnitureshowroom.gui;

/**
 *
 * @author Home
 */

import com.mycompany.furnitureshowroom.classes.SupplymentClass;
import com.mycompany.furnitureshowroom.db_access.SupplymentDB;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Date;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Objects;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.SwingUtilities;
import com.mycompany.furnitureshowroom.classes.FurnitureClass;
import com.mycompany.furnitureshowroom.classes.SupplierClass;
import com.mycompany.furnitureshowroom.classes.SizeandColorOptions;
import com.mycompany.furnitureshowroom.db_access.FurnitureDB;
import com.mycompany.furnitureshowroom.db_access.SupplierDB;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import com.mycompany.furnitureshowroom.classes.WarehouseClass;
import com.mycompany.furnitureshowroom.db_access.WarehouseDB;

public class SupplymentPanel extends javax.swing.JPanel {

    /**
     * Creates new form SupplymentPanel
     */
    
    private int oldsupplierid, oldfurnitureid, oldsuppliedquantity, oldwarehouseid;
    private LocalDate oldrequestdate, oldsupplydate;
    private String oldsuppliedcolor, oldsuppliedsize;
    private BigDecimal oldfurniturepurchaseprice;
    
    public SupplymentPanel() {
        
        initComponents();
        setUpCombos();
        buildCreativeLayout();
        setBorder(null);
        setPreferredSize(null);
        applyTheme();
        
        DefaultTableModel table = (DefaultTableModel) supplyment_show_table.getModel();
        table.setRowCount(0);
        
        String[] heads = {"ID", "Supplier", "Furniture", "Warehouse", "Requested", "Supplied", "Color", "Size", "Qty", "Price"};
        int[] widths = {45, 75, 85, 85, 100, 100, 90, 80, 50, 90};        
        for (int i = 0; i < widths.length; i++) {
            
            supplyment_show_table.getColumnModel().getColumn(i).setHeaderValue(heads[i]);
            supplyment_show_table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        
        }
        
        UITheme.styleTable(supplyment_show_table);
        
    }
    
    private void applyTheme(){
        
        UITheme.stylePanel(this);
        
        JLabel[] labels = {supplyment_id_label, supplier_id_label, furniture_id_label, warehouse_label
                , request_date_label, supply_date_label, supplied_color_label, supplied_size_label
                , supplied_quantity_label, furniture_purchase_price_label};
        
        for(JLabel label: labels)
            UITheme.styleLabel(label);
        
        JTextField[] fields = {supplyment_id_textfield, supplied_quantity_textfield
                , furniture_purchase_price_textfield};
        
        for(JTextField field: fields)
            UITheme.styleTextField(field);
        
        JComboBox[] combos = {supplier_combo, furniture_combo, supplied_color_combo, supplied_size_combo, warehouse_combo};
        for(JComboBox combo : combos)
            UITheme.styleComboBox(combo);
        
        JButton[] buttons = {supplyment_add_button, supplyment_show_all_button, supplyment_search_button
                , supplyment_update_button, supplyment_delete_button, supplyment_clear_button};
     
        for(JButton button : buttons)
            UITheme.styleButton(button);
                
        supplyment_buttons_panel.setBackground(UITheme.BACKGROUND);
        supplyment_buttons_panel.setOpaque(false);
        UITheme.stylePanel(supplyment_buttons_panel);
        supplyment_buttons_panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        
        jScrollPane1.setBackground(UITheme.BACKGROUND);
        jScrollPane1.getViewport().setBackground(UITheme.FIELD_BACKGROUND);
        jScrollPane1.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        jScrollPane1.setBorder(BorderFactory.createLineBorder(UITheme.LIGHT_BEIGE, 2, true));
        
        request_date_chooser.getDateEditor().getUiComponent().setBackground(UITheme.FIELD_BACKGROUND);
        request_date_chooser.getDateEditor().getUiComponent().setForeground(UITheme.TEXT_COLOR);
        request_date_chooser.getDateEditor().getUiComponent().setFont(UITheme.FIELD_FONT);
        
        supply_date_chooser.getDateEditor().getUiComponent().setBackground(UITheme.FIELD_BACKGROUND);
        supply_date_chooser.getDateEditor().getUiComponent().setForeground(UITheme.TEXT_COLOR);
        supply_date_chooser.getDateEditor().getUiComponent().setFont(UITheme.FIELD_FONT);
        
        request_date_chooser.setBorder(BorderFactory.createLineBorder(UITheme.ACTIVE_BROWN));
        supply_date_chooser.setBorder(BorderFactory.createLineBorder(UITheme.ACTIVE_BROWN));
    
    }
    
    private void buildCreativeLayout() {

        removeAll();
        setLayout(new BorderLayout(0, 15));

        GridBagLayout gl = new GridBagLayout();
        gl.columnWidths = new int[]{230, 230, 230, 230, 230};  
        JPanel card = new JPanel(gl);
        UITheme.styleCard(card);

        JLabel[] labels = {supplyment_id_label, supplier_id_label, furniture_id_label, warehouse_label,
            request_date_label, supply_date_label, supplied_color_label,
            supplied_size_label, supplied_quantity_label, furniture_purchase_price_label};

        java.awt.Component[] fields = {supplyment_id_textfield, supplier_combo,
            furniture_combo, warehouse_combo, request_date_chooser, supply_date_chooser,
            supplied_color_combo, supplied_size_combo,
            supplied_quantity_textfield, furniture_purchase_price_textfield};

        for (java.awt.Component f : fields)
            ((javax.swing.JComponent) f).setPreferredSize(new java.awt.Dimension(0, 38));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new java.awt.Insets(6, 8, 6, 8);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.anchor = GridBagConstraints.WEST;
        g.weightx = 1;
        for (int i = 0; i < labels.length; i++) {
            int row = i / 5;
            g.gridx = i % 5;
            g.gridwidth = 1;
            g.gridy = row * 2;
            card.add(labels[i], g);
            g.gridy = row * 2 + 1;
            card.add(fields[i], g);
            
        }
        
        
        supplyment_buttons_panel.removeAll();
        supplyment_buttons_panel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 0));
        supplyment_buttons_panel.setOpaque(false);
        supplyment_buttons_panel.add(supplyment_add_button);
        supplyment_buttons_panel.add(supplyment_show_all_button);
        supplyment_buttons_panel.add(supplyment_search_button);
        supplyment_buttons_panel.add(supplyment_update_button);
        supplyment_buttons_panel.add(supplyment_delete_button);
        supplyment_buttons_panel.add(supplyment_clear_button);

        g.gridx = 0;
        g.gridy = 4;
        g.gridwidth = 5;
        g.insets = new java.awt.Insets(15, 8, 0, 8);
        card.add(supplyment_buttons_panel, g);

        jScrollPane1.setPreferredSize(null);
        add(card, BorderLayout.NORTH);
        add(jScrollPane1, BorderLayout.CENTER);

        revalidate();
        repaint();
    }
    
        private void setUpCombos(){

        supplied_color_combo.setModel(new DefaultComboBoxModel<>(SizeandColorOptions.Colors));
        supplied_size_combo.setModel(new DefaultComboBoxModel<>(new String[0]));
        supplied_color_combo.setSelectedIndex(-1);

        furniture_combo.addActionListener(e -> {

            FurnitureClass f = (FurnitureClass) furniture_combo.getSelectedItem();
            supplied_size_combo.setModel(new DefaultComboBoxModel<>(
                f == null ? new String[0] : SizeandColorOptions.sizesFor(f.getFurnitureCategory())));
            supplied_size_combo.setSelectedIndex(-1);

        });

        refreshCombos();

    }
    
    public void refreshCombos(){

        try{

            furniture_combo.setModel(new DefaultComboBoxModel<>(
                new FurnitureDB().getAllFurniture().toArray(new FurnitureClass[0])));
            supplier_combo.setModel(new DefaultComboBoxModel<>(
                new SupplierDB().getAllSuppliers().toArray(new SupplierClass[0])));
            warehouse_combo.setModel(new DefaultComboBoxModel<>(new WarehouseDB().getAllWarehouses().toArray(new WarehouseClass[0])));
            warehouse_combo.setSelectedIndex(-1);

            furniture_combo.setSelectedIndex(-1);
            supplier_combo.setSelectedIndex(-1);

        }

        catch(Exception ex){

            JOptionPane.showMessageDialog(this, "Connection to DataBase failed", "Error", JOptionPane.ERROR_MESSAGE);

        }

    }
    
    @Override
    public void addNotify(){

        super.addNotify();
        refreshCombos();

    }
    
    private int selectedFurnitureId(){
        
        FurnitureClass f = (FurnitureClass) furniture_combo.getSelectedItem();
        if(f == null)
            throw new IllegalArgumentException("Furniture is required");
        
        return f.getFurnitureId();
        
    }
    
    private String selectedCombo(JComboBox<String> combo, String name){
        
        String v = (String) combo.getSelectedItem();
        if(v == null)
            throw new IllegalArgumentException(name + " is required");
        
        return v;
        
    }
    
    private void selectFurnitureById(int id){
        
        for(int i = 0; i < furniture_combo.getItemCount(); i++)
            if(furniture_combo.getItemAt(i).getFurnitureId() == id){
                
                furniture_combo.setSelectedIndex(i);
                return;
                
            }
        
    }
    
    private int selectedSupplierId(){

        SupplierClass s = (SupplierClass) supplier_combo.getSelectedItem();
        if(s == null)
            throw new IllegalArgumentException("Supplier is required");

        return s.getSupplierId();

    }   

    private void selectSupplierById(int id){

        for(int i = 0; i < supplier_combo.getItemCount(); i++)
            if(supplier_combo.getItemAt(i).getSupplierId() == id){

                supplier_combo.setSelectedIndex(i);
                return;

            }

    }
    
    private int selectedWarehouseId(){
    WarehouseClass w = (WarehouseClass) warehouse_combo.getSelectedItem();
    if(w == null)
        throw new IllegalArgumentException("Warehouse is required");
    return w.getWarehouseId();
}

    private void selectWarehouseById(int id){
        
        for(int i = 0; i < warehouse_combo.getItemCount(); i++)
            if(warehouse_combo.getItemAt(i).getWarehouseId() == id){
                warehouse_combo.setSelectedIndex(i);
                return;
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

        supplyment_id_label = new javax.swing.JLabel();
        supplier_id_label = new javax.swing.JLabel();
        supplyment_id_textfield = new javax.swing.JTextField();
        furniture_id_label = new javax.swing.JLabel();
        request_date_label = new javax.swing.JLabel();
        supply_date_label = new javax.swing.JLabel();
        supplied_color_label = new javax.swing.JLabel();
        supplied_size_label = new javax.swing.JLabel();
        supplied_quantity_label = new javax.swing.JLabel();
        furniture_purchase_price_label = new javax.swing.JLabel();
        supplied_quantity_textfield = new javax.swing.JTextField();
        furniture_purchase_price_textfield = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        supplyment_show_table = new javax.swing.JTable();
        supply_date_chooser = new com.toedter.calendar.JDateChooser();
        request_date_chooser = new com.toedter.calendar.JDateChooser();
        supplyment_buttons_panel = new javax.swing.JPanel();
        supplyment_add_button = new javax.swing.JButton();
        supplyment_show_all_button = new javax.swing.JButton();
        supplyment_search_button = new javax.swing.JButton();
        supplyment_update_button = new javax.swing.JButton();
        supplyment_delete_button = new javax.swing.JButton();
        supplyment_clear_button = new javax.swing.JButton();
        supplied_color_combo = new javax.swing.JComboBox<>();
        supplied_size_combo = new javax.swing.JComboBox<>();
        furniture_combo = new javax.swing.JComboBox<>();
        supplier_combo = new javax.swing.JComboBox<>();
        warehouse_label = new javax.swing.JLabel();
        warehouse_combo = new javax.swing.JComboBox<>();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        supplyment_id_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplyment_id_label.setText("Supplyment ID");

        supplier_id_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplier_id_label.setText("Supplier ");

        supplyment_id_textfield.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N

        furniture_id_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        furniture_id_label.setText("Furniture ");

        request_date_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        request_date_label.setText("Request Date");

        supply_date_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supply_date_label.setText("Supply Date");

        supplied_color_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplied_color_label.setText("Supplied Color");

        supplied_size_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplied_size_label.setText("Supplied Size");

        supplied_quantity_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplied_quantity_label.setText("Supplied Quantity");

        furniture_purchase_price_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        furniture_purchase_price_label.setText("Furniture Price");

        supplied_quantity_textfield.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N

        furniture_purchase_price_textfield.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        jScrollPane1.setAutoscrolls(true);
        jScrollPane1.setFocusCycleRoot(true);

        supplyment_show_table.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        supplyment_show_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Supplier", "Furniture", "Warehouse", "Request Date", "Supply Date", "Supplied Color", "Supplied Size", "Qty", "Furniture Price"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        supplyment_show_table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        supplyment_show_table.setFillsViewportHeight(true);
        supplyment_show_table.setShowVerticalLines(true);
        supplyment_show_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                supplyment_show_tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(supplyment_show_table);

        supplyment_add_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplyment_add_button.setText("add");
        supplyment_add_button.addActionListener(this::supplyment_add_buttonActionPerformed);

        supplyment_show_all_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplyment_show_all_button.setText("show all");
        supplyment_show_all_button.addActionListener(this::supplyment_show_all_buttonActionPerformed);

        supplyment_search_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplyment_search_button.setText("search");
        supplyment_search_button.addActionListener(this::supplyment_search_buttonActionPerformed);

        supplyment_update_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplyment_update_button.setText("update");
        supplyment_update_button.addActionListener(this::supplyment_update_buttonActionPerformed);

        supplyment_delete_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplyment_delete_button.setText("delete");
        supplyment_delete_button.addActionListener(this::supplyment_delete_buttonActionPerformed);

        supplyment_clear_button.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        supplyment_clear_button.setText("clear");
        supplyment_clear_button.addActionListener(this::supplyment_clear_buttonActionPerformed);

        javax.swing.GroupLayout supplyment_buttons_panelLayout = new javax.swing.GroupLayout(supplyment_buttons_panel);
        supplyment_buttons_panel.setLayout(supplyment_buttons_panelLayout);
        supplyment_buttons_panelLayout.setHorizontalGroup(
            supplyment_buttons_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(supplyment_buttons_panelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(supplyment_add_button)
                .addGap(18, 18, 18)
                .addComponent(supplyment_show_all_button)
                .addGap(18, 18, 18)
                .addComponent(supplyment_search_button)
                .addGap(18, 18, 18)
                .addComponent(supplyment_update_button)
                .addGap(18, 18, 18)
                .addComponent(supplyment_delete_button)
                .addGap(18, 18, 18)
                .addComponent(supplyment_clear_button)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        supplyment_buttons_panelLayout.setVerticalGroup(
            supplyment_buttons_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, supplyment_buttons_panelLayout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addGroup(supplyment_buttons_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(supplyment_buttons_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(supplyment_show_all_button)
                        .addComponent(supplyment_search_button)
                        .addComponent(supplyment_update_button)
                        .addComponent(supplyment_delete_button)
                        .addComponent(supplyment_clear_button))
                    .addComponent(supplyment_add_button))
                .addGap(15, 15, 15))
        );

        warehouse_label.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        warehouse_label.setText("Warehouse");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(warehouse_label)
                    .addComponent(supplyment_id_label)
                    .addComponent(supplier_id_label)
                    .addComponent(furniture_id_label)
                    .addComponent(supplied_size_label)
                    .addComponent(supplied_quantity_label)
                    .addComponent(supplied_color_label)
                    .addComponent(request_date_label)
                    .addComponent(supply_date_label, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(furniture_purchase_price_label, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(supplyment_id_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(supply_date_chooser, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(furniture_purchase_price_textfield))
                                .addComponent(request_date_chooser, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(supplied_color_combo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(supplied_size_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(furniture_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(supplier_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 700, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(supplied_quantity_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(supplyment_buttons_panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(warehouse_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(1058, 1058, 1058))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(88, 88, 88)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(supplyment_id_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(supplyment_id_label))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(supplier_id_label)
                            .addComponent(supplier_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(furniture_id_label)
                            .addComponent(furniture_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(request_date_label, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(request_date_chooser, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(supply_date_label)
                            .addComponent(supply_date_chooser, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(supplied_color_label)
                            .addComponent(supplied_color_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(supplied_size_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(supplied_size_label))))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(supplied_quantity_label)
                    .addComponent(supplied_quantity_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(furniture_purchase_price_label)
                    .addComponent(furniture_purchase_price_textfield, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(warehouse_label)
                    .addComponent(warehouse_combo, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(11, 11, 11)
                .addComponent(supplyment_buttons_panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void supplyment_search_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_supplyment_search_buttonActionPerformed
        // TODO add your handling code here:
        
    try {

        FurnitureClass f = (FurnitureClass) furniture_combo.getSelectedItem();
        SupplierClass s = (SupplierClass) supplier_combo.getSelectedItem();
        WarehouseClass w = (WarehouseClass) warehouse_combo.getSelectedItem();

        int supplyment_id = parseIntField(supplyment_id_textfield, "Supplyment ID");
        int supplier_id = s == null ? 0 : s.getSupplierId();
        int furniture_id = f == null ? 0 : f.getFurnitureId();
        int warehouse_id = w == null ? 0 : w.getWarehouseId();
        int supplied_quantity = parseIntField(supplied_quantity_textfield, "Quantity");
        BigDecimal price = parsePriceField();
        LocalDate request_date = toLocalDate(request_date_chooser.getDate());
        LocalDate supply_date = toLocalDate(supply_date_chooser.getDate());
        String color = supplied_color_combo.getSelectedItem() == null ? "" : (String) supplied_color_combo.getSelectedItem();
        String size  = supplied_size_combo.getSelectedItem()  == null ? "" : (String) supplied_size_combo.getSelectedItem();
       
        if (supplyment_id == 0 && supplier_id == 0 && furniture_id == 0 && request_date == null && supply_date == null
                && color.isEmpty() && size.isEmpty() && supplied_quantity == 0 && price == null && warehouse_id == 0) {
            JOptionPane.showMessageDialog(this, "Enter at least one field to search", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (supplyment_id < 0 || supplier_id < 0 || furniture_id < 0 || supplied_quantity < 0)
            throw new IllegalArgumentException("IDs and Quantity must not be negative");
        if (request_date != null && request_date.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Request Date cannot be in the future");
        if (supply_date != null && request_date != null && supply_date.isBefore(request_date))
            throw new IllegalArgumentException("Supply Date cannot be before request date");
        if (!color.isEmpty() && !color.matches("[\\p{L} ]+"))
            throw new IllegalArgumentException("Supplied Color must contain letters only");
        if (f != null && !size.isEmpty() && !SizeandColorOptions.isValidSize(f.getFurnitureCategory(), size))
            throw new IllegalArgumentException("Size is not valid for this category");
        if (price != null && price.signum() < 0)
            throw new IllegalArgumentException("Furniture Purchase Price must not be negative");
        
        SupplymentClass sup = new SupplymentClass(supplyment_id, supplier_id, furniture_id, warehouse_id, request_date, supply_date,
        color, size, supplied_quantity, price);
        List<SupplymentClass> list = new SupplymentDB().searchSupplyments(sup);

        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Searched records are not found");
            ((DefaultTableModel) supplyment_show_table.getModel()).setRowCount(0);
        } else {
            fillTable(list);
        }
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
        
    }//GEN-LAST:event_supplyment_search_buttonActionPerformed

    private void supplyment_update_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_supplyment_update_buttonActionPerformed
        // TODO add your handling code here:
        
    String idText = supplyment_id_textfield.getText().trim();
    if (idText.isEmpty() || idText.equals("0")) {
        JOptionPane.showMessageDialog(this, "Select a record to update");
        return;
    }
    try {
        
        FurnitureClass f = (FurnitureClass) furniture_combo.getSelectedItem();
        SupplierClass sup = (SupplierClass) supplier_combo.getSelectedItem();
        WarehouseClass w = (WarehouseClass) warehouse_combo.getSelectedItem();

        int supplier_id = sup == null ? 0 : sup.getSupplierId();
        int furniture_id = f == null ? 0 : f.getFurnitureId();
        int warehouse_id = w == null ? 0 : w.getWarehouseId();
        int quantity = parseIntField(supplied_quantity_textfield, "Quantity");
        BigDecimal price = parsePriceField();
        LocalDate request_date = toLocalDate(request_date_chooser.getDate());
        LocalDate supply_date = toLocalDate(supply_date_chooser.getDate());
        String color = (String) supplied_color_combo.getSelectedItem() == null ? "" : (String) supplied_color_combo.getSelectedItem(); 
        String size = (String) supplied_size_combo.getSelectedItem() == null ? "" : (String) supplied_size_combo.getSelectedItem();        
        
        SupplymentClass s = new SupplymentClass();
        s.setSupplymentId(Integer.parseInt(idText));
        s.setSupplierId(supplier_id);
        s.setFurnitureId(furniture_id);
        s.setWarehouseId(warehouse_id);
        s.setRequestDate(request_date);
        s.setSupplyDate(supply_date);
        s.setSuppliedColor(color);
        s.setSuppliedSize(size);
        s.setSuppliedQuantity(quantity);
        s.setFurniturePurchasePrice(price);

        boolean samePrice = (price == null && oldfurniturepurchaseprice == null)
                || (price != null && oldfurniturepurchaseprice != null && price.compareTo(oldfurniturepurchaseprice) == 0);

        if (supplier_id == oldsupplierid && furniture_id == oldfurnitureid
                && Objects.equals(request_date, oldrequestdate) && Objects.equals(supply_date, oldsupplydate)
                && Objects.equals(color, oldsuppliedcolor) && Objects.equals(size, oldsuppliedsize)
                && quantity == oldsuppliedquantity && samePrice && warehouse_id == oldwarehouseid) {
            JOptionPane.showMessageDialog(this, "No changes to update");
            return;
        }

        SupplymentDB sdb = new SupplymentDB();
        if (sdb.updateSupplyment(s) == 0) {
            JOptionPane.showMessageDialog(this, "Supplyment Not Found", "Failure", JOptionPane.ERROR_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this, "Record is updated successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
        fillTable(sdb.getAllSupplyments());
        clearFields();
    }
    catch (IllegalArgumentException ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Failure", JOptionPane.ERROR_MESSAGE);
    }
    catch (SQLException ex) {
        if ("23503".equals(ex.getSQLState()))
            JOptionPane.showMessageDialog(this, "Supplier ID or Furniture ID does not exist", "Failure", JOptionPane.ERROR_MESSAGE);
        
        else if ("22001".equals(ex.getSQLState()))
                JOptionPane.showMessageDialog(this, "A value is too long", "Failure", JOptionPane.ERROR_MESSAGE);
            
        else
            JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "DataBase Error", JOptionPane.ERROR_MESSAGE);
    }
    catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Connection to DataBase Failed", "Connection Failure", JOptionPane.ERROR_MESSAGE);
    }

        
    }//GEN-LAST:event_supplyment_update_buttonActionPerformed

    private void supplyment_delete_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_supplyment_delete_buttonActionPerformed
        // TODO add your handling code here:
    String idText = supplyment_id_textfield.getText().trim();
    int id = idText.isEmpty() ? 0 : Integer.parseInt(idText);

    if (id == 0) {
        JOptionPane.showMessageDialog(this, "Select a record to delete");
        return;
    }
    int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete the selected supplyment?",
            "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
    if (choice != JOptionPane.YES_OPTION) return;

    try {
        SupplymentDB sdb = new SupplymentDB();
        if (sdb.deleteSupplyment(id) == 0) {
            JOptionPane.showMessageDialog(this, "Supplyment Not Found", "Failure", JOptionPane.ERROR_MESSAGE);
            return;
        }
        clearFields();
        JOptionPane.showMessageDialog(this, "Selected record deleted successfully", "Success", JOptionPane.PLAIN_MESSAGE);
        fillTable(sdb.getAllSupplyments());
    }
    catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        ex.printStackTrace();
    }
    catch (Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

        
    }//GEN-LAST:event_supplyment_delete_buttonActionPerformed

    private void supplyment_show_all_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_supplyment_show_all_buttonActionPerformed
        // TODO add your handling code here:
        
        try{
           
          List<SupplymentClass> list = new SupplymentDB().getAllSupplyments();
          
          fillTable(list);
        
        }
        
        catch(SQLException ex){
        
            JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "DataBase Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
            DefaultTableModel table = (DefaultTableModel) supplyment_show_table.getModel();
            table.setRowCount(0);            
            return;
        
        }
        
        catch(Exception ex){
        
            JOptionPane.showMessageDialog(this, "Connection to DataBase Failed", "Connection Failure", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
            DefaultTableModel table = (DefaultTableModel) supplyment_show_table.getModel();
            table.setRowCount(0);
            return;
        
        }
        
        
    }//GEN-LAST:event_supplyment_show_all_buttonActionPerformed

    private void supplyment_show_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_supplyment_show_tableMouseClicked
        // TODO add your handling code here:
    int row = supplyment_show_table.getSelectedRow();
    if (row < 0)
        return;

    supplyment_id_textfield.setText(cellText(row, 0));
    supplyment_id_textfield.setEditable(false);
    selectSupplierById(Integer.parseInt(cellText(row, 1)));
    selectFurnitureById(Integer.parseInt(cellText(row, 2)));
    selectWarehouseById(Integer.parseInt(cellText(row, 3)));
    supplied_color_combo.setSelectedItem(cellText(row, 6));
    supplied_size_combo.setSelectedItem(cellText(row, 7));
    supplied_quantity_textfield.setText(cellText(row, 8));
    furniture_purchase_price_textfield.setText(cellText(row, 9));

    String rd = cellText(row, 4), sd = cellText(row, 5);
    LocalDate request_date = rd.isEmpty() ? null : LocalDate.parse(rd);
    LocalDate supply_date = sd.isEmpty() ? null : LocalDate.parse(sd);
    request_date_chooser.setDate(request_date == null ? null : java.sql.Date.valueOf(request_date));
    supply_date_chooser.setDate(supply_date == null ? null : java.sql.Date.valueOf(supply_date));

    FurnitureClass f = (FurnitureClass) furniture_combo.getSelectedItem();
    SupplierClass s = (SupplierClass) supplier_combo.getSelectedItem();
    WarehouseClass w = (WarehouseClass) warehouse_combo.getSelectedItem();

    setOldFields(s == null ? 0 : s.getSupplierId(),
        f == null ? 0 : f.getFurnitureId(),
        w == null ? 0 : w.getWarehouseId(),
        request_date, supply_date,
        (String) supplied_color_combo.getSelectedItem(), (String) supplied_size_combo.getSelectedItem(),
        parseIntField(supplied_quantity_textfield, "Quantity"),
        parsePriceField());
    
    }//GEN-LAST:event_supplyment_show_tableMouseClicked

    private void supplyment_add_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_supplyment_add_buttonActionPerformed
        // TODO add your handling code here:

    try {
        int supplier_id = selectedSupplierId();
        int furniture_id = selectedFurnitureId();
        int warehouse_id = selectedWarehouseId();
        int quantity = parseIntField(supplied_quantity_textfield, "Quantity");
        BigDecimal price = parsePriceField();
        LocalDate request_date = toLocalDate(request_date_chooser.getDate());
        LocalDate supply_date = toLocalDate(supply_date_chooser.getDate());
        String color = selectedCombo(supplied_color_combo, "Color");
        String size = selectedCombo(supplied_size_combo, "Size");

        SupplymentClass s = new SupplymentClass(supplier_id, furniture_id, warehouse_id, request_date, supply_date,
        color, size, quantity, price);

        SupplymentDB sdb = new SupplymentDB();
        sdb.insertSupplyment(s);
        JOptionPane.showMessageDialog(this, "Supplyment added successfully (ID is generated automatically)", "Success", JOptionPane.INFORMATION_MESSAGE);
        fillTable(sdb.getAllSupplyments());
        clearFields();
    }
    catch (IllegalArgumentException ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Failure", JOptionPane.ERROR_MESSAGE);
    }
    catch (SQLException ex) {
        if ("23503".equals(ex.getSQLState()))
            JOptionPane.showMessageDialog(this, "Supplier ID or Furniture ID does not exist", "Failure", JOptionPane.ERROR_MESSAGE);
        
        else if ("22001".equals(ex.getSQLState()))
                JOptionPane.showMessageDialog(this, "A value is too long", "Failure", JOptionPane.ERROR_MESSAGE);
            
        
        else
            JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "DataBase Error", JOptionPane.ERROR_MESSAGE);
    }
    catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Connection to DataBase Failed", "Connection Failure", JOptionPane.ERROR_MESSAGE);
    }

    }//GEN-LAST:event_supplyment_add_buttonActionPerformed

    private void supplyment_clear_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_supplyment_clear_buttonActionPerformed
        // TODO add your handling code here:
        
        clearFields();
        
    }//GEN-LAST:event_supplyment_clear_buttonActionPerformed

    public void clearFields(){
        
        supplyment_id_textfield.setText("");
        supplyment_id_textfield.setEditable(true);
        supplier_combo.setSelectedIndex(-1);
        furniture_combo.setSelectedIndex(-1);
        warehouse_combo.setSelectedIndex(-1);
        request_date_chooser.setDate(null);
        supply_date_chooser.setDate(null);
        supplied_color_combo.setSelectedIndex(-1);
        supplied_size_combo.setSelectedIndex(-1);
        supplied_quantity_textfield.setText("");
        furniture_purchase_price_textfield.setText("");
        
    }
    
    public void setOldFields(int oldsupplierid, int oldfurnitureid, int oldwarehouseid, LocalDate oldrequestdate, LocalDate oldsupplydate
        , String oldsuppliedcolor, String oldsuppliedsize, int oldsuppliedquantity, BigDecimal oldfurniturepurchaseprice){

        this.oldsupplierid = oldsupplierid;
        this.oldfurnitureid = oldfurnitureid;
        this.oldwarehouseid = oldwarehouseid;
        this.oldrequestdate = oldrequestdate;
        this.oldsupplydate = oldsupplydate;
        this.oldsuppliedcolor = oldsuppliedcolor;
        this.oldsuppliedsize = oldsuppliedsize;
        this.oldsuppliedquantity = oldsuppliedquantity;
        this.oldfurniturepurchaseprice = oldfurniturepurchaseprice;
    
    }
    
    private void fillTable(List<SupplymentClass> list) {
        
        DefaultTableModel m = (DefaultTableModel) supplyment_show_table.getModel();
        m.setRowCount(0);
        for (SupplymentClass s : list)
            m.addRow(new Object[]{s.getSupplymentId(), s.getSupplierId(), s.getFurnitureId(), s.getWarehouseId(),
        s.getRequestDate(), s.getSupplyDate(), s.getSuppliedColor(), s.getSuppliedSize(),
        s.getSuppliedQuantity(), s.getFurniturePurchasePrice()});
        
    }
    
    private int parseIntField(JTextField f, String name) {
        String t = f.getText().trim();
        if (t.isEmpty()) return 0;
        try { return Integer.parseInt(t); }
        catch (NumberFormatException e) { throw new IllegalArgumentException(name + " must be a whole number"); }
    }

    private BigDecimal parsePriceField() {
        String t = furniture_purchase_price_textfield.getText().trim();
        if (t.isEmpty()) return null;
        try { return new BigDecimal(t); }
        catch (NumberFormatException e) { throw new IllegalArgumentException("Price must be a number"); }
    }

    private LocalDate toLocalDate(Date d) {
        return d == null ? null : d.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    private String cellText(int row, int col) {
        Object v = supplyment_show_table.getValueAt(row, col);
        return v == null ? "" : v.toString();
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<FurnitureClass> furniture_combo;
    private javax.swing.JLabel furniture_id_label;
    private javax.swing.JLabel furniture_purchase_price_label;
    private javax.swing.JTextField furniture_purchase_price_textfield;
    private javax.swing.JScrollPane jScrollPane1;
    private com.toedter.calendar.JDateChooser request_date_chooser;
    private javax.swing.JLabel request_date_label;
    private javax.swing.JComboBox<String> supplied_color_combo;
    private javax.swing.JLabel supplied_color_label;
    private javax.swing.JLabel supplied_quantity_label;
    private javax.swing.JTextField supplied_quantity_textfield;
    private javax.swing.JComboBox<String> supplied_size_combo;
    private javax.swing.JLabel supplied_size_label;
    private javax.swing.JComboBox<SupplierClass> supplier_combo;
    private javax.swing.JLabel supplier_id_label;
    private com.toedter.calendar.JDateChooser supply_date_chooser;
    private javax.swing.JLabel supply_date_label;
    private javax.swing.JButton supplyment_add_button;
    private javax.swing.JPanel supplyment_buttons_panel;
    private javax.swing.JButton supplyment_clear_button;
    private javax.swing.JButton supplyment_delete_button;
    private javax.swing.JLabel supplyment_id_label;
    private javax.swing.JTextField supplyment_id_textfield;
    private javax.swing.JButton supplyment_search_button;
    private javax.swing.JButton supplyment_show_all_button;
    private javax.swing.JTable supplyment_show_table;
    private javax.swing.JButton supplyment_update_button;
    private javax.swing.JComboBox<WarehouseClass> warehouse_combo;
    private javax.swing.JLabel warehouse_label;
    // End of variables declaration//GEN-END:variables
}
