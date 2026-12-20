package com.mycompany.furnitureshowroom.gui;

import com.mycompany.furnitureshowroom.classes.EmployeeClass;
import com.mycompany.furnitureshowroom.db_access.EmployeeDB;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.function.Consumer;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class LoginPanel extends JPanel {

    private final JTextField username_textfield = new JTextField();
    private final JPasswordField password_field = new JPasswordField();
    private final JButton login_button = new JButton("log in");
    private final JLabel error_label = new JLabel(" ", SwingConstants.CENTER);
    private final Consumer<EmployeeClass> onSuccess;
    private final java.awt.Image bg = new javax.swing.ImageIcon(getClass().getResource("/images/login_bg.png")).getImage();

    public LoginPanel(Consumer<EmployeeClass> onSuccess) {

        this.onSuccess = onSuccess;

        setLayout(new GridBagLayout());          // يوسّط الكرت بنص الصفحة
        UITheme.stylePanel(this);

        JPanel card = new JPanel(new java.awt.GridBagLayout()) {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
                g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING,
                        java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
                // تعبئة شفافة (آخر رقم = الشفافية 0-255، كل ما قل صار أشفّ)
                g2.setColor(new java.awt.Color(255, 255, 255, 90));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
                // حدّ رفيع فاتح
                g2.setColor(new java.awt.Color(255, 255, 255, 110));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 24, 24);
                g2.dispose();
            }
        };
        card.setOpaque(false);   // مهم جداً        
        card.setPreferredSize(new Dimension(460, 430));

        JLabel title = new JLabel("Furniture Showroom", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 34));
        title.setForeground(java.awt.Color.WHITE);

        JLabel subtitle = new JLabel("Log in to continue", SwingConstants.CENTER);
        subtitle.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        subtitle.setForeground(new java.awt.Color(235, 225, 210));

        JLabel user_label = label("Username");
        user_label.setForeground(java.awt.Color.WHITE);
        JLabel pass_label = label("Password");
        pass_label.setForeground(java.awt.Color.WHITE);

        UITheme.styleTextField(username_textfield);
        UITheme.styleTextField(password_field);
        username_textfield.setPreferredSize(new Dimension(0, 42));
        password_field.setPreferredSize(new Dimension(0, 42));

        login_button.setFont(new Font("Times New Roman", Font.BOLD, 20));
        UITheme.styleButton(login_button);
        login_button.setPreferredSize(new Dimension(0, 46));

        error_label.setForeground(new Color(120, 10, 10));
        error_label.setFont(new Font("Times New Roman", Font.BOLD, 15));

        add(card, new GridBagConstraints());

        int y = 0;
        y = row(card, title, y, new Insets(20, 30, 4, 30));
        y = row(card, subtitle, y, new Insets(0, 30, 20, 30));
        y = row(card, user_label, y, new Insets(6, 30, 2, 30));
        y = row(card, username_textfield, y, new Insets(0, 30, 10, 30));
        y = row(card, pass_label, y, new Insets(6, 30, 2, 30));
        y = row(card, password_field, y, new Insets(0, 30, 10, 30));
        y = row(card, error_label, y, new Insets(4, 30, 4, 30));
        row(card, login_button, y, new Insets(6, 30, 20, 30));

        login_button.addActionListener(e -> doLogin());
        password_field.addActionListener(e -> doLogin());                     // Enter
        username_textfield.addActionListener(e -> password_field.requestFocusInWindow());
    }

    private void doLogin(){

        String username = username_textfield.getText().trim();
        String password = new String(password_field.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            showError("Username and password are required");
            return;
        }

        try {
            EmployeeClass e = new EmployeeDB().login(username, password);

            if (e == null) {
                showError("Wrong username or password");
                password_field.setText("");
                return;
            }

            String type = e.getEmployeeType();
          
            if (!"Accountant".equals(type) && !"Manager".equals(type)) {
                showError("This account is not allowed to log in");
                return;
            }

            onSuccess.accept(e);
        }
        catch (SQLException ex) {
            showError("DataBase Error: " + ex.getMessage());
        }
        catch (Exception ex) {
            ex.printStackTrace();
            showError("Connection to DataBase Failed");
        }
    }

    private void showError(String msg){
        error_label.setText(msg);
    }

    private JLabel label(String text){
        JLabel l = new JLabel(text);
        l.setFont(new Font("Times New Roman", Font.BOLD, 18));
        UITheme.styleLabel(l);
        return l;
    }

    private int row(JPanel card, java.awt.Component c, int y, Insets insets){
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0;
        g.gridy = y;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = insets;
        card.add(c, g);
        return y + 1;
    }
    
    @Override
    protected void paintComponent(java.awt.Graphics g) {
        super.paintComponent(g);
        java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
        g2.setRenderingHint(java.awt.RenderingHints.KEY_INTERPOLATION,
                java.awt.RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        int w = getWidth(), h = getHeight();
        int iw = bg.getWidth(null), ih = bg.getHeight(null);

        double s = Math.max((double) w / iw, (double) h / ih);
        int dw = (int) (iw * s), dh = (int) (ih * s);
        g2.drawImage(bg, (w - dw) / 2, (h - dh) / 2, dw, dh, null);

        g2.setColor(new java.awt.Color(0, 0, 0, 90));
        g2.fillRect(0, 0, w, h);
        g2.dispose();
    }
    
}