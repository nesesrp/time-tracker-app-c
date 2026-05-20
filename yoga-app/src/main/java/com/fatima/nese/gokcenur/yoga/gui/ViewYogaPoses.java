/**
 * @file ViewYogaPoses.java
 * @brief Panel for viewing and managing yoga poses
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;
import com.fatima.nese.gokcenur.yoga.DatabaseHelper;
import com.fatima.nese.gokcenur.yoga.YogaPose;

/**
 * @class ViewYogaPoses
 * @brief A panel that provides functionality for viewing and managing yoga poses
 * 
 * This panel displays a list of yoga poses with their descriptions and allows
 * users to add, update, and delete poses. It includes decorative images and
 * a modern UI layout.
 */
public class ViewYogaPoses extends JPanel {
    private static final long serialVersionUID = 1L;
    private JList<YogaPose> poseList;
    private JTextArea descriptionArea;
    private JButton addButton, updateButton, deleteButton, backButton;
    private DefaultListModel<YogaPose> listModel;
    private JTextField nameField;
    private List<YogaPose> poses;
    private Image progressIcon = null;
    private Image leftStone, rightStone, centerBanner;

    /**
     * @brief Constructor for ViewYogaPoses
     * 
     * Initializes the panel with a list of yoga poses, description area,
     * and buttons for managing poses. Sets up the layout and event handlers
     * for all interactive components.
     */
    public ViewYogaPoses() {
        setLayout(new BorderLayout(10, 10));
        poses = new ArrayList<>();
        
        // Initialize components
        listModel = new DefaultListModel<>();
        poseList = new JList<>(listModel);
        nameField = new JTextField(20);
        descriptionArea = new JTextArea(5, 20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        
        // Create buttons
        backButton = new JButton("Back");
        addButton = new JButton("Add Pose");
        updateButton = new JButton("Update Pose");
        deleteButton = new JButton("Delete Pose");

        // List and description panel
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        JScrollPane listScroll = new JScrollPane(poseList);
        centerPanel.add(listScroll);

        JScrollPane descScroll = new JScrollPane(descriptionArea);
        centerPanel.add(descScroll);

        add(centerPanel, BorderLayout.CENTER);

        // Title
        JLabel titleLabel = new JLabel("Yoga Pose Library", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(titleLabel, BorderLayout.NORTH);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // List selection listener
        poseList.addListSelectionListener(e -> {
            YogaPose pose = poseList.getSelectedValue();
            if (pose != null) {
                descriptionArea.setText(pose.getDescription());
            } else {
                descriptionArea.setText("");
            }
        });

        // Add Pose
        addButton.addActionListener(e -> {
            addPose();
        });

        // Update Pose
        updateButton.addActionListener(e -> {
            updatePose();
        });

        // Delete Pose
        deleteButton.addActionListener(e -> {
            deletePose();
        });

        // Back button (should be handled by parent)
        // backButton.addActionListener(...)

        try {
            refreshPoseList();
        } catch (Exception e) {
            // WindowBuilder için hata bastır
        }

        // Görselleri güvenli şekilde yükle
        try {
            java.net.URL imgUrl = getClass().getResource("/figma/StoneLeft.png");
            if (imgUrl != null) {
                leftStone = new ImageIcon(imgUrl).getImage();
            }
        } catch (Exception e) {
            leftStone = null;
        }
        try {
            java.net.URL imgUrl = getClass().getResource("/figma/StoneRight.png");
            if (imgUrl != null) {
                rightStone = new ImageIcon(imgUrl).getImage();
            }
        } catch (Exception e) {
            rightStone = null;
        }
        try {
            java.net.URL imgUrl = getClass().getResource("/figma/FindYourBalance.png");
            if (imgUrl != null) {
                centerBanner = new ImageIcon(imgUrl).getImage();
            }
        } catch (Exception e) {
            centerBanner = null;
        }
    }

    /**
     * @brief Paints the panel with decorative images
     * @param g The Graphics context
     */
    @Override
	public void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Sol taş
        if (leftStone != null) {
            g.drawImage(leftStone, 10, getHeight() - leftStone.getHeight(null) - 10, this);
        }
        // Sağ taş
        if (rightStone != null) {
            g.drawImage(rightStone, getWidth() - rightStone.getWidth(null) - 10, getHeight() - rightStone.getHeight(null) - 10, this);
        }
        // Ortadaki banner
        if (centerBanner != null) {
            int x = (getWidth() - centerBanner.getWidth(null)) / 2;
            g.drawImage(centerBanner, x, 10, this);
        }
    }

    /**
     * @brief Refreshes the list of yoga poses from the database
     * 
     * Clears the current list and loads all yoga poses from the database.
     */
    private void refreshPoseList() {
        try {
            listModel.clear();
            List<YogaPose> poses = DatabaseHelper.getAllYogaPoses();
            if (poses != null) {
                for (YogaPose pose : poses) {
                    listModel.addElement(pose);
                }
            }
            descriptionArea.setText("");
        } catch (Exception e) {
            // WindowBuilder veya tasarım modunda hata olursa yut
        }
    }

    /**
     * @brief Adds a new yoga pose to the database
     * 
     * Validates input fields and adds the pose if all validations pass.
     * Refreshes the list and clears fields upon successful addition.
     */
    private void addPose() {
        String name = nameField.getText().trim();
        String description = descriptionArea.getText().trim();
        
        if (name.isEmpty() || description.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields");
            return;
        }
        
        if (DatabaseHelper.addPose(DatabaseHelper.getCurrentUser(), name, description)) {
            JOptionPane.showMessageDialog(this, "Pose added successfully");
            refreshPoseList();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add pose");
        }
    }

    /**
     * @brief Updates an existing yoga pose in the database
     * 
     * Validates input fields and updates the selected pose if all validations pass.
     * Refreshes the list and clears fields upon successful update.
     */
    private void updatePose() {
        int selectedIndex = poseList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select a pose to update");
            return;
        }
        
        String name = nameField.getText().trim();
        String description = descriptionArea.getText().trim();
        
        if (name.isEmpty() || description.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields");
            return;
        }
        
        YogaPose selectedPose = poses.get(selectedIndex);
        if (DatabaseHelper.updatePose(selectedPose.getId(), DatabaseHelper.getCurrentUser(), name, description)) {
            JOptionPane.showMessageDialog(this, "Pose updated successfully");
            refreshPoseList();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update pose");
        }
    }

    /**
     * @brief Deletes a yoga pose from the database
     * 
     * Prompts for confirmation before deleting the selected pose.
     * Refreshes the list and clears fields upon successful deletion.
     */
    private void deletePose() {
        int selectedIndex = poseList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select a pose to delete");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this pose?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            YogaPose selectedPose = poses.get(selectedIndex);
            if (DatabaseHelper.deletePose(selectedPose.getId(), DatabaseHelper.getCurrentUser())) {
                JOptionPane.showMessageDialog(this, "Pose deleted successfully");
                refreshPoseList();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete pose");
            }
        }
    }

    /**
     * @brief Clears all input fields
     * 
     * Resets the name field and description area to empty strings.
     */
    private void clearFields() {
        nameField.setText("");
        descriptionArea.setText("");
    }

    /**
     * @brief Gets the back button
     * @return JButton The back button component
     */
    public JButton getBackButton() {
        return backButton;
    }
} 