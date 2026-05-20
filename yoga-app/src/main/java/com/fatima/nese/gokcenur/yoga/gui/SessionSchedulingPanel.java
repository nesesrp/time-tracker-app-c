/**
 * @file SessionSchedulingPanel.java
 * @brief Panel for managing yoga session scheduling
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import com.fatima.nese.gokcenur.yoga.DatabaseHelper;
import java.util.List;
import com.fatima.nese.gokcenur.yoga.Session;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import javax.swing.table.TableCellRenderer;
import java.util.ArrayList;
import javax.swing.ListSelectionModel;
import java.util.Calendar;
import javax.swing.border.EmptyBorder;
import javax.swing.Box;

/**
 * @class SessionSchedulingPanel
 * @brief A panel that provides functionality for managing yoga sessions
 * 
 * This panel allows users to schedule, view, update, and delete yoga sessions.
 * It includes a modern UI with decorative images and interactive buttons.
 * The panel supports various session types including yoga, meditation, and breathing exercises.
 */
public class SessionSchedulingPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private YogaAppGUI parent;
    private JButton scheduleButton;
    private JButton viewButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton backButton;
    private JLabel leftImageLabel;
    private JLabel rightImageLabel;
    private JLabel titleLabel;

    /**
     * @brief Constructor for SessionSchedulingPanel
     * 
     * Initializes the panel with a modern UI design including buttons for
     * scheduling, viewing, updating, and deleting sessions. Sets up the layout
     * and event handlers for all interactive components.
     */
    public SessionSchedulingPanel() {
        setLayout(null); // Absolute layout
        setBackground(new Color(248, 241, 230));

        // Görsel boyutları
        int imageSize = 120;
        int panelWidth = 878; // Panel genişliği (gerekirse getWidth() ile dinamik alabilirsin)
        int panelHeight = 499; // Panel yüksekliği (gerekirse getHeight() ile dinamik alabilirsin)

        // 4 butonun konumları
        int buttonWidth = 250;
        int buttonHeight = 60;
        int buttonSpacing = 30;
        int buttonsTop = 170; // Butonların üstten mesafesi (daha aşağıya almak için artırabilirsin)
        int leftX = 100;
        int rightX = panelWidth - buttonWidth - 100;

        // Başlık
        titleLabel = new JLabel("Session", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Poppins", Font.BOLD, 40));
        titleLabel.setForeground(new Color(60, 40, 30));
        titleLabel.setBounds(0, 30, 864, 50); // Panel genişliğine göre ayarla
        add(titleLabel);

        // Schedule Session
        scheduleButton = createModernButton("Schedule Session");
        scheduleButton.setBounds(leftX, buttonsTop, buttonWidth, buttonHeight);
        add(scheduleButton);

        // View Sessions
        viewButton = createModernButton("View Sessions");
        viewButton.setBounds(rightX, buttonsTop, buttonWidth, buttonHeight);
        add(viewButton);

        // Update Session
        updateButton = createModernButton("Update Session");
        updateButton.setBounds(leftX, buttonsTop + buttonHeight + buttonSpacing, buttonWidth, buttonHeight);
        add(updateButton);

        // Delete Session
        deleteButton = createModernButton("Delete Session");
        deleteButton.setBounds(rightX, buttonsTop + buttonHeight + buttonSpacing, buttonWidth, buttonHeight);
        add(deleteButton);

        // Back to Main Menu (en alta, iki görselin ortasına)
        int backButtonWidth = 350;
        int backButtonHeight = 50;
        int backButtonY = panelHeight - imageSize - 30 - backButtonHeight; // Görsellerin üstüne gelsin
        int backButtonX = (panelWidth - backButtonWidth) / 2;
        backButton = new JButton("Back to Main Menu");
        backButton.setFont(new Font("SansSerif", Font.BOLD, 22));
        backButton.setBackground(new Color(140, 168, 138));
        backButton.setForeground(Color.WHITE);
        backButton.setBounds(backButtonX, backButtonY, backButtonWidth, backButtonHeight);
        add(backButton);

        // Sol alt görsel
        leftImageLabel = new JLabel(new ImageIcon(
            new ImageIcon("C:/Users/pc/Desktop/cen206-hw-sarp-nese-java/figma/Adsız tasarım (6).png")
                .getImage().getScaledInstance(imageSize, imageSize, Image.SCALE_SMOOTH)
        ));
        leftImageLabel.setBounds(20, panelHeight - imageSize - 20, imageSize, imageSize);
        add(leftImageLabel);

        // Sağ alt görsel
        rightImageLabel = new JLabel(new ImageIcon(
            new ImageIcon("C:/Users/pc/Desktop/cen206-hw-sarp-nese-java/figma/Adsız tasarım (8).png")
                .getImage().getScaledInstance(imageSize, imageSize, Image.SCALE_SMOOTH)
        ));
        rightImageLabel.setBounds(panelWidth - imageSize - 20, panelHeight - imageSize - 20, imageSize, imageSize);
        add(rightImageLabel);

        // Panel yeniden boyutlanınca her şeyin yerinde kalması için:
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                int w = getWidth();
                int h = getHeight();
                scheduleButton.setLocation(leftX, buttonsTop);
                viewButton.setLocation(w - buttonWidth - 100, buttonsTop);
                updateButton.setLocation(leftX, buttonsTop + buttonHeight + buttonSpacing);
                deleteButton.setLocation(w - buttonWidth - 100, buttonsTop + buttonHeight + buttonSpacing);
                backButton.setBounds((w - backButtonWidth) / 2, h - imageSize - 30 - backButtonHeight, backButtonWidth, backButtonHeight);
                leftImageLabel.setLocation(20, h - imageSize - 20);
                rightImageLabel.setLocation(w - imageSize - 20, h - imageSize - 20);
            }
        });

        scheduleButton.addActionListener(e -> showScheduleDialog());
        viewButton.addActionListener(e -> showViewDialog());
        updateButton.addActionListener(e -> showUpdateDialog());
        deleteButton.addActionListener(e -> showDeleteDialog());
        backButton.addActionListener(e -> {
            if (parent != null) parent.showMainMenuPanel();
        });
    }

    /**
     * @brief Paints the panel with background images and decorative elements
     * @param g The Graphics context
     */
    @Override
	public void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Draw background color
        g.setColor(new Color(248, 241, 230)); // #F8F1E6
        g.fillRect(0, 0, getWidth(), getHeight());
        
        // Draw plant image at the bottom left
        Image plantImg = new ImageIcon("C:/Users/pc/Desktop/cen206-hw-sarp-nese-java/figma/plant.png").getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        int x = 20;
        int y = getHeight() - 100 - 20;
        g.drawImage(plantImg, x, y, 100, 100, this);
        
        // Draw yoga woman image at the bottom right
        Image womanImg = new ImageIcon("C:/Users/pc/Desktop/cen206-hw-sarp-nese-java/figma/yoga-woman.png").getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        int wx = getWidth() - 120 - 20;
        int wy = getHeight() - 120 - 20;
        g.drawImage(womanImg, wx, wy, 120, 120, this);
        
        // Draw left-side image vertically centered
        Image leftImg = new ImageIcon("C:/Users/pc/Desktop/cen206-hw-sarp-nese-java/figma/Adsız tasarım.png").getImage().getScaledInstance(140, 220, Image.SCALE_SMOOTH);
        int lx = 10;
        int ly = (getHeight() - 220) / 2;
        g.drawImage(leftImg, lx, ly, 140, 220, this);
        
        // Draw Yoga Pose Library (14).png at the bottom left
        Image decoImg = new ImageIcon("C:/Users/pc/Desktop/cen206-hw-sarp-nese-java/figma/Yoga Pose Library (14).png").getImage().getScaledInstance(100, -1, Image.SCALE_SMOOTH);
        int dx = 10;
        int dy = getHeight() - decoImg.getHeight(null) - 10;
        g.drawImage(decoImg, dx, dy, this);
        
        // Draw new image at the bottom right
        Image newImg = new ImageIcon("C:/Users/pc/Desktop/cen206-hw-sarp-nese-java/figma/Adsız tasarım (6).png").getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        int nx = getWidth() - 120 - 20;
        int ny = getHeight() - 120 - 20;
        g.drawImage(newImg, nx, ny, 120, 120, this);
    }

    /**
     * @brief Performs layout of the panel components
     * 
     * Arranges all components including buttons, images, and labels
     * based on the panel's current dimensions.
     */
    @Override
    public void doLayout() {
        int panelWidth = getWidth();
        int panelHeight = getHeight();

        int imageSize = 120;
        int imageMargin = 20;

        // Görseller
        leftImageLabel.setBounds(imageMargin, panelHeight - imageSize - imageMargin, imageSize, imageSize);
        rightImageLabel.setBounds(panelWidth - imageSize - imageMargin, panelHeight - imageSize - imageMargin, imageSize, imageSize);

        // Back to Main Menu butonu
        int backButtonWidth = 350;
        int backButtonHeight = 50;
        int backButtonY = panelHeight - imageSize - imageMargin - backButtonHeight - 20; // Görsellerin hemen üstü
        int backButtonX = (panelWidth - backButtonWidth) / 2;
        backButton.setBounds(backButtonX, backButtonY, backButtonWidth, backButtonHeight);

        // 4 ana buton
        int buttonWidth = 250;
        int buttonHeight = 60;
        int buttonSpacingY = 30;
        int buttonSpacingX = 60;
        int buttonsTop = backButtonY - buttonHeight * 2 - buttonSpacingY - 30; // Back butonunun üstü
        int leftX = (panelWidth / 2) - buttonWidth - (buttonSpacingX / 2);
        int rightX = (panelWidth / 2) + (buttonSpacingX / 2);

        scheduleButton.setBounds(leftX, buttonsTop, buttonWidth, buttonHeight);
        viewButton.setBounds(rightX, buttonsTop, buttonWidth, buttonHeight);
        updateButton.setBounds(leftX, buttonsTop + buttonHeight + buttonSpacingY, buttonWidth, buttonHeight);
        deleteButton.setBounds(rightX, buttonsTop + buttonHeight + buttonSpacingY, buttonWidth, buttonHeight);

        // Başlık
        int titleHeight = 50;
        titleLabel.setBounds(0, 30, panelWidth, titleHeight);
    }

    /**
     * @brief Creates a modern-styled button with hover effects
     * @param text The text to display on the button
     * @return JButton A styled button component
     */
    private JButton createModernButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Poppins", Font.BOLD, 22));
        btn.setBackground(new Color(177, 122, 91)); // #B17A5B
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(18, 30, 18, 30));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        btn.setBorder(BorderFactory.createLineBorder(new Color(177, 122, 91), 18, true));
        btn.setContentAreaFilled(true);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(177, 122, 91), 2, true),
            BorderFactory.createEmptyBorder(18, 30, 18, 30)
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
     * @brief Sets the parent GUI component
     * @param parent The parent YogaAppGUI instance
     */
    public void setParent(YogaAppGUI parent) {
        this.parent = parent;
    }

    /**
     * @brief Gets the schedule button
     * @return JButton The schedule button component
     */
    public JButton getScheduleButton() { return scheduleButton; }

    /**
     * @brief Gets the view button
     * @return JButton The view button component
     */
    public JButton getViewButton() { return viewButton; }

    /**
     * @brief Gets the update button
     * @return JButton The update button component
     */
    public JButton getUpdateButton() { return updateButton; }

    /**
     * @brief Gets the delete button
     * @return JButton The delete button component
     */
    public JButton getDeleteButton() { return deleteButton; }

    /**
     * @brief Gets the back button
     * @return JButton The back button component
     */
    public JButton getBackButton() { return backButton; }

    /**
     * @brief Shows the schedule session dialog
     * 
     * Creates and displays a dialog for scheduling a new session.
     */
    public void showScheduleDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Schedule Session", true);
        dialog.setContentPane(new ScheduleSessionFormDialog(this));
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    /**
     * @brief Shows the view sessions dialog
     * 
     * Creates and displays a dialog for viewing existing sessions.
     */
    private void showViewDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "View Sessions", true);
        dialog.setContentPane(new ViewSessionsPanel(false, this));
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    /**
     * @brief Shows the update session dialog
     * 
     * Creates and displays a dialog for updating existing sessions.
     */
    private void showUpdateDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Update Session", true);
        dialog.setContentPane(new ViewSessionsPanel(true, this));
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    /**
     * @brief Shows the delete session dialog
     * 
     * Creates and displays a dialog for deleting existing sessions.
     */
    private void showDeleteDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Delete Session", true);
        dialog.setContentPane(new DeleteSessionPanel(this));
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
}

