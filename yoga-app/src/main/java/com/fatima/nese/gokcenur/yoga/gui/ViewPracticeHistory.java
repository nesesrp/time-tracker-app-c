/**
 * @file ViewPracticeHistory.java
 * @brief Panel for viewing practice history
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;

/**
 * @class ViewPracticeHistory
 * @brief A panel that displays the user's practice history in a table format
 * 
 * This panel shows a table of past practice sessions with their dates,
 * types, durations, and notes. It includes a back button for navigation.
 */
public class ViewPracticeHistory extends JPanel {
    private static final long serialVersionUID = 1L;
    private JTable historyTable;
    private JButton backButton;

    /**
     * @brief Constructor for ViewPracticeHistory
     * 
     * Initializes the panel with a table for displaying practice history
     * and a back button. Sets up the layout and table columns.
     */
    public ViewPracticeHistory() {
        setLayout(new BorderLayout());

        // Table setup
        String[] columnNames = {"Date", "Session Type", "Duration", "Notes"};
        Object[][] data = {}; // Empty data for now
        historyTable = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(historyTable);
        add(scrollPane, BorderLayout.CENTER);

        // Back Button
        JPanel buttonPanel = new JPanel();
        backButton = new JButton("Back");
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * @brief Gets the history table
     * @return JTable The table component displaying practice history
     */
    public JTable getHistoryTable() {
        return historyTable;
    }

    /**
     * @brief Gets the back button
     * @return JButton The back button component
     */
    public JButton getBackButton() {
        return backButton;
    }
} 