/**
 * @file ViewMeditationTechniques.java
 * @brief Panel for viewing meditation techniques
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;

/**
 * @class ViewMeditationTechniques
 * @brief A panel that displays meditation techniques in a table format
 * 
 * This panel shows a table of meditation techniques with their names,
 * descriptions, and durations. It includes a back button for navigation.
 */
public class ViewMeditationTechniques extends JPanel {
    private static final long serialVersionUID = 1L;
    private JTable techniquesTable;
    private JButton backButton;

    /**
     * @brief Constructor for ViewMeditationTechniques
     * 
     * Initializes the panel with a table for displaying meditation techniques
     * and a back button. Sets up the layout and table columns.
     */
    public ViewMeditationTechniques() {
        setLayout(new BorderLayout());

        // Table setup
        String[] columnNames = {"Technique Name", "Description", "Duration"};
        Object[][] data = {}; // Empty data for now
        techniquesTable = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(techniquesTable);
        add(scrollPane, BorderLayout.CENTER);

        // Back Button
        JPanel buttonPanel = new JPanel();
        backButton = new JButton("Back");
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * @brief Gets the techniques table
     * @return JTable The table component displaying meditation techniques
     */
    public JTable getTechniquesTable() {
        return techniquesTable;
    }

    /**
     * @brief Gets the back button
     * @return JButton The back button component
     */
    public JButton getBackButton() {
        return backButton;
    }
} 