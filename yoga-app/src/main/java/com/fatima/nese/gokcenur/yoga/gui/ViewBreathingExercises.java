/**
 * @file ViewBreathingExercises.java
 * @brief Panel for viewing breathing exercises
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;

/**
 * @class ViewBreathingExercises
 * @brief A panel that displays breathing exercises in a table format
 * 
 * This panel shows a table of breathing exercises with their names,
 * descriptions, and durations. It includes a back button for navigation.
 */
public class ViewBreathingExercises extends JPanel {
    private static final long serialVersionUID = 1L;
    private JTable exercisesTable;
    private JButton backButton;

    /**
     * @brief Constructor for ViewBreathingExercises
     * 
     * Initializes the panel with a table for displaying breathing exercises
     * and a back button. Sets up the layout and table columns.
     */
    public ViewBreathingExercises() {
        setLayout(new BorderLayout());

        // Table setup
        String[] columnNames = {"Exercise Name", "Description", "Duration"};
        Object[][] data = {}; // Empty data for now
        exercisesTable = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(exercisesTable);
        add(scrollPane, BorderLayout.CENTER);

        // Back Button
        JPanel buttonPanel = new JPanel();
        backButton = new JButton("Back");
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * @brief Gets the exercises table
     * @return JTable The table component displaying breathing exercises
     */
    public JTable getExercisesTable() {
        return exercisesTable;
    }

    /**
     * @brief Gets the back button
     * @return JButton The back button component
     */
    public JButton getBackButton() {
        return backButton;
    }
} 