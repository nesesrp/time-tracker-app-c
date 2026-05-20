/**
 * @file RegisterPanel.java
 * @brief Panel for user registration functionality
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
 * @class RegisterPanel
 * @brief A panel that provides user registration functionality with a modern UI
 * 
 * This panel includes username, password, and confirm password fields,
 * along with registration and back buttons. It handles user registration
 * with input validation and database interaction.
 */
public class RegisterPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JButton registerButton;
    private JButton backButton;
    private YogaAppGUI parent;

    /**
     * @brief Constructor for RegisterPanel
     * 
     * Initializes the registration panel with a modern UI design including
     * rounded corners, custom fonts, and a clean layout.
     */
    public RegisterPanel() {
        setOpaque(true);
        setBackground(new Color(196, 210, 180));
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Ana panel (yuvarlatılmış ve gölgeli)
        JPanel cardPanel = new RoundedPanel(30, new Color(255, 255, 245));
        cardPanel.setOpaque(true);
        cardPanel.setBackground(new Color(255, 255, 245));
        cardPanel.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 20, 10, 20);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;

        JLabel titleLabel = new JLabel("Register", SwingConstants.CENTER);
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

        // Confirm Password
        c.gridy++;
        c.gridx = 0;
        JLabel confirmPassLabel = new JLabel("Confirm Password");
        confirmPassLabel.setFont(new Font("Poppins", Font.PLAIN, 15));
        confirmPassLabel.setForeground(new Color(120, 120, 120));
        cardPanel.add(confirmPassLabel, c);
        c.gridx = 1;
        confirmPasswordField = new JPasswordField(16);
        confirmPasswordField.setFont(new Font("Poppins", Font.PLAIN, 15));
        confirmPasswordField.setBackground(new Color(245, 243, 220));
        confirmPasswordField.setBorder(BorderFactory.createLineBorder(new Color(220, 210, 180), 2));
        cardPanel.add(confirmPasswordField, c);

        // Register Button
        c.gridy++;
        c.gridx = 0;
        c.gridwidth = 2;
        registerButton = new JButton("Register");
        registerButton.setBackground(new Color(200, 140, 100));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setFont(new Font("Poppins", Font.BOLD, 16));
        registerButton.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        registerButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        registerButton.addActionListener(e -> handleRegistration());
        cardPanel.add(registerButton, c);

        // Back Button (altında küçük bir çizgiyle ayır)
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
        backButton = new JButton("Back to Login");
        backButton.setBackground(Color.WHITE);
        backButton.setForeground(new Color(200, 140, 100));
        backButton.setFocusPainted(false);
        backButton.setFont(new Font("Poppins", Font.BOLD, 16));
        backButton.setBorder(BorderFactory.createLineBorder(new Color(200, 140, 100), 2));
        backButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        backButton.addActionListener(e -> {
            if (parent != null) parent.switchToLoginTab();
        });
        cardPanel.add(backButton, c);

        // Paneli ortala
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(cardPanel, gbc);
    }

    /**
     * @brief Handles the registration process
     * 
     * Validates user input, checks password confirmation, and registers
     * the user in the database if all validations pass.
     */
    private void handleRegistration() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        System.out.println("Registration attempt - Username: " + username); // Debug mesajı

        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Kullanıcı adı kontrolü
        if (username.length() < 3) {
            JOptionPane.showMessageDialog(this, "Username must be at least 3 characters long", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Şifre kontrolü
        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this, "Password must be at least 6 characters long", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean success = DatabaseHelper.registerUser(username, password);
        System.out.println("Registration result: " + success); // Debug mesajı

        if (success) {
            JOptionPane.showMessageDialog(this, "Registration successful!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            if (parent != null) {
                parent.showLoginPanel();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Username already exists", 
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
     * @brief Gets the back button
     * @return JButton The back button component
     */
    public JButton getBackButton() {
        return backButton;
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
            setOpaque(true);
            setBackground(bgColor);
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