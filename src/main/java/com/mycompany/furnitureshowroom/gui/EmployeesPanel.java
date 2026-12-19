package com.mycompany.furnitureshowroom.gui;

import com.mycompany.furnitureshowroom.classes.EmployeeClass;
import com.mycompany.furnitureshowroom.db_access.EmployeeDB;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;
import java.sql.SQLException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class EmployeesPanel extends JPanel {

    private static final String[] TYPES = {"Delivery Staff", "Warehouse Keeper", "Sales Assistant", "Accountant", "Manager"};

    private final JTextField id_textfield = new JTextField();
    private final JTextField first_textfield = new JTextField();
    private final JTextField last_textfield = new JTextField();
    private final JTextField city_textfield = new JTextField();
    private final JTextField phone_textfield = new JTextField();
    private final JComboBox<String> type_combo = new JComboBox<>(TYPES);

    private final JButton search_button = new JButton("search");
    private final JButton show_all_button = new JButton("show all");
    private final JButton edit_button = new JButton("edit");
    private final JButton delete_button = new JButton("delete");
    private final JButton clear_button = new JButton("clear");

    private final DefaultTableModel model = new DefaultTableModel(new Object[][]{},
            new String[]{"ID", "Name", "Type", "Details", "Phone", "City", "Hire Date", "Age", "Hours", "Rate", "Salary"}) {
        @Override
        public boolean isCellEditable(int row, int col) { return false; }
    };
    private final JTable table = new JTable(model);
    private final JScrollPane scroll = new JScrollPane(table);
    private List<EmployeeClass> shown = new ArrayList<>();

    public EmployeesPanel() {
        buildLayout();
        applyTheme();
        wireEvents();
        refreshAll();
    }

    private void buildLayout(){

        setLayout(new BorderLayout(0, 15));

        GridBagLayout gl = new GridBagLayout();
        gl.columnWidths = new int[]{230, 230, 230, 230};
        JPanel card = new JPanel(gl);
        UITheme.styleCard(card);

        field(card, "Employee ID", id_textfield, 0, 0);
        field(card, "First Name", first_textfield, 1, 0);
        field(card, "Last Name", last_textfield, 2, 0);
        field(card, "City", city_textfield, 3, 0);
        field(card, "Phone", phone_textfield, 0, 1);
        field(card, "Type", type_combo, 1, 1);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.setOpaque(false);
        for (JButton b : new JButton[]{search_button, show_all_button, edit_button, delete_button, clear_button}) {
            b.setFont(new Font("Times New Roman", Font.BOLD, 18));
            buttons.add(b);
        }

        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.gridy = 5; g.gridwidth = 4;
        g.fill = GridBagConstraints.NONE;
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(15, 8, 0, 8);
        card.add(buttons, g);

        add(card, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    private void applyTheme(){

        UITheme.stylePanel(this);

        for (JTextField f : new JTextField[]{id_textfield, first_textfield, last_textfield, city_textfield, phone_textfield})
            UITheme.styleTextField(f);

        UITheme.styleComboBox(type_combo);

        for (JButton b : new JButton[]{search_button, show_all_button, edit_button, delete_button, clear_button})
            UITheme.styleButton(b);

        scroll.getViewport().setBackground(UITheme.FIELD_BACKGROUND);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setBorder(BorderFactory.createLineBorder(UITheme.LIGHT_BEIGE, 2, true));

        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        table.setFillsViewportHeight(true);
        UITheme.styleTable(table);

        int[] widths = {40, 170, 110, 130, 90, 80, 85, 40, 50, 50, 70};
        for (int i = 0; i < widths.length; i++)
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
    }

    private void wireEvents(){

        search_button.addActionListener(e -> doSearch());
        show_all_button.addActionListener(e -> refreshAll());
        edit_button.addActionListener(e -> doEdit());
        delete_button.addActionListener(e -> doDelete());
        clear_button.addActionListener(e -> clearFields());
        
        table.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {

            int row = table.getSelectedRow();
            if (row < 0 || row >= shown.size())
                return;

            EmployeeClass e = shown.get(row);

            id_textfield.setText(String.valueOf(e.getEmployeeId()));
            id_textfield.setEditable(false);
            first_textfield.setText(e.getEmployeeFirstName());
            last_textfield.setText(e.getEmployeeLastName());
            city_textfield.setText(e.getEmployeeCity());
            phone_textfield.setText(e.getEmployeePhone());
            type_combo.setSelectedItem(e.getEmployeeType());
        }});
        
    }

    public void refreshAll(){

        clearFields();

        try {
            fillTable(new EmployeeDB().getAllEmployees());
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "DataBase Error", JOptionPane.ERROR_MESSAGE);
            model.setRowCount(0);
        }
        catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Connection to DataBase Failed", "Connection Failure", JOptionPane.ERROR_MESSAGE);
            model.setRowCount(0);
        }
    }

    private void doSearch(){

        try {
            String idText = id_textfield.getText().trim();
            int id = 0;

            if (!idText.isEmpty()) {
                try { id = Integer.parseInt(idText); }
                catch (NumberFormatException e) { throw new IllegalArgumentException("Employee ID must be a whole number"); }
                if (id < 0)
                    throw new IllegalArgumentException("Employee ID must not be negative");
            }

            String first = first_textfield.getText().trim();
            String last = last_textfield.getText().trim();
            String city = city_textfield.getText().trim();
            String phone = phone_textfield.getText().trim();
            String type = (String) type_combo.getSelectedItem();
            type = type == null ? "" : type;

            if (id == 0 && first.isEmpty() && last.isEmpty() && city.isEmpty() && phone.isEmpty() && type.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter at least one field to search", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!first.isEmpty() && !first.matches("[\\p{L} ]+"))
                throw new IllegalArgumentException("First Name must contain letters only");
            if (!last.isEmpty() && !last.matches("[\\p{L} ]+"))
                throw new IllegalArgumentException("Last Name must contain letters only");
            if (!phone.isEmpty() && !phone.matches("\\d{1,10}"))
                throw new IllegalArgumentException("Phone must contain digits only");

            List<EmployeeClass> list = new EmployeeDB().searchEmployees(id, first, last, city, phone, type);

            if (list.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Searched records are not found");
                model.setRowCount(0);
            } else
                fillTable(list);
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
    }

    private void doEdit(){

        int id = selectedEmployeeId();
        if (id == 0) {
            JOptionPane.showMessageDialog(this, "Select an employee from the table first");
            return;
        }

        try {
            EmployeeClass e = new EmployeeDB().getEmployeeById(id);

            if (e == null) {
                JOptionPane.showMessageDialog(this, "Employee Not Found", "Failure", JOptionPane.ERROR_MESSAGE);
                refreshAll();
                return;
            }

            Window owner = SwingUtilities.getWindowAncestor(this);
            JDialog dialog = new JDialog(owner, "Edit Employee #" + id, JDialog.ModalityType.APPLICATION_MODAL);

            AddEmployeePanel form = new AddEmployeePanel();
            form.loadForEdit(e, () -> {
                dialog.dispose();
                refreshAll();
            });

            dialog.add(form);
            dialog.setSize(1100, 800);
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "DataBase Error", JOptionPane.ERROR_MESSAGE);
        }
        catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Connection to DataBase Failed", "Connection Failure", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void doDelete(){

        int id = selectedEmployeeId();
        if (id == 0) {
            JOptionPane.showMessageDialog(this, "Select an employee from the table first");
            return;
        }

        String name = first_textfield.getText().trim() + " " + last_textfield.getText().trim();
        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete " + name + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (choice != JOptionPane.YES_OPTION)
            return;

        try {
            if (new EmployeeDB().deleteEmployee(id) == 0) {
                JOptionPane.showMessageDialog(this, "Employee Not Found", "Failure", JOptionPane.ERROR_MESSAGE);
                return;
            }

            JOptionPane.showMessageDialog(this, "Selected employee deleted successfully", "Success", JOptionPane.PLAIN_MESSAGE);
            refreshAll();
        }
        catch (SQLException ex) {
            if ("23503".equals(ex.getSQLState()))
                JOptionPane.showMessageDialog(this,
                        "Cannot delete this employee because he/she has related records (for example deliveries).",
                        "Delete Failure", JOptionPane.ERROR_MESSAGE);
            else
                JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "DataBase Error", JOptionPane.ERROR_MESSAGE);
        }
        catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Connection to DataBase Failed", "Connection Failure", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields(){
        id_textfield.setText("");
        id_textfield.setEditable(true);
        first_textfield.setText("");
        last_textfield.setText("");
        city_textfield.setText("");
        phone_textfield.setText("");
        type_combo.setSelectedIndex(-1);
    }

    private int selectedEmployeeId(){
    
        String t = id_textfield.getText().trim();
        if (t.isEmpty()) return 0;
        try { return Integer.parseInt(t); }
        catch (NumberFormatException e) { return 0; }
    
    }

    private void fillTable(List<EmployeeClass> list){

        shown = new ArrayList<>(list);
        model.setRowCount(0);

        for (EmployeeClass e : list)
            model.addRow(new Object[]{
                e.getEmployeeId(),
                e.getEmployeeFirstName() + " " + e.getEmployeeMiddleName() + " " + e.getEmployeeLastName(),
                e.getEmployeeType(),
                e.getEmployeeDetails(),
                e.getEmployeePhone(),
                e.getEmployeeCity(),
                e.getEmployeeHireDate(),
                e.getAge(),
                e.getEmployeeWorkedHours(),
                e.getEmployeeHourlyRate(),
                String.format("%,d", e.getMonthlySalary())
            });
    }

    private JLabel label(String text){
        JLabel l = new JLabel(text);
        l.setFont(new Font("Times New Roman", Font.BOLD, 18));
        UITheme.styleLabel(l);
        return l;
    }

    private void place(JPanel card, JComponent c, int x, int y){
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = x;
        g.gridy = y;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(6, 8, 6, 8);
        card.add(c, g);
    }

    private void field(JPanel card, String labelText, JComponent comp, int x, int row){
        comp.setPreferredSize(new Dimension(0, 38));
        place(card, label(labelText), x, row * 2);
        place(card, comp, x, row * 2 + 1);
    }

}