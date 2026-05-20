/**
 * @file ViewImprovements.java
 * @brief Panel for viewing practice improvements
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;

/**
 * @class ViewImprovements
 * @brief A panel that displays the user's practice improvements in a table format
 * 
 * This panel shows a table of improvements with their progress levels and notes.
 * It includes a back button for navigation.
 */
public class ViewImprovements extends JPanel {
    private static final long serialVersionUID = 1L;
    private JTable improvementsTable;
    private JButton backButton;

    /**
     * @brief Constructor for ViewImprovements
     * 
     * Initializes the panel with a table for displaying improvements
     * and a back button. Sets up the layout and table columns.
     */
    public ViewImprovements() {
        setLayout(new BorderLayout());

        // Table setup
        String[] columnNames = {"Improvement", "Progress", "Notes"};
        Object[][] data = {}; // Empty data for now
        improvementsTable = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(improvementsTable);
        add(scrollPane, BorderLayout.CENTER);

        // Back Button
        JPanel buttonPanel = new JPanel();
        backButton = new JButton("Back");
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * @brief Gets the improvements table
     * @return JTable The table component displaying improvements
     */
    public JTable getImprovementsTable() {
        return improvementsTable;
    }

    /**
     * @brief Gets the back button
     * @return JButton The back button component
     */
    public JButton getBackButton() {
        return backButton;
    }
} 