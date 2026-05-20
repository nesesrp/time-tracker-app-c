/**
 * @file ReminderPanel.java
 * @brief Panel for managing yoga practice reminders
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import com.fatima.nese.gokcenur.yoga.DatabaseHelper;
import com.fatima.nese.gokcenur.yoga.Reminder;
import java.util.List;
import javax.swing.border.EmptyBorder;
import java.awt.BasicStroke;

/**
 * @class ReminderPanel
 * @brief A panel that provides functionality for managing yoga practice reminders
 * 
 * This panel allows users to create, view, update, and delete reminders for their yoga practice.
 * It includes a visual bell icon, a list of reminders, and buttons for managing reminders.
 */
public class ReminderPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private JList<Reminder> reminderList;
    private JButton addReminderButton;
    private JButton deleteReminderButton;
    private JButton backButton;
    private JButton updateReminderButton;
    private YogaAppGUI parent;
    private DefaultListModel<Reminder> listModel;

    /**
     * @brief Constructor for ReminderPanel
     * 
     * Initializes the panel with a bell icon, reminder list, and management buttons.
     * Sets up the layout and event handlers for all interactive components.
     */
    public ReminderPanel() {
        setLayout(new BorderLayout());
        setOpaque(false);

        // Overlay panel for content
        JPanel overlay = new JPanel();
        overlay.setOpaque(false);
        overlay.setLayout(new BoxLayout(overlay, BoxLayout.Y_AXIS));

        // Bell icon at the top
        JPanel bellPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int cx = getWidth() / 2;
                int cy = 32;
                // Bell body
                g2.setColor(new Color(190, 150, 110));
                g2.fillArc(cx - 28, cy - 20, 56, 40, 0, 180);
                // Bell clapper
                g2.setColor(new Color(170, 120, 80));
                g2.fillOval(cx - 6, cy + 12, 12, 12);
                // Bell handle
                g2.setStroke(new BasicStroke(4f));
                g2.setColor(new Color(120, 160, 100));
                g2.drawLine(cx, cy - 20, cx, cy - 32);
            }
        };
        bellPanel.setOpaque(false);
        bellPanel.setPreferredSize(new Dimension(120, 60));
        overlay.add(bellPanel);

        // Title
        JLabel titleLabel = new JLabel("Reminders", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 36));
        titleLabel.setForeground(new Color(60, 40, 30));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(new EmptyBorder(10, 0, 20, 0));
        overlay.add(titleLabel);

        // Reminder list
        JPanel listPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(203, 215, 185)); // #CBD7B9
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        listPanel.setOpaque(false);
        listPanel.add(new JLabel("Your Reminders:"), BorderLayout.NORTH);
        
        listModel = new DefaultListModel<>();
        reminderList = new JList<>(listModel);
        reminderList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(reminderList);
        scrollPane.getViewport().setBackground(new Color(203, 215, 185)); // #CBD7B9
        listPanel.add(scrollPane, BorderLayout.CENTER);
        overlay.add(listPanel);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setOpaque(false);
        Color btnColor = new Color(177, 122, 91); // #B17A5B
        
        addReminderButton = new JButton("Add Reminder");
        addReminderButton.setBackground(btnColor);
        addReminderButton.setForeground(Color.WHITE);
        addReminderButton.setFocusPainted(false);
        
        updateReminderButton = new JButton("Update Reminder");
        updateReminderButton.setBackground(btnColor);
        updateReminderButton.setForeground(Color.WHITE);
        updateReminderButton.setFocusPainted(false);
        
        deleteReminderButton = new JButton("Delete Reminder");
        deleteReminderButton.setBackground(btnColor);
        deleteReminderButton.setForeground(Color.WHITE);
        deleteReminderButton.setFocusPainted(false);
        
        backButton = new JButton("Back to Main Menu");
        backButton.setBackground(btnColor);
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        
        buttonPanel.add(addReminderButton);
        buttonPanel.add(updateReminderButton);
        buttonPanel.add(deleteReminderButton);
        buttonPanel.add(backButton);
        
        overlay.add(buttonPanel);
        add(overlay);

        // Add Reminder
        addReminderButton.addActionListener(e -> handleAddReminder());

        // Update Reminder
        updateReminderButton.addActionListener(e -> handleUpdateReminder());

        // Delete Reminder
        deleteReminderButton.addActionListener(e -> handleDeleteReminder());

        // Back button
        backButton.addActionListener(e -> {
            if (parent != null) parent.showMainMenuPanel();
        });

        // refreshReminderList'i try-catch ile sarmala
        try {
            refreshReminderList();
        } catch (Exception e) {
            // WindowBuilder veya tasarım modunda hata olursa yut
        }
    }

    /**
     * @brief Refreshes the list of reminders from the database
     * 
     * Clears the current list and loads the user's reminders from the database.
     * Handles any exceptions that might occur during the refresh operation.
     */
    private void refreshReminderList() {
        try {
            listModel.clear();
            String username = DatabaseHelper.getCurrentUser();
            List<Reminder> reminders = DatabaseHelper.getUserReminders(username);
            for (Reminder reminder : reminders) {
                listModel.addElement(reminder);
            }
            System.out.println("Current user: " + username);
            System.out.println("Loaded reminders: " + reminders.size());
        } catch (Exception e) {
            // WindowBuilder veya tasarım modunda hata olursa yut
        }
    }

    /**
     * @brief Handles the creation of a new reminder
     * 
     * Shows a dialog for entering reminder details and saves the new reminder to the database.
     * Validates input and provides feedback on the operation's success or failure.
     */
    private void handleAddReminder() {
        JTextField messageField = new JTextField(20);
        JSpinner dateSpinner = new JSpinner(new SpinnerDateModel());
        dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "MM/dd/yyyy"));
        JSpinner timeSpinner = new JSpinner(new SpinnerDateModel());
        timeSpinner.setEditor(new JSpinner.DateEditor(timeSpinner, "HH:mm"));

        JPanel panel = new JPanel(new GridLayout(0, 2));
        panel.add(new JLabel("Message:"));
        panel.add(messageField);
        panel.add(new JLabel("Date:"));
        panel.add(dateSpinner);
        panel.add(new JLabel("Time:"));
        panel.add(timeSpinner);

        int result = JOptionPane.showConfirmDialog(this, panel, "Add New Reminder",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String message = messageField.getText();
            Date date = (Date) dateSpinner.getValue();
            Date time = (Date) timeSpinner.getValue();

            if (message.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a message", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Convert Date to LocalDate and LocalTime
            LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalTime localTime = time.toInstant().atZone(ZoneId.systemDefault()).toLocalTime();

            boolean success = DatabaseHelper.addReminder(message, localDate, localTime);
            if (success) {
                refreshReminderList();
                JOptionPane.showMessageDialog(this, "Reminder added successfully!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add reminder", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * @brief Handles the deletion of a selected reminder
     * 
     * Confirms the deletion with the user and removes the reminder from the database.
     * Provides feedback on the operation's success or failure.
     */
    private void handleDeleteReminder() {
        Reminder selected = reminderList.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select a reminder to delete.", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String reminderId = selected.getId();
        System.out.println("Selected reminder ID for deletion: " + reminderId);
        System.out.println("Selected reminder message: " + selected.getMessage());
        System.out.println("Current user: " + DatabaseHelper.getCurrentUser());

        if (reminderId == null || reminderId.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Invalid reminder ID. Cannot delete.", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this reminder?", 
            "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = DatabaseHelper.deleteReminder(reminderId);
            System.out.println("Delete operation result: " + success);
            if (success) {
                refreshReminderList();
                JOptionPane.showMessageDialog(this, "Reminder deleted successfully!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete reminder.", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * @brief Handles the update of a selected reminder
     * 
     * Shows a dialog for modifying the selected reminder's details.
     * Updates the reminder in the database and refreshes the list.
     */
    private void handleUpdateReminder() {
        Reminder selected = reminderList.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select a reminder to update.", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        System.out.println("Selected reminder ID for update: " + selected.getId());
        System.out.println("Selected reminder message: " + selected.getMessage());
        System.out.println("Current user: " + DatabaseHelper.getCurrentUser());

        JTextField messageField = new JTextField(selected.getMessage(), 20);
        JSpinner dateSpinner = new JSpinner(new SpinnerDateModel());
        dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "MM/dd/yyyy"));
        JSpinner timeSpinner = new JSpinner(new SpinnerDateModel());
        timeSpinner.setEditor(new JSpinner.DateEditor(timeSpinner, "HH:mm"));

        // Set current values
        LocalDate currentDate = selected.getDate();
        LocalTime currentTime = selected.getTime();
        java.util.Date dateValue = java.util.Date.from(currentDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        java.util.Date timeValue = java.util.Date.from(currentTime.atDate(LocalDate.of(1970,1,1)).atZone(ZoneId.systemDefault()).toInstant());
        dateSpinner.setValue(dateValue);
        timeSpinner.setValue(timeValue);

        JPanel panel = new JPanel(new GridLayout(0, 2));
        panel.add(new JLabel("Message:"));
        panel.add(messageField);
        panel.add(new JLabel("Date:"));
        panel.add(dateSpinner);
        panel.add(new JLabel("Time:"));
        panel.add(timeSpinner);

        int result = JOptionPane.showConfirmDialog(this, panel, "Update Reminder",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String message = messageField.getText();
            java.util.Date date = (java.util.Date) dateSpinner.getValue();
            java.util.Date time = (java.util.Date) timeSpinner.getValue();

            if (message.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a message", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Convert Date to LocalDate and LocalTime
            LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalTime localTime = time.toInstant().atZone(ZoneId.systemDefault()).toLocalTime();

            boolean success = DatabaseHelper.updateReminder(
                selected.getId(), message, localDate, localTime);
            System.out.println("Update operation result: " + success);
            if (success) {
                refreshReminderList();
                JOptionPane.showMessageDialog(this, "Reminder updated successfully!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update reminder.", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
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
     * @brief Gets the create reminder button
     * @return JButton The create reminder button component
     */
    public JButton getCreateReminderButton() {
        return addReminderButton;
    }

    /**
     * @brief Gets the view reminders button
     * @return JButton The view reminders button component
     */
    public JButton getViewRemindersButton() {
        return addReminderButton;
    }

    /**
     * @brief Gets the delete reminder button
     * @return JButton The delete reminder button component
     */
    public JButton getDeleteReminderButton() {
        return deleteReminderButton;
    }
} 