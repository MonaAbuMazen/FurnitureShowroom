package com.mycompany.furnitureshowroom.gui;

import java.awt.*;
import java.util.function.Consumer;
import javax.swing.*;

public class LoginPanel extends JPanel {

    private final JTextField usernameField = new JTextField(18);
    private final JPasswordField passwordField = new JPasswordField(18);

    // onLogin: بياخد اسم المستخدم وكلمة السر، والـ MainFrame بيقرر وين يروح
    public LoginPanel(java.util.function.BiConsumer<String, String> onLogin) {
        setLayout(new GridBagLayout());
        setBackground(UITheme.BACKGROUND);

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(UITheme.FIELD_BACKGROUND);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.LIGHT_BEIGE),
                BorderFactory.createEmptyBorder(30, 40, 30, 40)));

        JLabel title = new JLabel("Furniture Showroom", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 32));
        title.setForeground(UITheme.TEXT_COLOR);

        JLabel userLabel = new JLabel("Username");
        JLabel passLabel = new JLabel("Password");
        UITheme.styleLabel(userLabel);
        UITheme.styleLabel(passLabel);
        UITheme.styleTextField(usernameField);
        UITheme.styleTextField(passwordField);

        JButton loginButton = new JButton("Log in");
        UITheme.styleButton(loginButton);

        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.fill = GridBagConstraints.HORIZONTAL; g.insets = new Insets(8, 0, 8, 0);
        g.gridy = 0; card.add(title, g);
        g.gridy = 1; card.add(userLabel, g);
        g.gridy = 2; card.add(usernameField, g);
        g.gridy = 3; card.add(passLabel, g);
        g.gridy = 4; card.add(passwordField, g);
        g.gridy = 5; g.insets = new Insets(20, 0, 0, 0); card.add(loginButton, g);

        add(card);

        loginButton.addActionListener(e -> onLogin.accept(
                usernameField.getText().trim(),
                new String(passwordField.getPassword())));
        passwordField.addActionListener(e -> loginButton.doClick()); // Enter يسجّل دخول
    }

    public void clear() {
        usernameField.setText("");
        passwordField.setText("");
    }
}