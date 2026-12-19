package com.mycompany.furnitureshowroom.gui;

import com.mycompany.furnitureshowroom.jdbc.JDBConnection;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.Box;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

public class ManagerDashboardPanel extends JPanel {

    private static final Color DARK_BROWN = UITheme.DARK_BROWN;
    private static final Color BACKGROUND = UITheme.BACKGROUND;
    private static final Color TEXT_COLOR = UITheme.TEXT_COLOR;

    private JButton employeesButton;
    private JButton addEmployeeButton;
    private JButton furnitureButton;
    private JButton warehouseButton;
    private JButton activeButton;
    private JButton reportsButton;
    private JButton supplymentReportButton;
    
    private final CardLayout cards = new CardLayout();
    private final JPanel pagesContainer = new JPanel(cards);
    private JLabel pageTitle;

    private EmployeesPanel employeesPanel;
    private final Runnable onLogout;

    public ManagerDashboardPanel(Runnable onLogout) {
        this.onLogout = onLogout;
        setLayout(new BorderLayout());
        add(createSideBar(), BorderLayout.WEST);
        add(createContentArea(), BorderLayout.CENTER);
    }

    private JPanel createSideBar() {

    JPanel sidebar = new JPanel();
    sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
    sidebar.setPreferredSize(new Dimension(240, 0));
    sidebar.setBackground(DARK_BROWN);
    sidebar.setBorder(BorderFactory.createEmptyBorder(45, 12, 25, 12));

    JLabel logo = new JLabel("Furniture Showroom");
    logo.setForeground(new Color(250, 239, 222));
    logo.setFont(new Font("serif", Font.PLAIN, 23));
    logo.setAlignmentX(Component.LEFT_ALIGNMENT);
    sidebar.add(logo);
    sidebar.add(Box.createVerticalStrut(35));

    JPanel separator = new JPanel();
    separator.setBackground(new Color(210, 180, 145));
    separator.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
    separator.setAlignmentX(Component.LEFT_ALIGNMENT);
    sidebar.add(separator);
    sidebar.add(Box.createVerticalStrut(35));

    employeesButton = createMenuButton("Employees");
    addEmployeeButton = createMenuButton("Add Employee");
    furnitureButton = createMenuButton("Furniture");
    warehouseButton = createMenuButton("Warehouse");
    reportsButton = createMenuButton("Inventory Report");
    supplymentReportButton = createMenuButton("Purchases Report");
    
    sidebar.add(employeesButton);
    sidebar.add(Box.createVerticalStrut(10));
    sidebar.add(addEmployeeButton);
    sidebar.add(Box.createVerticalStrut(10));
    sidebar.add(furnitureButton);
    sidebar.add(Box.createVerticalStrut(10));
    sidebar.add(warehouseButton);
    sidebar.add(Box.createVerticalStrut(10));
    sidebar.add(reportsButton);
    sidebar.add(Box.createVerticalStrut(10));
    sidebar.add(supplymentReportButton);

    sidebar.add(Box.createVerticalGlue());

    JButton logoutButton = createMenuButton("Log out");
    logoutButton.addActionListener(e -> {
        if (onLogout != null)
            onLogout.run();
    });
    sidebar.add(logoutButton);

    employeesButton.addActionListener(e -> showCard("employees", "Employees"));
    addEmployeeButton.addActionListener(e -> showCard("addemployee", "Add Employee"));
    furnitureButton.addActionListener(e -> showCard("furniture", "Furniture"));
    warehouseButton.addActionListener(e -> showCard("warehouse", "Warehouse"));
    reportsButton.addActionListener(e -> showInventoryReport());
    supplymentReportButton.addActionListener(e -> showSupplymentReport());
    
    setActiveButton(employeesButton);

    return sidebar;
}

    private JButton createMenuButton(String text){

        JButton button = new JButton(text);

        button.setFont(new Font("serif", Font.BOLD, 19));
        button.setForeground(Color.WHITE);
        button.setBackground(DARK_BROWN);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(BorderFactory.createEmptyBorder(12, 22, 12, 10));
        button.setPreferredSize(new Dimension(215, 58));
        button.setMaximumSize(new Dimension(215, 58));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        return button;
    }

