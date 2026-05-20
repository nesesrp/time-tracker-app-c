/**
 * @file ButtonEditor.java
 * @brief Custom cell editor for table buttons
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import javax.swing.table.TableCellEditor;
import java.awt.*;
import java.awt.event.*;

/**
 * @class ButtonEditor
 * @brief A custom cell editor that renders buttons in table cells
 * 
 * This class extends DefaultCellEditor to provide button functionality
 * in table cells. It supports both edit and delete operations through
 * different handlers.
 */
public class ButtonEditor extends DefaultCellEditor {
    private static final long serialVersionUID = 2L;
    private JButton button;
    private String label;
    private boolean isPushed;
    private Object handler;
    private int row;

    /**
     * @brief Constructor for ButtonEditor
     * @param label The text to display on the button
     * @param handler The object that will handle button actions
     */
    public ButtonEditor(String label, Object handler) {
        super(new JTextField());
        this.label = label;
        this.handler = handler;
        button = new JButton(label);
        button.setOpaque(true);
        button.addActionListener(e -> fireEditingStopped());
    }

    /**
     * @brief Gets the component to be used for editing
     * @param table The table being edited
     * @param value The value of the cell
     * @param isSelected Whether the cell is selected
     * @param row The row index of the cell
     * @param column The column index of the cell
     * @return Component The button component for editing
     */
    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        this.row = row;
        isPushed = true;
        return button;
    }

    /**
     * @brief Gets the value of the cell editor
     * @return Object The label of the button
     */
    @Override
    public Object getCellEditorValue() {
        if (isPushed) {
            if (handler instanceof SessionSchedulingPanelHandleEdit) {
                ((SessionSchedulingPanelHandleEdit) handler).handleEditSession(row);
            } else if (handler instanceof SessionSchedulingPanelHandleDelete) {
                ((SessionSchedulingPanelHandleDelete) handler).handleDeleteSession(row);
            }
        }
        isPushed = false;
        return label;
    }

    /**
     * @brief Stops the cell editing process
     * @return boolean True if editing was stopped successfully
     */
    @Override
    public boolean stopCellEditing() {
        isPushed = false;
        return super.stopCellEditing();
    }

    /**
     * @brief Gets the current row being edited
     * @return int The row index
     */
    public int getRow() {
        return row;
    }

    /**
     * @brief Checks if the button was pushed
     * @return boolean True if the button was pushed
     */
    public boolean isPushed() {
        return isPushed;
    }
} 