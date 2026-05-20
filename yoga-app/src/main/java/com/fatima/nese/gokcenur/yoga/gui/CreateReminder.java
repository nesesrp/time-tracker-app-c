/**
 * @file CreateReminder.java
 * @brief Panel for creating new reminders
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;

/**
 * @class CreateReminder
 * @brief A panel that provides a form for creating new reminders
 * 
 * This panel includes input fields for reminder text, date, and time,
 * along with buttons for creating the reminder and navigating back.
 */
public class CreateReminder extends JPanel {
    private static final long serialVersionUID = 1L;
    private JTextField reminderField;
    private JTextField dateField;
    private JTextField timeField;
    private JButton createButton;
    private JButton backButton;

    /**
     * @brief Constructor for CreateReminder
     * 
     * Initializes the panel with input fields for reminder details
     * and buttons for creating and navigation. Sets up the layout
     * using GridBagLayout for precise component positioning.
     */
    public CreateReminder() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0;
        gbc.gridy = 0;

        // Reminder Text
        add(new JLabel("Reminder:"), gbc);

        gbc.gridx = 1;
        reminderField = new JTextField(15);
        add(reminderField, gbc);

        // Date
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Date (YYYY-MM-DD):"), gbc);

        gbc.gridx = 1;
        dateField = new JTextField(15);
        add(dateField, gbc);

        // Time
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Time (HH:MM):"), gbc);

        gbc.gridx = 1;
        timeField = new JTextField(15);
        add(timeField, gbc);

        // Create Button
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        createButton = new JButton("Create Reminder");
        add(createButton, gbc);

        // Back Button
        gbc.gridy = 4;
        backButton = new JButton("Back");
        add(backButton, gbc);
    }

    /**
     * @brief Gets the reminder text field
     * @return JTextField The text field for entering reminder text
     */
    public JTextField getReminderField() {
        return reminderField;
    }

    /**
     * @brief Gets the date field
     * @return JTextField The text field for entering the reminder date
     */
    public JTextField getDateField() {
        return dateField;
    }

    /**
     * @brief Gets the time field
     * @return JTextField The text field for entering the reminder time
     */
    public JTextField getTimeField() {
        return timeField;
    }

    /**
     * @brief Gets the create button
     * @return JButton The button for creating the reminder
     */
    public JButton getCreateButton() {
        return createButton;
    }

    /**
     * @brief Gets the back button
     * @return JButton The button for navigating back
     */
    public JButton getBackButton() {
        return backButton;
    }
} 