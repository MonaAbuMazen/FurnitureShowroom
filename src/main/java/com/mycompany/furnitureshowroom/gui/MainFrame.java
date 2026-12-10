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


/**
 *
 * @author Home
 */
public class MainFrame extends javax.swing.JFrame {
    
    private static final Color DARK_BROWN = new Color(91, 56, 37);
    private static final Color ACTIVE_BROWN = new Color(145, 108, 75);
    private static final Color BACKGROUND = new Color(244, 227, 207);
    private static final Color LIGHT_BEIGE = new Color(232, 206, 179);
    private static final Color TEXT_COLOR = new Color(65, 43, 29);
    
    private JButton suppliersButton;
    private JButton supplymentsButton;
    private JButton inventoryButton;
    private JButton activeButton;
    
    
    private CardLayout cards = new CardLayout();
    private JPanel pagesContainer = new JPanel(cards);
    
    private JLabel pageTitle;
    
    /**
     * Creates new form MainFrame
     */
    public MainFrame() {
        
        initComponents();
        
        setTitle("Furniture Showroom");
        setSize(1300, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buildMainLayout();
        
    }
    
    /*from mona: method to choose a panel to be shown 
      by passing the name of the panel card when panel added to panel container to the method and passing the parent of these panels*/
    
    public void buildMainLayout(){
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        
        mainPanel.add(createSideBar(), BorderLayout.WEST);
        mainPanel.add(createContentArea(), BorderLayout.CENTER);
        
        setContentPane(mainPanel);
        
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
        
        sidebar.add(suppliersButton);
        sidebar.add(Box.createVerticalStrut(10));
        
        sidebar.add(supplymentsButton);
        sidebar.add(Box.createVerticalStrut(10));
        
        sidebar.add(inventoryButton);        
        
        suppliersButton.addActionListener(e -> showCard("suppliers", "Suppliers"));
        supplymentsButton.addActionListener(e -> showCard("supplyments", "Supplyments"));
        inventoryButton.addActionListener(e -> showCard("inventory", "Inventory"));
        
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
        pageTitle.setFont(new Font("Arial", Font.BOLD, 24));
        pageTitle.setForeground(TEXT_COLOR);
        
        contentarea.add(pageTitle, BorderLayout.NORTH);
        
        pagesContainer.setBackground(BACKGROUND);
        pagesContainer.add(new SupplierPanel(), "suppliers");
        pagesContainer.add(new SupplymentPanel(), "supplyments");
        
        JPanel inventoryPlaceholder = new JPanel();
        inventoryPlaceholder.setBackground(BACKGROUND);
        pagesContainer.add(inventoryPlaceholder, "inventory");
        
        contentarea.add(pagesContainer, BorderLayout.CENTER);
        
        return contentarea;
        
    }
    
    public void showCard(String cardname, String title){
        
        cards.show(pagesContainer, cardname);
        pageTitle.setText(title);
        
        if(cardname.equals("suppliers"))
            setActiveButton(suppliersButton);
        
        else if(cardname.equals("supplyments"))
            setActiveButton(supplymentsButton);
        
        else if(cardname.equals("inventory"))
            setActiveButton(inventoryButton);
        
    }
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1000, 500));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        setBounds(0, 0, 414, 308);
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
