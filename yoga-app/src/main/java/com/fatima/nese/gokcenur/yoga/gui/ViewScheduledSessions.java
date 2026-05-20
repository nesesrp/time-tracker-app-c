/**
 * @file ViewScheduledSessions.java
 * @brief Panel for viewing scheduled sessions
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;

/**
 * @class ViewScheduledSessions
 * @brief A panel that displays scheduled sessions in a table format
 * 
 * This panel shows a table of scheduled sessions with their types,
 * dates, times, and durations. It includes a back button for navigation.
 */
public class ViewScheduledSessions extends JPanel {
    private static final long serialVersionUID = 1L;
    private JTable sessionsTable;
    private JButton backButton;

    /**
     * @brief Constructor for ViewScheduledSessions
     * 
     * Initializes the panel with a table for displaying scheduled sessions
     * and a back button. Sets up the layout and table columns.
     */
    public ViewScheduledSessions() {
        setLayout(new BorderLayout());

        // Table setup
        String[] columnNames = {"Session Type", "Date", "Time", "Duration"};
        Object[][] data = {}; // Empty data for now
        sessionsTable = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(sessionsTable);
        add(scrollPane, BorderLayout.CENTER);

        // Back Button
        JPanel buttonPanel = new JPanel();
        backButton = new JButton("Back");
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * @brief Gets the sessions table
     * @return JTable The table component displaying scheduled sessions
     */
    public JTable getSessionsTable() {
        return sessionsTable;
    }

    /**
     * @brief Gets the back button
     * @return JButton The back button component
     */
    public JButton getBackButton() {
        return backButton;
    }
} 