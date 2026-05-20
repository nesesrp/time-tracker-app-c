/**
 * @file MainMenuPanel.java
 * @brief Main menu panel for the Yoga Application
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
 * @class MainMenuPanel
 * @brief A panel that serves as the main navigation hub for the application
 * 
 * This panel provides buttons for accessing different features of the application:
 * session scheduling, library, progress tracking, and reminders. It also includes
 * a logout option and decorative background images.
 */
public class MainMenuPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private JButton sessionSchedulingButton;
    private JButton libraryButton;
    private JButton progressTrackingButton;
    private JButton remindersButton;
    private JButton logoutButton;
    private YogaAppGUI parent;

    private Image stoneImg = new ImageIcon("C:/Users/pc/Desktop/cen206-hw-sarp-nese-java/figma/Adsız tasarım (5).png").getImage().getScaledInstance(120, -1, Image.SCALE_SMOOTH);
    private Image balanceImg = new ImageIcon("C:/Users/pc/Desktop/cen206-hw-sarp-nese-java/figma/Find Your Balance (2).png").getImage().getScaledInstance(400, -1, Image.SCALE_SMOOTH);

    /**
     * @brief Paints the panel with background images
     * @param g The Graphics context
     */
    @Override
	public void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Set background to pure white
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, getWidth(), getHeight());
        // Draw the bottom left stone
        int stoneWidth = stoneImg.getWidth(null);
        int stoneHeight = stoneImg.getHeight(null);
        int stoneXLeft = 20;
        int stoneY = getHeight() - stoneHeight - 10;
        g.drawImage(stoneImg, stoneXLeft, stoneY, this);
        // Draw the bottom right stone
        int stoneXRight = getWidth() - stoneWidth - 20;
        g.drawImage(stoneImg, stoneXRight, stoneY, this);
        // Draw the balance image centered at the bottom, just above the stones
        int balanceWidth = balanceImg.getWidth(null);
        int balanceHeight = balanceImg.getHeight(null);
        int balanceX = (getWidth() - balanceWidth) / 2;
        int balanceY = getHeight() - balanceHeight - 18;
        g.drawImage(balanceImg, balanceX, balanceY, this);
    }

    /**
     * @brief Constructor for MainMenuPanel
     * 
     * Initializes the main menu with navigation buttons and decorative elements.
     * Sets up the layout and event handlers for all interactive components.
     */
    public MainMenuPanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Title
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel titleLabel = new JLabel("Yoga App Main Menu", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 48));
        add(titleLabel, gbc);

        // Session Scheduling Button
        gbc.gridy = 1;
        sessionSchedulingButton = new JButton("Session Scheduling");
        sessionSchedulingButton.addActionListener(e -> parent.showSessionSchedulingPanel());
        sessionSchedulingButton.setBackground(new Color(184, 107, 75));
        sessionSchedulingButton.setForeground(Color.WHITE);
        sessionSchedulingButton.setFocusPainted(false);
        sessionSchedulingButton.setFont(new Font("Poppins", Font.BOLD, 14));
        add(sessionSchedulingButton, gbc);

        // Library Button
        gbc.gridy = 2;
        libraryButton = new JButton("Library");
        libraryButton.addActionListener(e -> parent.showLibraryPanel());
        libraryButton.setBackground(new Color(184, 107, 75));
        libraryButton.setForeground(Color.WHITE);
        libraryButton.setFocusPainted(false);
        libraryButton.setFont(new Font("Poppins", Font.BOLD, 14));
        add(libraryButton, gbc);

        // Progress Tracking Button
        gbc.gridy = 3;
        progressTrackingButton = new JButton("Progress Tracking");
        progressTrackingButton.addActionListener(e -> parent.showProgressTrackingPanel());
        progressTrackingButton.setBackground(new Color(184, 107, 75));
        progressTrackingButton.setForeground(Color.WHITE);
        progressTrackingButton.setFocusPainted(false);
        progressTrackingButton.setFont(new Font("Poppins", Font.BOLD, 14));
        add(progressTrackingButton, gbc);

        // Reminder Button
        gbc.gridy = 4;
        remindersButton = new JButton("Reminders");
        remindersButton.addActionListener(e -> parent.showReminderPanel());
        remindersButton.setBackground(new Color(184, 107, 75));
        remindersButton.setForeground(Color.WHITE);
        remindersButton.setFocusPainted(false);
        remindersButton.setFont(new Font("Poppins", Font.BOLD, 14));
        add(remindersButton, gbc);

        // Logout Button
        gbc.gridy = 5;
        logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> {
            DatabaseHelper.logout();
            parent.showLoginPanel();
        });
        logoutButton.setBackground(new Color(184, 107, 75));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.setFont(new Font("Poppins", Font.BOLD, 14));
        add(logoutButton, gbc);
    }

    /**
     * @brief Sets the parent GUI component
     * @param parent The parent YogaAppGUI instance
     */
    public void setParent(YogaAppGUI parent) {
        this.parent = parent;
    }

    /**
     * @brief Gets the session scheduling button
     * @return JButton The session scheduling button component
     */
    public JButton getSessionSchedulingButton() {
        return sessionSchedulingButton;
    }

    /**
     * @brief Gets the library button
     * @return JButton The library button component
     */
    public JButton getLibraryButton() {
        return libraryButton;
    }

    /**
     * @brief Gets the progress tracking button
     * @return JButton The progress tracking button component
     */
    public JButton getProgressTrackingButton() {
        return progressTrackingButton;
    } 

    /**
     * @brief Gets the reminders button
     * @return JButton The reminders button component
     */
    public JButton getRemindersButton() {
        return remindersButton;
    }

    /**
     * @brief Gets the logout button
     * @return JButton The logout button component
     */
    public JButton getLogoutButton() {
        return logoutButton;
    }
} 