// ScheduleSessionFormDialog, ViewSessionsPanel, DeleteSessionPanel gibi yardımcı paneller aşağıda tanımlanacak.
// ... (Bu panelleri bir sonraki adımda ekleyeceğim) ...

// Table model for sessions
class SessionTableModel extends AbstractTableModel {
    private static final long serialVersionUID = 3L;
    // Add a mode to control which columns are shown
    public enum Mode { VIEW, UPDATE, DELETE }
    private String[] baseColumns = {"Type", "Date", "Time", "Duration", "Subtype"};
    private Mode mode = Mode.VIEW;
    private List<Session> sessions = new ArrayList<>();

    public SessionTableModel() {}
    public SessionTableModel(Mode mode) { this.mode = mode; }

    public void setSessions(List<Session> sessions) {
        this.sessions = sessions;
        fireTableDataChanged();
    }

    public Session getSessionAt(int row) {
        return sessions.get(row);
    }

    @Override
    public int getRowCount() {
        return sessions.size();
    }

    @Override
    public int getColumnCount() {
        if (mode == Mode.UPDATE || mode == Mode.DELETE) return baseColumns.length + 1;
        return baseColumns.length;
    }

    @Override
    public String getColumnName(int col) {
        if (col < baseColumns.length) return baseColumns[col];
        if (mode == Mode.UPDATE && col == baseColumns.length) return "Update";
        if (mode == Mode.DELETE && col == baseColumns.length) return "Delete";
        return "";
    }

