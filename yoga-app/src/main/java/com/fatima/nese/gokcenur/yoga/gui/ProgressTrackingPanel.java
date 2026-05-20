/**
 * @file ProgressTrackingPanel.java
 * @brief Panel for tracking yoga practice progress
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import com.fatima.nese.gokcenur.yoga.DatabaseHelper;
import java.util.List;
import com.fatima.nese.gokcenur.yoga.Session;
import javax.swing.DefaultListModel;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import java.awt.BasicStroke;

/**
 * @class ProgressTrackingPanel
 * @brief A panel that provides functionality for tracking yoga practice progress
 * 
 * This panel allows users to view their practice history and add notes to sessions.
 * It includes a list of past sessions, a note-taking area, and navigation buttons.
 * The panel also features a decorative progress icon at the top.
 */
public class ProgressTrackingPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private JList<Session> sessionList;
    private JTextArea noteArea;
    private JButton saveNoteButton;
    private JButton backButton;
    private DefaultListModel<Session> sessionListModel;
    private YogaAppGUI parent;
    private Image progressIcon = null;

    /**
     * @brief Constructor for ProgressTrackingPanel
     * 
     * Initializes the progress tracking panel with a progress icon,
     * session history list, note-taking area, and navigation buttons.
     * Sets up the layout and event handlers for all interactive components.
     */
    public ProgressTrackingPanel() {
        try {
            setLayout(new BorderLayout(10, 10));
            setOpaque(false);

            // Resmi güvenli şekilde yükle (sadeleştirilmiş dosya adıyla)
            try {
                java.net.URL imgUrl = getClass().getResource("/figma/YogaPoseLibrary13.png");
                if (imgUrl != null) {
                    progressIcon = new ImageIcon(imgUrl).getImage().getScaledInstance(-1, 120, Image.SCALE_SMOOTH);
                }
            } catch (Exception e) {
                progressIcon = null;
            }

            // Note+Pen icon at the top
            JPanel iconPanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    if (progressIcon != null) {
                        int panelWidth = getWidth();
                        int imgWidth = progressIcon.getWidth(null);
                        int imgHeight = progressIcon.getHeight(null);
                        int x = (panelWidth - imgWidth) / 2;
                        int y = 0;
                        g.drawImage(progressIcon, x, y, this);
                    }
                }
            };
            iconPanel.setOpaque(false);
            iconPanel.setPreferredSize(new Dimension(180, 120));
            add(iconPanel, BorderLayout.NORTH);

            // Main content panel
            JPanel contentPanel = new JPanel(new GridLayout(1, 2, 10, 10));
            contentPanel.setOpaque(false);

            // Left: Practice History
            JPanel leftPanel = new JPanel(new BorderLayout()) {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    g.setColor(new Color(255, 230, 236)); // #FFE6EC
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            };
            leftPanel.setOpaque(false);
            JLabel historyLabel = new JLabel("Practice History", SwingConstants.CENTER);
            historyLabel.setFont(new Font("Arial", Font.BOLD, 15));
            leftPanel.add(historyLabel, BorderLayout.NORTH);
            sessionListModel = new DefaultListModel<>();
            sessionList = new JList<>(sessionListModel);
            sessionList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            JScrollPane sessionScroll = new JScrollPane(sessionList);
            sessionScroll.getViewport().setBackground(new Color(255, 230, 236)); // #FFE6EC
            leftPanel.add(sessionScroll, BorderLayout.CENTER);
            contentPanel.add(leftPanel);

            // Right: Session Note
            JPanel notePanel = new JPanel(new BorderLayout(5, 5)) {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    g.setColor(new Color(255, 230, 236)); // #FFE6EC
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            };
            notePanel.setOpaque(false);
            notePanel.add(new JLabel("Session Note:"), BorderLayout.NORTH);
            noteArea = new JTextArea();
            noteArea.setLineWrap(true);
            noteArea.setWrapStyleWord(true);
            JScrollPane noteScroll = new JScrollPane(noteArea);
            noteScroll.getViewport().setBackground(new Color(255, 230, 236)); // #FFE6EC
            notePanel.add(noteScroll, BorderLayout.CENTER);
            saveNoteButton = new JButton("Save Note");
            saveNoteButton.setBackground(new Color(177, 122, 91)); // #B17A5B
            saveNoteButton.setForeground(Color.WHITE);
            saveNoteButton.setFocusPainted(false);
            notePanel.add(saveNoteButton, BorderLayout.SOUTH);
            contentPanel.add(notePanel);

            add(contentPanel, BorderLayout.CENTER);

            // Bottom: Back button
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
            backButton = new JButton("Back to Main Menu");
            backButton.setBackground(new Color(177, 122, 91)); // #B17A5B
            backButton.setForeground(Color.WHITE);
            backButton.setFocusPainted(false);
            buttonPanel.add(backButton);
            add(buttonPanel, BorderLayout.SOUTH);

            // List selection listener: load note for selected session
            sessionList.addListSelectionListener(e -> {
                Session selected = sessionList.getSelectedValue();
                if (selected != null) {
                    String note = DatabaseHelper.getSessionProgressNote(selected.getId(), DatabaseHelper.getCurrentUser());
                    noteArea.setText(note != null ? note : "");
                } else {
                    noteArea.setText("");
                }
            });

            // Save note button
            saveNoteButton.addActionListener(e -> {
                Session selectedSession = sessionList.getSelectedValue();
                if (selectedSession == null) {
                    JOptionPane.showMessageDialog(this, "Please select a session first.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String note = JOptionPane.showInputDialog(this, "Enter the note for this session:");
                if (note != null) {
                    boolean success = DatabaseHelper.saveOrUpdateSessionProgressNote(DatabaseHelper.getCurrentUser(), selectedSession.getId(), note);
                    if (success) {
                        JOptionPane.showMessageDialog(this, "Note saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        noteArea.setText(note);
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to save note.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

            // Back button
            backButton.addActionListener(e -> {
                if (parent != null) parent.showMainMenuPanel();
            });

            try {
                refreshSessionList();
            } catch (Exception e) {
                // WindowBuilder için hata bastır
            }
        } catch (Exception e) {
            // WindowBuilder için tüm constructor hatalarını yut
        }
    }

    /**
     * @brief Paints the panel with a white background
     * @param g The Graphics context
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Set background to pure white
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, getWidth(), getHeight());
    }

    /**
     * @brief Refreshes the list of practice sessions from the database
     * 
     * Clears the current list and loads the user's practice sessions
     * from the database.
     */
    public void refreshSessionList() {
        sessionListModel.clear();
        String username = DatabaseHelper.getCurrentUser();
        List<Session> sessions = DatabaseHelper.getUserSessions(username);
        for (Session s : sessions) {
            sessionListModel.addElement(s);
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
} 