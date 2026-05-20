/**
 * @file LoginRegisterPanel.java
 * @brief This file contains the LoginRegisterPanel class implementation.
 * @details The LoginRegisterPanel class provides a graphical user interface for user login
 *          and registration in the yoga application.
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024-03-19
 */

package com.fatima.nese.gokcenur.yoga;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * @class LoginRegisterPanel
 * @brief A class representing the login and registration panel of the yoga application.
 * @details This class creates a modern and user-friendly interface for user authentication,
 *          featuring a split panel design with a decorative logo on the left and login/register
 *          forms on the right.
 */
public class LoginRegisterPanel extends JFrame {
    /**
     * @brief Constructor for creating a new LoginRegisterPanel instance.
     * @details Initializes the panel with a modern design, including a decorative logo,
     *          login and registration forms, and copyright information.
     */
    public LoginRegisterPanel() {
        setTitle("Yoga & Meditation Scheduler");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        // Sol panel (logo ve başlık)
        JPanel leftPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Daire (arka plan)
                g.setColor(new Color(196, 210, 180));
                g.fillOval(50, 90, 200, 200);
                // Figür (basit meditasyon insanı)
                Graphics2D g2 = (Graphics2D) g;
                g2.setStroke(new BasicStroke(4));
                g2.setColor(new Color(80, 90, 100));
                // Kafa
                g2.fillOval(140, 110, 30, 30);
                // Gövde
                g2.drawLine(155, 140, 155, 200);
                // Kollar
                g2.drawArc(120, 160, 70, 50, 200, 140);
                // Bacaklar (gülümseme gibi)
                g2.drawArc(130, 200, 50, 30, 0, -180);
            }
        };
        leftPanel.setBackground(new Color(235, 230, 210));
        leftPanel.setPreferredSize(new Dimension(300, 0));
        leftPanel.setLayout(null);
        
        JLabel title = new JLabel("Yoga & Meditation Scheduler", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setBounds(30, 40, 240, 30);
        leftPanel.add(title);
        
        // Sağ panel (login/register sekmeli)
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("SansSerif", Font.PLAIN, 16));
        tabbedPane.addTab("Login", createLoginPanel());
        tabbedPane.addTab("Register", createRegisterPanel());
        
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        rightPanel.add(tabbedPane, BorderLayout.CENTER);
        
        JLabel copyright = new JLabel("© 2025 Yoga Scheduler. All rights reserved.", SwingConstants.CENTER);
        copyright.setFont(new Font("SansSerif", Font.PLAIN, 12));
        copyright.setForeground(new Color(160, 120, 80));
        rightPanel.add(copyright, BorderLayout.SOUTH);
        
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);
    }

    /**
     * @brief Creates the login panel with input fields and buttons.
     * @return A JPanel containing the login form
     */
    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel userLabel = new JLabel("Username:");
        panel.add(userLabel, gbc);
        gbc.gridy++;
        JTextField userField = new JTextField(16);
        panel.add(userField, gbc);
        gbc.gridy++;
        JLabel passLabel = new JLabel("Password:");
        panel.add(passLabel, gbc);
        gbc.gridy++;
        JPasswordField passField = new JPasswordField(16);
        panel.add(passField, gbc);
        gbc.gridy++;
        JPanel optionsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        optionsPanel.setBackground(Color.WHITE);
        JCheckBox rememberMe = new JCheckBox("Remember me");
        JLabel forgot = new JLabel("Forgot Password?");
        forgot.setForeground(new Color(200, 120, 80));
        forgot.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        optionsPanel.add(rememberMe);
        optionsPanel.add(Box.createHorizontalStrut(20));
        optionsPanel.add(forgot);
        panel.add(optionsPanel, gbc);
        gbc.gridy++;
        JButton loginBtn = new JButton("Login");
        loginBtn.setBackground(new Color(200, 140, 100));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        loginBtn.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));
        panel.add(loginBtn, gbc);
        return panel;
    }

    /**
     * @brief Creates the registration panel with input fields and buttons.
     * @return A JPanel containing the registration form
     */
    private JPanel createRegisterPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel userLabel = new JLabel("Username:");
        panel.add(userLabel, gbc);
        gbc.gridy++;
        JTextField userField = new JTextField(16);
        panel.add(userField, gbc);
        gbc.gridy++;
        JLabel emailLabel = new JLabel("Email:");
        panel.add(emailLabel, gbc);
        gbc.gridy++;
        JTextField emailField = new JTextField(16);
        panel.add(emailField, gbc);
        gbc.gridy++;
        JLabel passLabel = new JLabel("Password:");
        panel.add(passLabel, gbc);
        gbc.gridy++;
        JPasswordField passField = new JPasswordField(16);
        panel.add(passField, gbc);
        gbc.gridy++;
        JButton registerBtn = new JButton("Register");
        registerBtn.setBackground(new Color(200, 140, 100));
        registerBtn.setForeground(Color.WHITE);
        registerBtn.setFocusPainted(false);
        registerBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        registerBtn.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));
        panel.add(registerBtn, gbc);
        return panel;
    }

    /**
     * @brief The main entry point for the LoginRegisterPanel.
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginRegisterPanel().setVisible(true);
        });
    }
} 