    @Override
    public Object getValueAt(int row, int col) {
        Session s = sessions.get(row);
        if (col < baseColumns.length) {
        switch (col) {
            case 0: return s.getType();
            case 1: return s.getDate();
            case 2: return s.getTime();
            case 3: return s.getDuration();
            case 4: return s.getSubtype();
            }
        }
        if (mode == Mode.UPDATE && col == baseColumns.length) return "Update";
        if (mode == Mode.DELETE && col == baseColumns.length) return "Delete";
        return "";
    }

    @Override
    public boolean isCellEditable(int row, int col) {
        if (mode == Mode.UPDATE && col == baseColumns.length) return true;
        if (mode == Mode.DELETE && col == baseColumns.length) return true;
        return false;
    }
}

// ButtonRenderer and ButtonEditor for JTable buttons
class ButtonRenderer extends JButton implements TableCellRenderer {
    private static final long serialVersionUID = 1L;
    public ButtonRenderer(String label) {
        setText(label);
    }
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        return this;
    }
}

// Dialog for editing a session
class EditSessionDialog extends JDialog {
    private static final long serialVersionUID = 4L;
    public EditSessionDialog(Session session, SessionSchedulingPanel parentPanel) {
        setTitle("Edit Session");
        setModal(true);
        setSize(400, 300);
        setLocationRelativeTo(parentPanel);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0;
        gbc.gridy = 0;

        add(new JLabel("Session Type:"), gbc);
        gbc.gridx = 1;
        JComboBox<String> mainTypeCombo = new JComboBox<>(ScheduleSessionFormDialog.MAIN_TYPES);
        mainTypeCombo.setSelectedItem(session.getType());
        add(mainTypeCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Subtype:"), gbc);
        gbc.gridx = 1;
        JComboBox<String> subtypeCombo = new JComboBox<>(ScheduleSessionFormDialog.SUBTYPES[mainTypeCombo.getSelectedIndex()]);
        if (session.getSubtype() != null) subtypeCombo.setSelectedItem(session.getSubtype());
        add(subtypeCombo, gbc);

        mainTypeCombo.addActionListener(e -> {
            int idx = mainTypeCombo.getSelectedIndex();
            subtypeCombo.setModel(new DefaultComboBoxModel<>(ScheduleSessionFormDialog.SUBTYPES[idx]));
        });

        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Date:"), gbc);
        gbc.gridx = 1;
        SpinnerDateModel dateModel = new SpinnerDateModel(java.sql.Date.valueOf(session.getDate()), null, null, Calendar.DAY_OF_MONTH);
        JSpinner dateSpinner = new JSpinner(dateModel);
        dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "MM/dd/yyyy"));
        add(dateSpinner, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Time:"), gbc);
        gbc.gridx = 1;
        SpinnerDateModel timeModel = new SpinnerDateModel(java.sql.Time.valueOf(session.getTime()), null, null, Calendar.MINUTE);
        JSpinner timeSpinner = new JSpinner(timeModel);
        timeSpinner.setEditor(new JSpinner.DateEditor(timeSpinner, "HH:mm"));
        add(timeSpinner, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Duration (minutes):"), gbc);
        gbc.gridx = 1;
        SpinnerNumberModel durationModel = new SpinnerNumberModel(session.getDuration(), 15, 120, 5);
        JSpinner durationSpinner = new JSpinner(durationModel);
        add(durationSpinner, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        JButton saveButton = new JButton("Save");
        add(saveButton, gbc);

        saveButton.addActionListener(e -> {
            try {
                String mainType = (String) mainTypeCombo.getSelectedItem();
                String subtype = (String) subtypeCombo.getSelectedItem();
                Date date = (Date) dateSpinner.getValue();
                Date time = (Date) timeSpinner.getValue();
                int duration = (int) durationSpinner.getValue();
                LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                LocalTime localTime = time.toInstant().atZone(ZoneId.systemDefault()).toLocalTime();
                boolean success = com.fatima.nese.gokcenur.yoga.DatabaseHelper.updateSession(
                    session.getId(), localDate, localTime, duration, mainType, subtype, null);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Session updated successfully.");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update session.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}

class ScheduleSessionFormDialog extends JPanel {
    private static final long serialVersionUID = 5L;
    public static final String[] MAIN_TYPES = {"Yoga", "Meditation", "Breathing Exercises"};
    public static final String[][] SUBTYPES = {
        {"Hatha", "Vinyasa", "Ashtanga", "Yin", "Restorative"},
        {"Mindfulness", "Transcendental", "Zen", "Loving-Kindness"},
        {"Box Breathing", "4-7-8", "Alternate Nostril", "Diaphragmatic"}
    };
    private JComboBox<String> mainTypeCombo;
    private JComboBox<String> subtypeCombo;
    private JSpinner dateSpinner;
    private JSpinner timeSpinner;
    private JSpinner durationSpinner;
    private JButton saveButton;

    public ScheduleSessionFormDialog(SessionSchedulingPanel parentPanel) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0;
        gbc.gridy = 0;

        add(new JLabel("Session Type:"), gbc);
        gbc.gridx = 1;
        mainTypeCombo = new JComboBox<>(MAIN_TYPES);
        add(mainTypeCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Subtype:"), gbc);
        gbc.gridx = 1;
        subtypeCombo = new JComboBox<>(SUBTYPES[0]);
        add(subtypeCombo, gbc);

        mainTypeCombo.addActionListener(e -> {
            int idx = mainTypeCombo.getSelectedIndex();
            subtypeCombo.setModel(new DefaultComboBoxModel<>(SUBTYPES[idx]));
        });

        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Date:"), gbc);
        gbc.gridx = 1;
        SpinnerDateModel dateModel = new SpinnerDateModel();
        dateSpinner = new JSpinner(dateModel);
        dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "MM/dd/yyyy"));
        add(dateSpinner, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Time:"), gbc);
        gbc.gridx = 1;
        SpinnerDateModel timeModel = new SpinnerDateModel();
        timeSpinner = new JSpinner(timeModel);
        timeSpinner.setEditor(new JSpinner.DateEditor(timeSpinner, "HH:mm"));
        add(timeSpinner, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Duration (minutes):"), gbc);
        gbc.gridx = 1;
        SpinnerNumberModel durationModel = new SpinnerNumberModel(30, 15, 120, 5);
        durationSpinner = new JSpinner(durationModel);
        add(durationSpinner, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        saveButton = new JButton("Schedule");
        add(saveButton, gbc);

        saveButton.addActionListener(e -> {
            String mainType = (String) mainTypeCombo.getSelectedItem();
            String subtype = (String) subtypeCombo.getSelectedItem();
            Date date = (Date) dateSpinner.getValue();
            Date time = (Date) timeSpinner.getValue();
            int duration = (int) durationSpinner.getValue();
            if (mainType == null || subtype == null || date == null || time == null) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalTime localTime = time.toInstant().atZone(ZoneId.systemDefault()).toLocalTime();
            boolean success = com.fatima.nese.gokcenur.yoga.DatabaseHelper.scheduleSession(mainType, localDate, localTime, duration, subtype);
            if (success) {
                JOptionPane.showMessageDialog(this, "Session scheduled successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                Window w = SwingUtilities.getWindowAncestor(this);
                if (w != null) w.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to schedule session", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}

class ViewSessionsPanel extends JPanel {
    private static final long serialVersionUID = 6L;
    public ViewSessionsPanel(boolean isUpdate, SessionSchedulingPanel parentPanel) {
        setLayout(new BorderLayout());
        List<Session> sessions = com.fatima.nese.gokcenur.yoga.DatabaseHelper.getUserSessions(com.fatima.nese.gokcenur.yoga.DatabaseHelper.getCurrentUser());
        SessionTableModel.Mode mode = SessionTableModel.Mode.VIEW;
        if (isUpdate) mode = SessionTableModel.Mode.UPDATE;
        SessionTableModel model = new SessionTableModel(mode);
        model.setSessions(sessions);
        JTable table = new JTable(model);
        table.setRowHeight(30);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        if (isUpdate) {
            table.getColumnModel().getColumn(model.getColumnCount()-1).setCellRenderer(new ButtonRenderer("Update"));
            table.getColumnModel().getColumn(model.getColumnCount()-1).setCellEditor(new ButtonEditor("Update", new SessionSchedulingPanelHandleEdit(parentPanel, model)));
        }
    }
}

class DeleteSessionPanel extends JPanel {
    private static final long serialVersionUID = 7L;
    public DeleteSessionPanel(SessionSchedulingPanel parentPanel) {
        setLayout(new BorderLayout());
        List<Session> sessions = com.fatima.nese.gokcenur.yoga.DatabaseHelper.getUserSessions(com.fatima.nese.gokcenur.yoga.DatabaseHelper.getCurrentUser());
        SessionTableModel model = new SessionTableModel(SessionTableModel.Mode.DELETE);
        model.setSessions(sessions);
        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        table.getColumnModel().getColumn(model.getColumnCount()-1).setCellRenderer(new ButtonRenderer("Delete"));
        table.getColumnModel().getColumn(model.getColumnCount()-1).setCellEditor(new ButtonEditor("Delete", new SessionSchedulingPanelHandleDelete(parentPanel, model)));

        // Toplu silme butonu
        JButton deleteSelectedButton = new JButton("Delete Selected");
        deleteSelectedButton.addActionListener(e -> {
            int[] selectedRows = table.getSelectedRows();
            if (selectedRows.length == 0) {
                JOptionPane.showMessageDialog(this, "Please select at least one session to delete.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete the selected sessions?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                // Silme işlemi için, büyükten küçüğe sil ki index kaymasın
                boolean allSuccess = true;
                List<String> failedIds = new ArrayList<>();
                for (int i = selectedRows.length - 1; i >= 0; i--) {
                    Session session = model.getSessionAt(selectedRows[i]);
                    boolean success = com.fatima.nese.gokcenur.yoga.DatabaseHelper.deleteSession(session.getId());
                    if (!success) {
                        allSuccess = false;
                        failedIds.add(session.getId());
                    }
                }
                model.setSessions(com.fatima.nese.gokcenur.yoga.DatabaseHelper.getUserSessions(com.fatima.nese.gokcenur.yoga.DatabaseHelper.getCurrentUser()));
                if (allSuccess) {
                    JOptionPane.showMessageDialog(this, "Selected sessions deleted successfully.");
                } else {
                    JOptionPane.showMessageDialog(this, "Some sessions could not be deleted: " + failedIds, "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(deleteSelectedButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}

// Helper classes for edit/delete actions
class SessionSchedulingPanelHandleEdit extends JPanel {
    private static final long serialVersionUID = 8L;
    private SessionSchedulingPanel parentPanel;
    private SessionTableModel model;
    public SessionSchedulingPanelHandleEdit(SessionSchedulingPanel parentPanel, SessionTableModel model) {
        this.parentPanel = parentPanel;
        this.model = model;
    }
    public void handleEditSession(int row) {
        Session session = model.getSessionAt(row);
        EditSessionDialog dialog = new EditSessionDialog(session, parentPanel);
        dialog.setVisible(true);
        model.setSessions(com.fatima.nese.gokcenur.yoga.DatabaseHelper.getUserSessions(com.fatima.nese.gokcenur.yoga.DatabaseHelper.getCurrentUser()));
    }
}
class SessionSchedulingPanelHandleDelete extends JPanel {
    private static final long serialVersionUID = 9L;
    private SessionSchedulingPanel parentPanel;
    private SessionTableModel model;
    public SessionSchedulingPanelHandleDelete(SessionSchedulingPanel parentPanel, SessionTableModel model) {
        this.parentPanel = parentPanel;
        this.model = model;
    }
    public void handleDeleteSession(int row) {
        Session session = model.getSessionAt(row);
        int confirm = JOptionPane.showConfirmDialog(parentPanel, "Are you sure you want to delete this session?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = com.fatima.nese.gokcenur.yoga.DatabaseHelper.deleteSession(session.getId());
            if (success) {
                JOptionPane.showMessageDialog(parentPanel, "Session deleted successfully.");
                // Refresh the table
                model.setSessions(com.fatima.nese.gokcenur.yoga.DatabaseHelper.getUserSessions(com.fatima.nese.gokcenur.yoga.DatabaseHelper.getCurrentUser()));
            } else {
                JOptionPane.showMessageDialog(parentPanel, "Failed to delete session.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
} 