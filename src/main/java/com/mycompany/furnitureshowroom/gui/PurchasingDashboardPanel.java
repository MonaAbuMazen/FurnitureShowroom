package com.mycompany.furnitureshowroom.gui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.ComponentOrientation;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
import com.mycompany.furnitureshowroom.jdbc.JDBConnection;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;


/**
 *
 * @author Home
 */
public class PurchasingDashboardPanel extends javax.swing.JPanel {
    
    private static final Color DARK_BROWN = UITheme.DARK_BROWN;
    private static final Color ACTIVE_BROWN = UITheme.ACTIVE_BROWN;
    private static final Color BACKGROUND = UITheme.BACKGROUND;
    private static final Color LIGHT_BEIGE = UITheme.LIGHT_BEIGE;
    private static final Color TEXT_COLOR = UITheme.TEXT_COLOR;

    private JButton suppliersButton;
    private JButton supplymentsButton;
    private JButton inventoryButton;
    private JButton warehouseButton;
    private JButton furnitureButton;
    private JButton inventoryReportButton;
    private JButton supplymentReportButton;
    private JButton activeButton;
    
    
    private CardLayout cards = new CardLayout();
    private JPanel pagesContainer = new JPanel(cards);
    
    private JLabel pageTitle;
    
    private SupplymentPanel supplymentPanel;
    
    private Runnable onLogout;
    
    /**
     * Creates new form MainFrame
     */
    public PurchasingDashboardPanel() {
                
        setLayout(new BorderLayout());
        add(createSideBar(), BorderLayout.WEST);
        add(createContentArea(), BorderLayout.CENTER);
    
    }
    
    private JPanel createSideBar(){
        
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
        
        suppliersButton = createMenuButton("Suppliers");
        supplymentsButton = createMenuButton("Supplyments");
        inventoryButton = createMenuButton("Inventory");
        inventoryReportButton = createMenuButton("Inventory Report");
        supplymentReportButton = createMenuButton("Purchases Report");
        
        sidebar.add(suppliersButton);
        sidebar.add(Box.createVerticalStrut(10));
        
        sidebar.add(supplymentsButton);
        sidebar.add(Box.createVerticalStrut(10));
        
        sidebar.add(inventoryButton);
        sidebar.add(Box.createVerticalStrut(10));

        sidebar.add(inventoryReportButton);
        sidebar.add(Box.createVerticalStrut(10));

        sidebar.add(supplymentReportButton);
        sidebar.add(Box.createVerticalStrut(10));
        
        sidebar.add(Box.createVerticalGlue());
        JButton logoutButton = createMenuButton("Log out");
        logoutButton.addActionListener(e -> {
            if (onLogout != null)
                onLogout.run();
        });
        sidebar.add(logoutButton);

        suppliersButton.addActionListener(e -> showCard("suppliers", "Suppliers"));
        supplymentsButton.addActionListener(e -> showCard("supplyments", "Supplyments"));
        inventoryButton.addActionListener(e -> showCard("inventory", "Inventory"));
        inventoryReportButton.addActionListener(e ->
                openReport(inventoryReportButton, "inventory_report.jrxml", "Inventory Report"));
        supplymentReportButton.addActionListener(e ->
                openReport(supplymentReportButton, "supplyment_report.jrxml", "Suppliers Purchases Report"));
        
        setActiveButton(suppliersButton);
        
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
        
        if(activeButton != null){
            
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
        
        pageTitle = new JLabel("Suppliers");
        pageTitle.setFont(new Font("serif", Font.BOLD, 34));
        pageTitle.setForeground(TEXT_COLOR);
        
        contentarea.add(pageTitle, BorderLayout.NORTH);
        
        pagesContainer.setBackground(BACKGROUND);
        pagesContainer.add(new SupplierPanel(), "suppliers");
        supplymentPanel = new SupplymentPanel();
        pagesContainer.add(supplymentPanel, "supplyments");
        pagesContainer.add(new InventoryPanel(), "inventory");
        
        contentarea.add(pagesContainer, BorderLayout.CENTER);
        
        return contentarea;
        
    }
    
    public void showCard(String cardname, String title){
        
        cards.show(pagesContainer, cardname);
        pageTitle.setText(title);
                
        if(cardname.equals("suppliers"))
            setActiveButton(suppliersButton);
        
        else if(cardname.equals("supplyments")){
        
            setActiveButton(supplymentsButton);
            supplymentPanel.refreshCombos();
        
        }
        
        else if(cardname.equals("inventory"))
            setActiveButton(inventoryButton);
        
    }
    
    // يفتح تقرير Jasper بدون ما يعلّق الواجهة (التحميل بالخلفية)
    private void openReport(JButton button, String file, String title) {

        button.setEnabled(false);

        new SwingWorker<JasperPrint, Void>() {

            @Override
            protected JasperPrint doInBackground() throws Exception {

                try (InputStream in = getClass().getResourceAsStream("/reports/" + file)) {

                    if (in == null)
                        throw new IllegalStateException("Report file not found: /reports/" + file);

                    JasperReport report = JasperCompileManager.compileReport(in);

                    try (Connection conn = new JDBConnection().getConnection()) {
                        Map<String, Object> params = new HashMap<>();
                        return JasperFillManager.fillReport(report, params, conn);
                    }
                }
            }

            @Override
            protected void done() {

                button.setEnabled(true);

                try {

                    JasperViewer viewer = new JasperViewer(get(), false);
                    viewer.setTitle(title);
                    viewer.setVisible(true);

                } catch (Exception ex) {

                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(PurchasingDashboardPanel.this,
                            "Could not open the report:\n" + ex.getMessage(),
                            "Report Error", JOptionPane.ERROR_MESSAGE);

                }
            }
        }.execute();
    }

    public void setOnLogout(Runnable onLogout){
        this.onLogout = onLogout;
    }
    
}
