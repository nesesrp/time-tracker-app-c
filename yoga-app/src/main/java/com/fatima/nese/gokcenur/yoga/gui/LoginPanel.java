/**
 * @file LoginPanel.java
 * @brief Panel for user login functionality
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import com.fatima.nese.gokcenur.yoga.DatabaseHelper;

/**
 * @class LoginPanel
 * @brief A panel that provides user login functionality with a modern UI
 * 
 * This panel includes username and password fields, remember me checkbox,
 * and buttons for login and registration. It handles user authentication
 * and navigation to the main menu upon successful login.
 */
public class LoginPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton registerButton;
    private YogaAppGUI parent;

    /**
     * @brief Constructor for LoginPanel
     * 
     * Initializes the login panel with a modern UI design including
     * rounded corners, custom fonts, and a clean layout.
     */
    public LoginPanel() {
        setOpaque(true);
        setBackground(new Color(196, 210, 180));
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Ana panel (yuvarlatılmış ve gölgeli)
        JPanel cardPanel = new RoundedPanel(30, new Color(255, 255, 245));
        cardPanel.setPreferredSize(new Dimension(400, 350));
        cardPanel.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 20, 10, 20);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;

        JLabel titleLabel = new JLabel("Login", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Poppins", Font.BOLD, 22));
        titleLabel.setForeground(new Color(120, 120, 120));
        cardPanel.add(titleLabel, c);

        // Username
        c.gridy++;
        c.gridwidth = 1;
        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Poppins", Font.PLAIN, 15));
        userLabel.setForeground(new Color(120, 120, 120));
        cardPanel.add(userLabel, c);
        c.gridx = 1;
        usernameField = new JTextField(16);
        usernameField.setFont(new Font("Poppins", Font.PLAIN, 15));
        usernameField.setBackground(new Color(245, 243, 220));
        usernameField.setBorder(BorderFactory.createLineBorder(new Color(220, 210, 180), 2));
        cardPanel.add(usernameField, c);

        // Password
        c.gridy++;
        c.gridx = 0;
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Poppins", Font.PLAIN, 15));
        passLabel.setForeground(new Color(120, 120, 120));
        cardPanel.add(passLabel, c);
        c.gridx = 1;
        passwordField = new JPasswordField(16);
        passwordField.setFont(new Font("Poppins", Font.PLAIN, 15));
        passwordField.setBackground(new Color(245, 243, 220));
        passwordField.setBorder(BorderFactory.createLineBorder(new Color(220, 210, 180), 2));
        cardPanel.add(passwordField, c);

        // Remember me
        c.gridy++;
        c.gridx = 0;
        c.gridwidth = 2;
        JCheckBox rememberMe = new JCheckBox("Remember me");
        rememberMe.setBackground(new Color(255, 255, 245));
        rememberMe.setFont(new Font("Poppins", Font.PLAIN, 13));
        rememberMe.setForeground(new Color(120, 120, 120));
        cardPanel.add(rememberMe, c);

        // Login Button
        c.gridy++;
        c.gridx = 0;
        c.gridwidth = 2;
        loginButton = new JButton("Login");
        loginButton.setBackground(new Color(200, 140, 100));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setFont(new Font("Poppins", Font.BOLD, 16));
        loginButton.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        loginButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginButton.addActionListener(e -> handleLogin());
        cardPanel.add(loginButton, c);

        // Register Button (altında küçük bir çizgiyle ayır)
        c.gridy++;
        JPanel orPanel = new JPanel(new GridBagLayout());
        orPanel.setOpaque(false);
        JLabel orLabel = new JLabel("or");
        orLabel.setFont(new Font("Poppins", Font.PLAIN, 13));
        orLabel.setForeground(new Color(180, 160, 120));
        orPanel.add(new JSeparator(SwingConstants.HORIZONTAL));
        orPanel.add(orLabel);
        cardPanel.add(orPanel, c);

        c.gridy++;
        registerButton = new JButton("Register");
        registerButton.setBackground(Color.WHITE);
        registerButton.setForeground(new Color(200, 140, 100));
        registerButton.setFocusPainted(false);
        registerButton.setFont(new Font("Poppins", Font.BOLD, 16));
        registerButton.setBorder(BorderFactory.createLineBorder(new Color(200, 140, 100), 2));
        registerButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        registerButton.addActionListener(e -> {
            if (parent != null) {
                parent.switchToRegisterTab();
            }
        });
        cardPanel.add(registerButton, c);

        // Paneli ortala
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(cardPanel, gbc);
    }

    /**
     * @brief Handles the login process
     * 
     * Validates user credentials against the database and navigates to
     * the main menu upon successful login.
     */
    private void handleLogin() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        System.out.println("Current user: " + username);

        boolean success = DatabaseHelper.validateUser(username, password);
        if (success) {
            DatabaseHelper.setCurrentUser(username);
            JOptionPane.showMessageDialog(this, "Login successful!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            if (parent != null) parent.showMainMenuPanel();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * @brief Sets the parent GUI component
     * @param parent The parent YogaAppGUI instance
     */
    public void setParent(YogaAppGUI parent) {
        this.parent = parent;
    }

    /**
     * @brief Gets the login button
     * @return JButton The login button component
     */
    public JButton getLoginButton() {
        return loginButton;
    }

    /**
     * @brief Gets the register button
     * @return JButton The register button component
     */
    public JButton getRegisterButton() {
        return registerButton;
    }

    /**
     * @class RoundedPanel
     * @brief A custom panel with rounded corners
     * 
     * This inner class extends JPanel to create a panel with rounded corners
     * and custom background color.
     */
    static class RoundedPanel extends JPanel {
        private int cornerRadius;
        private Color bgColor;

        /**
         * @brief Constructor for RoundedPanel
         * @param radius The radius of the rounded corners
         * @param bgColor The background color of the panel
         */
        public RoundedPanel(int radius, Color bgColor) {
            super();
            this.cornerRadius = radius;
            this.bgColor = bgColor;
            setOpaque(false);
        }

        /**
         * @brief Paints the panel with rounded corners
         * @param g The Graphics context
         */
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
        }
    }
} 