/**
 * @file MainFrame.java
 * @brief Main window frame for the Yoga Application
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;

/**
 * @class MainFrame
 * @brief The main window frame that contains all panels and manages navigation between them
 * 
 * This class extends JFrame and serves as the primary container for all GUI components.
 * It manages the main menu and reminders functionality through a card layout system.
 */
public class MainFrame extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel mainPanel;
    private JPanel remindersPanel;

    /**
     * @brief Constructor for MainFrame
     * 
     * Initializes the main window with title, size, and default components.
     * Sets up the main panel with card layout and initializes the reminders panel.
     */
    public MainFrame() {
        setTitle("Yoga App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        mainPanel = new JPanel(new CardLayout());
        initializeRemindersPanel();
        
        // Add panels to main panel
        mainPanel.add(createMainMenu(), "MENU");
        mainPanel.add(remindersPanel, "REMINDERS");
        
        // Show main menu initially
        CardLayout cl = (CardLayout) mainPanel.getLayout();
        cl.show(mainPanel, "MENU");

        add(mainPanel);
    }

    /**
     * @brief Creates the main menu panel with navigation buttons
     * @return JPanel The configured main menu panel
     */
    private JPanel createMainMenu() {
        JPanel menuPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        // Title
        JLabel titleLabel = new JLabel("Yoga App");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        menuPanel.add(titleLabel, gbc);

        // Menu Buttons
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JButton remindersButton = new JButton("Reminders");
        remindersButton.addActionListener(e -> {
            CardLayout cl = (CardLayout) mainPanel.getLayout();
            cl.show(mainPanel, "REMINDERS");
        });
        menuPanel.add(remindersButton, gbc);

        // Add other menu buttons here...

        return menuPanel;
    }

    /**
     * @brief Initializes the reminders panel and its sub-panels
     * 
     * Sets up the reminders functionality including create, delete, and update operations.
     * Configures navigation between different reminder-related panels.
     */
    public void initializeRemindersPanel() {
        remindersPanel = new JPanel(new CardLayout());
        
        // Create reminder panels
        CreateReminder createReminder = new CreateReminder();
        DeleteReminder deleteReminder = new DeleteReminder();
        UpdateReminder updateReminder = new UpdateReminder();
        
        // Add panels to card layout
        remindersPanel.add(createReminder, "CREATE");
        remindersPanel.add(deleteReminder, "DELETE");
        remindersPanel.add(updateReminder, "UPDATE");
        
        // Create buttons panel
        JPanel buttonsPanel = new JPanel();
        JButton createButton = new JButton("Create Reminder");
        JButton deleteButton = new JButton("Delete Reminder");
        JButton updateButton = new JButton("Update Reminder");
        JButton backButton = new JButton("Back to Menu");
        
        buttonsPanel.add(createButton);
        buttonsPanel.add(deleteButton);
        buttonsPanel.add(updateButton);
        buttonsPanel.add(backButton);
        
        // Add action listeners
        createButton.addActionListener(e -> {
            CardLayout cl = (CardLayout) remindersPanel.getLayout();
            cl.show(remindersPanel, "CREATE");
        });
        
        deleteButton.addActionListener(e -> {
            CardLayout cl = (CardLayout) remindersPanel.getLayout();
            cl.show(remindersPanel, "DELETE");
        });
        
        updateButton.addActionListener(e -> {
            CardLayout cl = (CardLayout) remindersPanel.getLayout();
            cl.show(remindersPanel, "UPDATE");
        });
        
        backButton.addActionListener(e -> {
            CardLayout cl = (CardLayout) mainPanel.getLayout();
            cl.show(mainPanel, "MENU");
        });
        
        // Add action listeners for back buttons in each panel
        createReminder.getBackButton().addActionListener(e -> {
            CardLayout cl = (CardLayout) remindersPanel.getLayout();
            cl.show(remindersPanel, "BUTTONS");
        });
        
        deleteReminder.getBackButton().addActionListener(e -> {
            CardLayout cl = (CardLayout) remindersPanel.getLayout();
            cl.show(remindersPanel, "BUTTONS");
        });
        
        updateReminder.getBackButton().addActionListener(e -> {
            CardLayout cl = (CardLayout) remindersPanel.getLayout();
            cl.show(remindersPanel, "BUTTONS");
        });
        
        // Add buttons panel to card layout
        remindersPanel.add(buttonsPanel, "BUTTONS");
        
        // Show buttons panel initially
        CardLayout cl = (CardLayout) remindersPanel.getLayout();
        cl.show(remindersPanel, "BUTTONS");
    }

    /**
     * @brief Gets the main panel of the frame
     * @return JPanel The main panel containing all other panels
     */
    public JPanel getMainPanel() {
        return mainPanel;
    }

    /**
     * @brief Gets the reminders panel
     * @return JPanel The panel containing reminder-related functionality
     */
    public JPanel getRemindersPanel() {
        return remindersPanel;
    }
} 