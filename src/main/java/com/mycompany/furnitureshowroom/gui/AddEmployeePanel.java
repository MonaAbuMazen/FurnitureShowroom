package com.mycompany.furnitureshowroom.gui;

import com.mycompany.furnitureshowroom.classes.AccountantClass;
import com.mycompany.furnitureshowroom.classes.DeliveryStaffClass;
import com.mycompany.furnitureshowroom.classes.EmployeeClass;
import com.mycompany.furnitureshowroom.classes.ManagerClass;
import com.mycompany.furnitureshowroom.classes.SalesAssistantClass;
import com.mycompany.furnitureshowroom.classes.WarehouseKeeperClass;
import com.mycompany.furnitureshowroom.db_access.EmployeeDB;
import com.toedter.calendar.JDateChooser;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class AddEmployeePanel extends JPanel {

    private static final String[] TYPES = {"Delivery Staff", "Warehouse Keeper", "Sales Assistant", "Accountant", "Manager"};

    private final JTextField first_textfield = new JTextField();
    private final JTextField middle_textfield = new JTextField();
    private final JTextField last_textfield = new JTextField();
    private final JTextField phone_textfield = new JTextField();
    private final JTextField city_textfield = new JTextField();
    private final JTextField street_textfield = new JTextField();
    private final JTextField building_textfield = new JTextField();
    private final JTextField email_textfield = new JTextField();
    private final JDateChooser birth_chooser = new JDateChooser();
    private final JDateChooser hire_chooser = new JDateChooser();

    private final JTextField hours_textfield = new JTextField();
    private final JTextField rate_textfield = new JTextField();
    private final JLabel salary_value_label = new JLabel("—");

    private final JComboBox<String> type_combo = new JComboBox<>(TYPES);
    private final CardLayout type_layout = new CardLayout();
    private final JPanel type_panel = new JPanel(type_layout);

    private final JComboBox<String> delivery_role_combo = new JComboBox<>(new String[]{"Driver", "Helper"});
    private final JTextField van_textfield = new JTextField();
    private final JComboBox<String> section_combo = new JComboBox<>(new String[]{"Bedroom", "Dining Room", "Living Room"});
    private final JComboBox<String> accountant_role_combo = new JComboBox<>(new String[]{"Customer Accountant", "Supplyment Accountant"});
    private final JTextField office_textfield = new JTextField();

    private final JTextField username_textfield = new JTextField();
    private final JPasswordField password_field = new JPasswordField();
    private JPanel login_card;

    private final JButton add_button = new JButton("add");
    private final JButton clear_button = new JButton("clear");
    
    private int editingId = 0;
    private Runnable onDone;

    public AddEmployeePanel() {
        buildLayout();
        wireEvents();
        clearFields();
    }

    private void buildLayout(){

        setLayout(new BorderLayout());
        UITheme.stylePanel(this);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        UITheme.stylePanel(content);
        content.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        content.add(personalCard());
        content.add(Box.createVerticalStrut(15));
        content.add(salaryCard());
        content.add(Box.createVerticalStrut(15));
        content.add(typeCard());
        content.add(Box.createVerticalStrut(15));

        login_card = loginCard();
        content.add(login_card);
        content.add(Box.createVerticalStrut(15));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.setOpaque(false);
        for (JButton b : new JButton[]{add_button, clear_button}) {
            b.setFont(new Font("Times New Roman", Font.BOLD, 18));
            UITheme.styleButton(b);
            buttons.add(b);
        }
        buttons.setAlignmentX(LEFT_ALIGNMENT);
        content.add(buttons);

        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(UITheme.BACKGROUND);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        add(scroll, BorderLayout.CENTER);

        for (JTextField f : new JTextField[]{first_textfield, middle_textfield, last_textfield, phone_textfield,
                city_textfield, street_textfield, building_textfield, email_textfield, hours_textfield,
                rate_textfield, van_textfield, office_textfield, username_textfield, password_field})
            UITheme.styleTextField(f);

        for (JComboBox<String> c : java.util.List.of(type_combo, delivery_role_combo, section_combo, accountant_role_combo))
            UITheme.styleComboBox(c);

        styleChooser(birth_chooser);
        styleChooser(hire_chooser);

        salary_value_label.setFont(new Font("Times New Roman", Font.BOLD, 24));
        salary_value_label.setForeground(UITheme.ACTIVE_BROWN);
    }
    
    public void loadForEdit(EmployeeClass e, Runnable onDone){

        this.editingId = e.getEmployeeId();
        this.onDone = onDone;

        first_textfield.setText(e.getEmployeeFirstName());
        middle_textfield.setText(e.getEmployeeMiddleName());
        last_textfield.setText(e.getEmployeeLastName());
        phone_textfield.setText(e.getEmployeePhone());
        city_textfield.setText(e.getEmployeeCity());
        street_textfield.setText(e.getEmployeeStreet());
        building_textfield.setText(String.valueOf(e.getEmployeeBuildingNo()));
        email_textfield.setText(e.getEmployeeEmailAddress());
        birth_chooser.setDate(toDate(e.getEmployeeBirthDate()));
        hire_chooser.setDate(toDate(e.getEmployeeHireDate()));
        hours_textfield.setText(String.valueOf(e.getEmployeeWorkedHours()));
        rate_textfield.setText(String.valueOf(e.getEmployeeHourlyRate()));
        username_textfield.setText(e.getUsername() == null ? "" : e.getUsername());
        password_field.setText(e.getPassword() == null ? "" : e.getPassword());

        String type = e.getEmployeeType();
        type_combo.setSelectedItem(type);       // بيظهر حقول النوع وكرت الدخول تلقائياً

        if (type != null) {
            switch (type) {
                case "Delivery Staff":
                    delivery_role_combo.setSelectedItem(e.getExtra1());
                    van_textfield.setText(e.getExtra2());
                    break;
                case "Sales Assistant":
                    section_combo.setSelectedItem(e.getExtra1());
                    break;
                case "Accountant":
                    accountant_role_combo.setSelectedItem(e.getExtra1());
                    break;
                case "Manager":
                    office_textfield.setText(e.getExtra1());
                    break;
                default:
                    break;
            }
        }

        type_combo.setEnabled(false);          // النوع ما بيتغير بالتعديل
        add_button.setText("update");
        clear_button.setVisible(false);
        updateSalary();
    }

    private Date toDate(LocalDate d){
    
        return d == null ? null : Date.from(d.atStartOfDay(ZoneId.systemDefault()).toInstant());
    
    }

    private JPanel personalCard(){

        JPanel card = makeCard("Employee Information");

        field(card, "First Name", first_textfield, 0, 0);
        field(card, "Middle Name", middle_textfield, 1, 0);
        field(card, "Last Name", last_textfield, 2, 0);
        field(card, "Phone", phone_textfield, 3, 0);

        field(card, "City", city_textfield, 0, 1);
        field(card, "Street", street_textfield, 1, 1);
        field(card, "Building No.", building_textfield, 2, 1);
        field(card, "Email", email_textfield, 3, 1);

        field(card, "Birth Date", birth_chooser, 0, 2);
        field(card, "Hire Date", hire_chooser, 1, 2);

        return fixHeight(card);
    }

    private JPanel salaryCard(){

        JPanel card = makeCard("Salary");

        field(card, "Worked Hours (per month)", hours_textfield, 0, 0);
        field(card, "Hourly Rate", rate_textfield, 1, 0);

        place(card, label("Monthly Salary"), 2, 1, 1);
        place(card, salary_value_label, 2, 2, 1);

        return fixHeight(card);
    }

    private JPanel typeCard(){

        JPanel card = makeCard("Employee Type");

        field(card, "Type", type_combo, 0, 0);

        JPanel none = subPanel();
        JLabel hint = label("Select an employee type to enter its details");
        place(none, hint, 0, 0, 4);

        JPanel delivery = subPanel();
        field(delivery, "Role", delivery_role_combo, 0, 0);
        field(delivery, "Van License", van_textfield, 1, 0);

        JPanel keeper = subPanel();
        place(keeper, label("No extra fields. The keeper number is generated automatically."), 0, 0, 4);

        JPanel sales = subPanel();
        field(sales, "Section", section_combo, 0, 0);

        JPanel accountant = subPanel();
        field(accountant, "Role", accountant_role_combo, 0, 0);

        JPanel manager = subPanel();
        field(manager, "Office Number", office_textfield, 0, 0);

        type_panel.setOpaque(false);
        type_panel.add(none, "none");
        type_panel.add(delivery, "Delivery Staff");
        type_panel.add(keeper, "Warehouse Keeper");
        type_panel.add(sales, "Sales Assistant");
        type_panel.add(accountant, "Accountant");
        type_panel.add(manager, "Manager");

        place(card, type_panel, 0, 3, 4);

        return fixHeight(card);
    }

    private JPanel loginCard(){

        JPanel card = makeCard("Login Account (required for Accountant and Manager)");

        field(card, "Username", username_textfield, 0, 0);
        field(card, "Password", password_field, 1, 0);

        return fixHeight(card);
    }

    private void wireEvents(){

        add_button.addActionListener(e -> doAdd());
        clear_button.addActionListener(e -> clearFields());

        type_combo.addActionListener(e -> {
            String t = (String) type_combo.getSelectedItem();
            type_layout.show(type_panel, t == null ? "none" : t);
            login_card.setVisible("Accountant".equals(t) || "Manager".equals(t));
            revalidate();
            repaint();
        });

        onChange(hours_textfield, this::updateSalary);
        onChange(rate_textfield, this::updateSalary);
    }

    private void onChange(JTextField f, Runnable r){
        f.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { r.run(); }
            public void removeUpdate(DocumentEvent e) { r.run(); }
            public void changedUpdate(DocumentEvent e) { r.run(); }
        });
    }

    private void updateSalary(){
        try {
            int h = Integer.parseInt(hours_textfield.getText().trim());
            int r = Integer.parseInt(rate_textfield.getText().trim());
            salary_value_label.setText(String.format("%,d", h * r));
        }
        catch (NumberFormatException ex) {
            salary_value_label.setText("—");
        }
    }

    private void doAdd(){

        try {
            String type = (String) type_combo.getSelectedItem();
            if (type == null)
                throw new IllegalArgumentException("Employee type is required");

            if (hours_textfield.getText().trim().isEmpty())
                throw new IllegalArgumentException("Worked Hours is required");

            boolean login = type.equals("Accountant") || type.equals("Manager");
            String username = login ? username_textfield.getText().trim() : "";
            String password = login ? new String(password_field.getPassword()) : "";

            EmployeeClass base = new EmployeeClass(
                first_textfield.getText().trim(),
                middle_textfield.getText().trim(),
                last_textfield.getText().trim(),
                city_textfield.getText().trim(),
                street_textfield.getText().trim(),
                parseInt(building_textfield, "Building No."),
                email_textfield.getText().trim(),
                toLocalDate(birth_chooser.getDate()),
                toLocalDate(hire_chooser.getDate()),
                phone_textfield.getText().trim(),
                parseInt(hours_textfield, "Worked Hours"),
                parseInt(rate_textfield, "Hourly Rate"),
                username, password);

            EmployeeClass employee;

            if (editingId > 0)
                base.setEmployeeId(editingId);
            
            switch (type) {
                case "Delivery Staff":
                    employee = new DeliveryStaffClass(base, (String) delivery_role_combo.getSelectedItem(),
                            van_textfield.getText().trim());
                    break;
                case "Warehouse Keeper":
                    employee = new WarehouseKeeperClass(base);
                    break;
                case "Sales Assistant":
                    employee = new SalesAssistantClass(base, (String) section_combo.getSelectedItem());
                    break;
                case "Accountant":
                    employee = new AccountantClass(base, (String) accountant_role_combo.getSelectedItem());
                    break;
                default:
                    employee = new ManagerClass(base, parseInt(office_textfield, "Office Number"));
            }

            EmployeeDB db = new EmployeeDB();

            if (editingId > 0) {

                if (db.updateEmployee(employee) == 0) {
                    JOptionPane.showMessageDialog(this, "Employee Not Found", "Failure", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                JOptionPane.showMessageDialog(this, "Employee updated successfully", "Success", JOptionPane.INFORMATION_MESSAGE);

                if (onDone != null)
                    onDone.run();

                return;
            }

            db.insertEmployee(employee);

            JOptionPane.showMessageDialog(this, "Employee added successfully (ID is generated automatically)",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
            
        }
        
        catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Failure", JOptionPane.ERROR_MESSAGE);
        }
        
        catch (SQLException ex) {

            String msg = ex.getMessage() == null ? "" : ex.getMessage();

            if ("23505".equals(ex.getSQLState()) && msg.contains("username"))
                JOptionPane.showMessageDialog(this, "This username is already used by another employee", "Failure", JOptionPane.ERROR_MESSAGE);
            else if ("22001".equals(ex.getSQLState()))
                JOptionPane.showMessageDialog(this, "One of the values is too long", "Failure", JOptionPane.ERROR_MESSAGE);
            else if ("23514".equals(ex.getSQLState()))
                JOptionPane.showMessageDialog(this, "One of the values is not allowed", "Failure", JOptionPane.ERROR_MESSAGE);
            else
                JOptionPane.showMessageDialog(this, "DataBase Error: " + ex.getMessage(), "DataBase Error", JOptionPane.ERROR_MESSAGE);
        }
        
        catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Connection to DataBase Failed", "Connection Failure", JOptionPane.ERROR_MESSAGE);
        }
        
    }

    private void clearFields(){

        for (JTextField f : new JTextField[]{first_textfield, middle_textfield, last_textfield, phone_textfield,
                city_textfield, street_textfield, building_textfield, email_textfield, hours_textfield,
                rate_textfield, van_textfield, office_textfield, username_textfield, password_field})
            f.setText("");

        birth_chooser.setDate(null);
        hire_chooser.setDate(null);

        delivery_role_combo.setSelectedIndex(-1);
        section_combo.setSelectedIndex(-1);
        accountant_role_combo.setSelectedIndex(-1);
        type_combo.setSelectedIndex(-1);   // بيشغّل الـ listener: بيرجّع صفحة "none" وبيخبّي الـ login
        type_layout.show(type_panel, "none");
        login_card.setVisible(false);
        salary_value_label.setText("—");
    }

    private int parseInt(JTextField f, String name){
        String t = f.getText().trim();
        if (t.isEmpty()) return 0;
        try { return Integer.parseInt(t); }
        catch (NumberFormatException e) { throw new IllegalArgumentException(name + " must be a whole number"); }
    }

    private LocalDate toLocalDate(Date d){
        return d == null ? null : d.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    private JLabel label(String text){
        JLabel l = new JLabel(text);
        l.setFont(new Font("Times New Roman", Font.BOLD, 18));
        UITheme.styleLabel(l);
        return l;
    }

    private JPanel makeCard(String title){

        GridBagLayout gl = new GridBagLayout();
        gl.columnWidths = new int[]{230, 230, 230, 230};
        JPanel card = new JPanel(gl);
        UITheme.styleCard(card);
        card.setAlignmentX(LEFT_ALIGNMENT);

        JLabel t = new JLabel(title);
        t.setFont(new Font("Serif", Font.BOLD, 22));
        t.setForeground(UITheme.DARK_BROWN);
        place(card, t, 0, 0, 4);

        return card;
    }

    private JPanel subPanel(){
        GridBagLayout gl = new GridBagLayout();
        gl.columnWidths = new int[]{230, 230, 230, 230};
        JPanel p = new JPanel(gl);
        p.setOpaque(false);
        return p;
    }

    private JPanel fixHeight(JPanel card){
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, card.getPreferredSize().height));
        return card;
    }

    private void place(JPanel card, JComponent c, int x, int y, int width){
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = x;
        g.gridy = y;
        g.gridwidth = width;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(6, 8, 6, 8);
        card.add(c, g);
    }

    // label فوق وحقل تحته
    private void field(JPanel card, String labelText, JComponent comp, int x, int row){
        comp.setPreferredSize(new Dimension(0, 38));
        place(card, label(labelText), x, row * 2 + 1, 1);
        place(card, comp, x, row * 2 + 2, 1);
    }

    private void styleChooser(JDateChooser c){
        c.getDateEditor().getUiComponent().setBackground(UITheme.FIELD_BACKGROUND);
        c.getDateEditor().getUiComponent().setForeground(UITheme.TEXT_COLOR);
        c.getDateEditor().getUiComponent().setFont(UITheme.FIELD_FONT);
        c.setBorder(BorderFactory.createLineBorder(UITheme.ACTIVE_BROWN));
    }

    public static void main(String[] args){
        javax.swing.SwingUtilities.invokeLater(() -> {
            try { com.formdev.flatlaf.FlatLightLaf.setup(); } catch (Exception ignored) { }
            JFrame f = new JFrame("Add Employee");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.add(new AddEmployeePanel());
            f.setSize(1100, 800);
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}