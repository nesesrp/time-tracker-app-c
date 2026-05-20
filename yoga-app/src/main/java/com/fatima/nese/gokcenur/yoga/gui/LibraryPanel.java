/**
 * @file LibraryPanel.java
 * @brief Panel for managing yoga pose library
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import com.fatima.nese.gokcenur.yoga.DatabaseHelper;
import com.fatima.nese.gokcenur.yoga.YogaPose;
import javax.swing.border.EmptyBorder;
import java.awt.BasicStroke;

/**
 * @class LibraryPanel
 * @brief A panel that provides functionality for managing yoga poses
 * 
 * This panel allows users to view, add, update, and delete yoga poses.
 * It includes a list of poses, description area, and management buttons.
 * The panel also features a decorative yoga image at the top.
 */
public class LibraryPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private JList<YogaPose> poseListObj;
    private JTextArea poseDescriptionArea;
    private JButton backButton;
    private JButton viewYogaPosesButton;
    private JButton viewMeditationTechniquesButton;
    private JButton viewBreathingExercisesButton;
    private YogaAppGUI parent;
    private DefaultListModel<YogaPose> listModel;
    private JButton addButton, updateButton, deleteButton;
    private Image yogaImage = null;

    /**
     * @brief Constructor for LibraryPanel
     * 
     * Initializes the library panel with a yoga image, pose list,
     * description area, and management buttons. Sets up the layout
     * and event handlers for all interactive components.
     */
    public LibraryPanel() {
        setLayout(new BorderLayout(10, 10));
        setOpaque(false);

        // Görseli güvenli şekilde yükle
        try {
            java.net.URL imgUrl = getClass().getResource("/figma/Yoga Pose Library (6).png");
            if (imgUrl != null) {
                yogaImage = new ImageIcon(imgUrl).getImage();
            }
        } catch (Exception e) {
            yogaImage = null;
        }

        // Yoga pose icon at the top
        JPanel iconPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.WHITE);
                g.fillRect(0, 0, getWidth(), getHeight());
                if (yogaImage != null) { // NULL KONTROLÜ!
                    int panelWidth = getWidth();
                    int maxImgWidth = Math.min(panelWidth - 20, 500);
                    int imgWidth = yogaImage.getWidth(null);
                    int imgHeight = yogaImage.getHeight(null);
                    if (imgWidth > 0 && imgHeight > 0) {
                        double aspect = (double) imgHeight / imgWidth;
                        int drawWidth = maxImgWidth;
                        int drawHeight = (int) (drawWidth * aspect);
                        int x = (panelWidth - drawWidth) / 2;
                        int y = 10;
                        g.drawImage(yogaImage, x, y, drawWidth, drawHeight, this);
                    }
                }
            }
        };
        iconPanel.setOpaque(false);
        iconPanel.setPreferredSize(new Dimension(600, 180));
        add(iconPanel, BorderLayout.NORTH);

        // Main content panel
        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 10, 0)); // Remove vertical gap
        contentPanel.setPreferredSize(new Dimension(600, 420)); // Make lists taller
        
        // Pose list
        JPanel listPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(203, 215, 185)); // #CBD7B9
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        listPanel.setOpaque(false);
        listPanel.add(new JLabel("Available Poses:"), BorderLayout.NORTH);
        
        listModel = new DefaultListModel<>();
        poseListObj = new JList<>(listModel);
        poseListObj.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        poseListObj.addListSelectionListener(e -> {
            YogaPose selectedPose = poseListObj.getSelectedValue();
            if (selectedPose != null) {
                poseDescriptionArea.setText(selectedPose.getDescription());
            } else {
                poseDescriptionArea.setText("");
            }
        });
        JScrollPane listScrollPane = new JScrollPane(poseListObj);
        listScrollPane.getViewport().setBackground(new Color(203, 215, 185)); // #CBD7B9
        listPanel.add(listScrollPane, BorderLayout.CENTER);
        contentPanel.add(listPanel);

        // Description area
        JPanel descriptionPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(255, 230, 236)); // #FFE6EC
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        descriptionPanel.setOpaque(false);
        descriptionPanel.add(new JLabel("Pose Description:"), BorderLayout.NORTH);
        
        poseDescriptionArea = new JTextArea();
        poseDescriptionArea.setEditable(false);
        poseDescriptionArea.setLineWrap(true);
        poseDescriptionArea.setWrapStyleWord(true);
        
        JScrollPane descriptionScrollPane = new JScrollPane(poseDescriptionArea);
        descriptionScrollPane.getViewport().setBackground(new Color(255, 230, 236)); // #FFE6EC
        descriptionPanel.add(descriptionScrollPane, BorderLayout.CENTER);
        contentPanel.add(descriptionPanel);

        add(contentPanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        Color btnColor = new Color(177, 122, 91); // #B17A5B
        addButton = new JButton("Add Pose");
        addButton.setBackground(btnColor);
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        updateButton = new JButton("Update Pose");
        updateButton.setBackground(btnColor);
        updateButton.setForeground(Color.WHITE);
        updateButton.setFocusPainted(false);
        deleteButton = new JButton("Delete Pose");
        deleteButton.setBackground(btnColor);
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);
        backButton = new JButton("Back to Main Menu");
        backButton.setBackground(btnColor);
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Add Pose
        addButton.addActionListener(e -> {
            JTextField nameField = new JTextField(20);
            JTextArea descField = new JTextArea(5, 20);
            descField.setLineWrap(true);
            descField.setWrapStyleWord(true);
            JScrollPane descPane = new JScrollPane(descField);
            JPanel panel = new JPanel(new GridLayout(0, 1));
            panel.add(new JLabel("Pose Name:"));
            panel.add(nameField);
            panel.add(new JLabel("Description:"));
            panel.add(descPane);
            int result = JOptionPane.showConfirmDialog(this, panel, "Add New Pose", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (result == JOptionPane.OK_OPTION) {
                String name = nameField.getText().trim();
                String desc = descField.getText().trim();
                if (!name.isEmpty() && !desc.isEmpty()) {
                    String username = com.fatima.nese.gokcenur.yoga.DatabaseHelper.getCurrentUser();
                    boolean success = com.fatima.nese.gokcenur.yoga.DatabaseHelper.addPose(username, name, desc);
                    if (success) {
                        refreshPoseList();
                        JOptionPane.showMessageDialog(this, "Pose added successfully!");
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to add pose.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Update Pose
        updateButton.addActionListener(e -> {
            YogaPose selected = poseListObj.getSelectedValue();
            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Please select a pose to update.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            JTextField nameField = new JTextField(selected.getName(), 20);
            JTextArea descField = new JTextArea(selected.getDescription(), 5, 20);
            descField.setLineWrap(true);
            descField.setWrapStyleWord(true);
            JScrollPane descPane = new JScrollPane(descField);
            JPanel panel = new JPanel(new GridLayout(0, 1));
            panel.add(new JLabel("Pose Name:"));
            panel.add(nameField);
            panel.add(new JLabel("Description:"));
            panel.add(descPane);
            int result = JOptionPane.showConfirmDialog(this, panel, "Update Pose", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (result == JOptionPane.OK_OPTION) {
                String name = nameField.getText().trim();
                String desc = descField.getText().trim();
                if (!name.isEmpty() && !desc.isEmpty()) {
                    String username = com.fatima.nese.gokcenur.yoga.DatabaseHelper.getCurrentUser();
                    boolean success = com.fatima.nese.gokcenur.yoga.DatabaseHelper.updatePose(selected.getId(), username, name, desc);
                    if (success) {
                        refreshPoseList();
                        JOptionPane.showMessageDialog(this, "Pose updated successfully!");
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to update pose.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Delete Pose
        deleteButton.addActionListener(e -> {
            YogaPose selected = poseListObj.getSelectedValue();
            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Please select a pose to delete.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this pose?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                String username = com.fatima.nese.gokcenur.yoga.DatabaseHelper.getCurrentUser();
                boolean success = com.fatima.nese.gokcenur.yoga.DatabaseHelper.deletePose(selected.getId(), username);
                if (success) {
                    refreshPoseList();
                    JOptionPane.showMessageDialog(this, "Pose deleted successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete pose.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Back button (should be handled by parent)
        backButton.addActionListener(e -> {
            if (parent != null) parent.showMainMenuPanel();
        });

        try {
            refreshPoseList();
        } catch (Exception e) {
            // WindowBuilder için hata bastır
        }
        setBackground(new Color(248, 241, 230)); // #F8F1E6
    }

    private void refreshPoseList() {
        try {
            listModel.clear();
            String username = com.fatima.nese.gokcenur.yoga.DatabaseHelper.getCurrentUser();
            List<YogaPose> poses = com.fatima.nese.gokcenur.yoga.DatabaseHelper.getAllYogaPoses(username);
            for (YogaPose pose : poses) {
                listModel.addElement(pose);
            }
            poseDescriptionArea.setText("");
            System.out.println("Current user: " + username);
            System.out.println("Loaded poses: " + poses.size());
        } catch (Exception e) {
            // WindowBuilder veya tasarım modunda hata olursa yut
        }
    }

    public void setParent(YogaAppGUI parent) {
        this.parent = parent;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JButton getViewYogaPosesButton() {
        return viewYogaPosesButton;
    }

    public JButton getViewMeditationTechniquesButton() {
        return viewMeditationTechniquesButton;
    }

    public JButton getViewBreathingExercisesButton() {
        return viewBreathingExercisesButton;
    }
} 