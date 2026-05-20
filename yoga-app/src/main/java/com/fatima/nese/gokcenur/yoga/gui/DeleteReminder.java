/**
 * @file DeleteReminder.java
 * @brief Panel for deleting reminders
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;
import com.fatima.nese.gokcenur.yoga.DatabaseHelper;
import com.fatima.nese.gokcenur.yoga.Reminder;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

/**
 * @class DeleteReminder
 * @brief A panel that provides functionality for deleting reminders
 * 
 * This panel displays a dropdown list of existing reminders and allows
 * users to select and delete them. It includes confirmation dialogs
 * and error handling for the deletion process.
 */
public class DeleteReminder extends JPanel {
    private static final long serialVersionUID = 1L;
    private JComboBox<String> reminderComboBox;
    private JButton deleteButton;
    private JButton backButton;
    private Map<String, String> reminderMap;

    /**
     * @brief Constructor for DeleteReminder
     * 
     * Initializes the panel with a dropdown for selecting reminders
     * and buttons for deletion and navigation. Sets up the layout
     * and loads existing reminders from the database.
     */
    public DeleteReminder() {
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
        add(reminderComboBox, gbc);

        // Delete Button
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        deleteButton = new JButton("Delete Reminder");
        deleteButton.addActionListener(e -> handleDeleteReminder());
        add(deleteButton, gbc);

        // Back Button
        gbc.gridy = 2;
        backButton = new JButton("Back");
        add(backButton, gbc);

        // Initial load of reminders
        try {
            loadReminders();
        } catch (Exception e) {
            // WindowBuilder için hata bastır
        }
    }

    /**
     * @brief Loads reminders from the database
     * 
     * Populates the dropdown list with reminders from the database
     * and maintains a mapping between display text and reminder IDs.
     */
    private void loadReminders() {
        try {
            reminderComboBox.removeAllItems();
            reminderMap.clear();
            String currentUser = DatabaseHelper.getCurrentUser();
            if (currentUser != null) {
                List<Reminder> reminders = DatabaseHelper.getUserReminders(currentUser);
                for (Reminder reminder : reminders) {
                    String id = reminder.getId();
                    String displayText = reminder.toString();
                    if (id != null && !id.isEmpty()) {
                        reminderMap.put(displayText, id);
                        reminderComboBox.addItem(displayText);
                    }
                }
            }
        } catch (Exception e) {
            // WindowBuilder veya tasarım modunda hata olursa yut
        }
    }

    /**
     * @brief Handles the reminder deletion process
     * 
     * Validates the selection, shows a confirmation dialog,
     * and deletes the selected reminder from the database.
     */
    private void handleDeleteReminder() {
        String selectedText = (String) reminderComboBox.getSelectedItem();
        if (selectedText == null || selectedText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a reminder to delete.");
            return;
        }

        String reminderId = reminderMap.get(selectedText);
        System.out.println("Selected reminder text: " + selectedText);
        System.out.println("Mapped reminder ID: " + reminderId);
        System.out.println("Current user: " + DatabaseHelper.getCurrentUser());

        if (reminderId == null) {
            JOptionPane.showMessageDialog(this, "Error: Could not find reminder ID. Please try again.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this reminder?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = DatabaseHelper.deleteReminder(reminderId);
            if (success) {
                JOptionPane.showMessageDialog(this, "Reminder deleted successfully!");
                loadReminders(); // Reload the list after deletion
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete reminder. Please try again.");
            }
        }
    }

    /**
     * @brief Gets the reminder combo box
     * @return JComboBox<String> The dropdown list of reminders
     */
    public JComboBox<String> getReminderComboBox() {
        return reminderComboBox;
    }

    /**
     * @brief Gets the delete button
     * @return JButton The button for deleting reminders
     */
    public JButton getDeleteButton() {
        return deleteButton;
    }

    /**
     * @brief Gets the back button
     * @return JButton The button for navigating back
     */
    public JButton getBackButton() {
        return backButton;
    }
} 