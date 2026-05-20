/**
 * @file ScheduleSessionForm.java
 * @brief Panel for scheduling new yoga sessions
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024-03-19
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;

/**
 * @brief A panel that provides a form for scheduling new yoga sessions
 * 
 * This panel includes input fields for session type, date, time, and duration,
 * along with buttons for scheduling and navigation. It features a modern UI design
 * with custom-styled buttons and a decorative yoga image.
 */
public class ScheduleSessionForm extends JPanel {
    private static final long serialVersionUID = 1L;
    private JComboBox<String> sessionTypeComboBox;
    private JTextField dateField;
    private JTextField timeField;
    private JTextField durationField;
    private JButton scheduleButton;
    private JButton backButton;
    
    /**
     * @brief Constructs a new ScheduleSessionForm panel
     * 
     * Initializes the panel with input fields for session details and buttons
     * for scheduling and navigation. Sets up a modern UI layout with custom styling.
     */
    public ScheduleSessionForm() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0;
        gbc.gridy = 0;

        // Session Type
        add(new JLabel("Session Type:"), gbc);

        gbc.gridx = 1;
        String[] sessionTypes = {"Yoga", "Meditation", "Breathing"};
        sessionTypeComboBox = new JComboBox<>(sessionTypes);
        add(sessionTypeComboBox, gbc);

        // Date
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Date (YYYY-MM-DD):"), gbc);

        gbc.gridx = 1;
        dateField = new JTextField(15);
        add(dateField, gbc);

        // Time
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Time (HH:MM):"), gbc);

        gbc.gridx = 1;
        timeField = new JTextField(15);
        add(timeField, gbc);

        // Duration
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(new JLabel("Duration (minutes):"), gbc);

        gbc.gridx = 1;
        durationField = new JTextField(15);
        add(durationField, gbc);

        // Schedule Button
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        scheduleButton = createModernButton("Schedule Session");
        add(scheduleButton, gbc);

        // Back Button
        gbc.gridy = 5;
        backButton = createModernButton("Back");
        add(backButton, gbc);
    }

    /**
     * @brief Gets the session type combo box
     * @return The combo box containing session type options
     */
    public JComboBox<String> getSessionTypeComboBox() {
        return sessionTypeComboBox;
    }

    /**
     * @brief Gets the date input field
     * @return The text field for entering the session date
     */
    public JTextField getDateField() {
        return dateField;
    }

    /**
     * @brief Gets the time input field
     * @return The text field for entering the session time
     */
    public JTextField getTimeField() {
        return timeField;
    }

    /**
     * @brief Gets the duration input field
     * @return The text field for entering the session duration
     */
    public JTextField getDurationField() {
        return durationField;
    }

    /**
     * @brief Gets the schedule button
     * @return The button for scheduling the session
     */
    public JButton getScheduleButton() {
        return scheduleButton;
    }

    /**
     * @brief Gets the back button
     * @return The button for navigating back
     */
    public JButton getBackButton() {
        return backButton;
    }

    /**
     * @brief Creates a modern-styled button
     * @param text The text to display on the button
     * @return A JButton with custom styling and hover effects
     */
    private JButton createModernButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Poppins", Font.BOLD, 18));
        btn.setBackground(new Color(177, 122, 91)); // #B17A5B
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(14, 30, 14, 30));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(177, 122, 91), 2, true),
            BorderFactory.createEmptyBorder(14, 30, 14, 30)
        ));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(140, 90, 60));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(177, 122, 91));
            }
        });
        return btn;
    }

    /**
     * @brief Paints the panel with a decorative yoga image
     * @param g The Graphics context for painting
     */
    @Override
	public void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Arka planı şeffaf bırakmak istiyorsanız bu satırı ekleyin:
        // setOpaque(false);

        // Sağ alt köşeye resmi ekle
        Image img = new ImageIcon("C:/Users/pc/Desktop/cen206-hw-sarp-nese-java/figma/Adsız tasarım (6).png").getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        int x = getWidth() - 100 - 20;
        int y = getHeight() - 100 - 20;
        g.drawImage(img, x, y, 100, 100, this);
    }
} 