/**
 * @file UpdateReminder.java
 * @brief Panel for updating existing reminders
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import com.fatima.nese.gokcenur.yoga.DatabaseHelper;
import com.fatima.nese.gokcenur.yoga.Reminder;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

/**
 * @class UpdateReminder
 * @brief A panel that provides functionality for updating existing reminders
 * 
 * This panel displays a dropdown list of existing reminders and allows
 * users to modify their message, date, and time. It includes validation
 * and error handling for the update process.
 */
public class UpdateReminder extends JPanel {
    private static final long serialVersionUID = 1L;
    private JComboBox<String> reminderComboBox;
    private JTextField messageField;
    private JTextField dateField;
    private JTextField timeField;
    private JButton updateButton;
    private JButton backButton;
    private Map<String, String> reminderMap; // Maps display text to reminder ID

    /**
     * @brief Constructor for UpdateReminder
     * 
     * Initializes the panel with a dropdown for selecting reminders,
     * input fields for new values, and buttons for updating and navigation.
     * Sets up the layout and loads existing reminders from the database.
     */
    public UpdateReminder() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0;
        gbc.gridy = 0;

        reminderMap = new HashMap<>();

        // Reminder Selection
        add(new JLabel("Select Reminder:"), gbc);

        gbc.gridx = 1;
        reminderComboBox = new JComboBox<>();
        try {
            updateReminderList();
        } catch (Exception e) {
            // WindowBuilder için hata bastır
        }
        add(reminderComboBox, gbc);

        // Message Field
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("New Message:"), gbc);

        gbc.gridx = 1;
        messageField = new JTextField(20);
        add(messageField, gbc);

        // Date Field
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("New Date (YYYY-MM-DD):"), gbc);

        gbc.gridx = 1;
        dateField = new JTextField(20);
        add(dateField, gbc);

        // Time Field
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(new JLabel("New Time (HH:MM):"), gbc);

        gbc.gridx = 1;
        timeField = new JTextField(20);
        add(timeField, gbc);

        // Update Button
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        updateButton = new JButton("Update Reminder");
        updateButton.addActionListener(e -> handleUpdateReminder());
        add(updateButton, gbc);

        // Back Button
        gbc.gridy = 5;
        backButton = new JButton("Back");
        add(backButton, gbc);

        // Add action listener for reminder selection
        reminderComboBox.addActionListener(e -> {
            String selectedReminder = (String) reminderComboBox.getSelectedItem();
            if (selectedReminder != null) {
                String[] parts = selectedReminder.split(" - ");
                if (parts.length >= 2) {
                    messageField.setText(parts[0]);
                    String[] dateTime = parts[1].split(" ");
                    if (dateTime.length >= 2) {
                        dateField.setText(dateTime[0]);
                        timeField.setText(dateTime[1]);
                    }
                }
            }
        });
    }

    /**
     * @brief Updates the list of reminders from the database
     * 
     * Populates the dropdown list with reminders from the database
     * and maintains a mapping between display text and reminder IDs.
     */
    private void updateReminderList() {
        try {
            reminderComboBox.removeAllItems();
            reminderMap.clear();
            String currentUser = DatabaseHelper.getCurrentUser();
            if (currentUser != null) {
                List<Reminder> reminders = DatabaseHelper.getUserReminders(currentUser);
                System.out.println("Loaded reminders: " + reminders.size());
                for (Reminder reminder : reminders) {
                    String displayText = reminder.toString();
                    String reminderId = reminder.getId();
                    System.out.println("Found reminder with ID: " + reminderId);
                    reminderMap.put(displayText, reminderId);
                    reminderComboBox.addItem(displayText);
                }
            }
        } catch (Exception e) {
            // WindowBuilder veya tasarım modunda hata olursa yut
        }
    }

    /**
     * @brief Handles the reminder update process
     * 
     * Validates input fields, parses date and time, and updates
     * the selected reminder in the database.
     */
    private void handleUpdateReminder() {
        String selectedReminder = (String) reminderComboBox.getSelectedItem();
        if (selectedReminder == null || selectedReminder.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a reminder to update.");
            return;
        }

        String message = messageField.getText();
        String dateStr = dateField.getText();
        String timeStr = timeField.getText();

        if (message.isEmpty() || dateStr.isEmpty() || timeStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        String reminderId = reminderMap.get(selectedReminder);
        System.out.println("Selected reminder ID for update: " + reminderId);
        System.out.println("Selected reminder message: " + selectedReminder);
        System.out.println("Current user: " + DatabaseHelper.getCurrentUser());

        if (reminderId == null) {
            JOptionPane.showMessageDialog(this, "Error: Could not find reminder ID. Please try again.");
            return;
        }

        try {
            LocalDate date = LocalDate.parse(dateStr);
            LocalTime time = LocalTime.parse(timeStr);
            
            boolean success = DatabaseHelper.updateReminder(reminderId, message, date, time);
            if (success) {
                JOptionPane.showMessageDialog(this, "Reminder updated successfully!");
                updateReminderList();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update reminder. Please try again.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid date or time format. Please use YYYY-MM-DD for date and HH:MM for time.");
        }
    }

    /**
     * @brief Clears all input fields
     * 
     * Resets the message, date, and time fields to empty strings.
     */
    private void clearFields() {
        messageField.setText("");
        dateField.setText("");
        timeField.setText("");
    }

    /**
     * @brief Gets the reminder combo box
     * @return JComboBox<String> The dropdown list of reminders
     */
    public JComboBox<String> getReminderComboBox() {
        return reminderComboBox;
    }

    /**
     * @brief Gets the message field
     * @return JTextField The text field for entering the reminder message
     */
    public JTextField getMessageField() {
        return messageField;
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
     * @brief Gets the update button
     * @return JButton The button for updating reminders
     */
    public JButton getUpdateButton() {
        return updateButton;
    }

    /**
     * @brief Gets the back button
     * @return JButton The button for navigating back
     */
    public JButton getBackButton() {
        return backButton;
    }
} 