    private void setActiveButton(JButton selectedButton){

        if (activeButton != null) {
            activeButton.setBackground(DARK_BROWN);
            activeButton.setForeground(Color.WHITE);
        }

        activeButton = selectedButton;
        activeButton.setBackground(BACKGROUND);
        activeButton.setForeground(TEXT_COLOR);
    }

    private JPanel createContentArea(){

        JPanel contentarea = new JPanel(new BorderLayout(0, 15));
        contentarea.setBackground(BACKGROUND);
        contentarea.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        pageTitle = new JLabel("Employees");
        pageTitle.setFont(new Font("serif", Font.BOLD, 34));
        pageTitle.setForeground(TEXT_COLOR);
        contentarea.add(pageTitle, BorderLayout.NORTH);

        pagesContainer.setBackground(BACKGROUND);

        employeesPanel = new EmployeesPanel();
        pagesContainer.add(employeesPanel, "employees");
        pagesContainer.add(new AddEmployeePanel(), "addemployee");
        pagesContainer.add(new FurniturePanel(), "furniture");
        pagesContainer.add(new WarehousePanel(), "warehouse");

        contentarea.add(pagesContainer, BorderLayout.CENTER);

        return contentarea;
    }

    public void showCard(String cardname, String title){

        cards.show(pagesContainer, cardname);
        pageTitle.setText(title);

        if (cardname.equals("employees")) {
            setActiveButton(employeesButton);
            employeesPanel.refreshAll();
        }
        
        else if (cardname.equals("addemployee"))
            setActiveButton(addEmployeeButton);
        
        else if (cardname.equals("furniture"))
            setActiveButton(furnitureButton);
        
        else if(cardname.equals("warehouse"))
            setActiveButton(warehouseButton);
        
    }
    
    private void showInventoryReport() {
        setActiveButton(reportsButton);
        reportsButton.setEnabled(false);

        new SwingWorker<JasperPrint, Void>() {
        @Override
        protected JasperPrint doInBackground() throws Exception {
            InputStream jrxmlStream = getClass().getResourceAsStream("/reports/inventory_report.jrxml");
            if (jrxmlStream == null) {
                throw new IllegalStateException("لم يتم العثور على /reports/inventory_report.jrxml");
            }

            net.sf.jasperreports.engine.JasperReport report =
                    net.sf.jasperreports.engine.JasperCompileManager.compileReport(jrxmlStream);

            try (Connection conn = new JDBConnection().getConnection()) {
                Map<String, Object> params = new HashMap<>();
                return JasperFillManager.fillReport(report, params, conn);
            }
        }

            @Override
            protected void done() {
                reportsButton.setEnabled(true);
                try {
                    JasperPrint print = get();
                    JasperViewer viewer = new JasperViewer(print, false);
                    viewer.setTitle("Inventory Report");
                    viewer.setVisible(true);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(
                            ManagerDashboardPanel.this,
                            "Can't opent report\n" + ex.getMessage(),
                            "Report Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        }.execute();
    }
    
    private void showSupplymentReport() {
        setActiveButton(supplymentReportButton);
        supplymentReportButton.setEnabled(false);

        new SwingWorker<JasperPrint, Void>() {
            @Override
            protected JasperPrint doInBackground() throws Exception {
                InputStream jrxmlStream = getClass().getResourceAsStream("/reports/supplyment_report.jrxml");
                if (jrxmlStream == null) {
                    throw new IllegalStateException("لم يتم العثور على /reports/supplyment_report.jrxml");
                }

                net.sf.jasperreports.engine.JasperReport report =
                        net.sf.jasperreports.engine.JasperCompileManager.compileReport(jrxmlStream);

                try (Connection conn = com.mycompany.furnitureshowroom.jdbc.JDBConnection.getConnection()) {
                    Map<String, Object> params = new HashMap<>();
                    return JasperFillManager.fillReport(report, params, conn);
                }
            }

            @Override
            protected void done() {
                supplymentReportButton.setEnabled(true);
                try {
                    JasperPrint print = get();
                    JasperViewer viewer = new JasperViewer(print, false);
                    viewer.setTitle("Suppliers Purchases Report");
                    viewer.setVisible(true);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(
                            ManagerDashboardPanel.this,
                            "تعذر فتح تقرير المشتريات:\n" + ex.getMessage(),
                            "Report Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        }.execute();
    }
    
}