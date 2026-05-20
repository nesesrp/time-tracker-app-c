/**
 * @file YogaAppGUI.java
 * @brief Main GUI class for the Yoga & Meditation Scheduler application
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import com.fatima.nese.gokcenur.yoga.DatabaseHelper;

/**
 * @class YogaAppGUI
 * @brief The main GUI class that manages all panels and navigation in the application
 * 
 * This class extends JFrame and serves as the primary container for all GUI components.
 * It manages the login/register system, main menu, and various functional panels including
 * session scheduling, library, progress tracking, and reminders.
 */
public class YogaAppGUI extends JFrame {
    private static final long serialVersionUID = 1L;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JPanel loginRegisterPanel; // Modern sekmeli panel
    private JPanel rightPanel; // Sınıf seviyesinde tanımla
    private LoginPanel loginPanel;
    private RegisterPanel registerPanel;
    private MainMenuPanel mainMenuPanel;
    private SessionSchedulingPanel sessionSchedulingPanel;
    private LibraryPanel libraryPanel;
    private ProgressTrackingPanel progressTrackingPanel;
    private ReminderPanel reminderPanel;
    private ScheduleSessionForm scheduleSessionForm;
    private ViewScheduledSessions viewScheduledSessions;
    private ViewYogaPoses viewYogaPoses;
    private ViewMeditationTechniques viewMeditationTechniques;
    private ViewBreathingExercises viewBreathingExercises;
    private ViewPracticeHistory viewPracticeHistory;
    private ViewImprovements viewImprovements;
    private ViewReminders viewReminders;
    private DeleteReminder deleteReminder;
    private CreateReminder createReminder;
    private JTabbedPane tabbedPane; // Add this field
    private DatabaseHelper dbHelper;

    /**
     * @brief Constructor for YogaAppGUI
     * 
     * Initializes the main window, database connection, and all panels.
     * Sets up the card layout system and initializes all UI components.
     */
    public YogaAppGUI() {
        // Initialize database
        DatabaseHelper.initializeDatabase();
        dbHelper = new DatabaseHelper();

        setTitle("Yoga & Meditation Scheduler");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 550);
        setLocationRelativeTo(null);

        // Create the main panel with CardLayout
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Modern sekmeli login/register panel
        loginPanel = new LoginPanel();
        registerPanel = new RegisterPanel();
        loginPanel.setParent(this);
        registerPanel.setParent(this);
        loginRegisterPanel = createLoginRegisterPanel();
        mainPanel.add(loginRegisterPanel, "LOGIN_REGISTER");

        // Initialize all other panels
        mainMenuPanel = new MainMenuPanel();
        sessionSchedulingPanel = new SessionSchedulingPanel();
        libraryPanel = new LibraryPanel();
        progressTrackingPanel = new ProgressTrackingPanel();
        reminderPanel = new ReminderPanel();
        scheduleSessionForm = new ScheduleSessionForm();
        viewScheduledSessions = new ViewScheduledSessions();
        viewYogaPoses = new ViewYogaPoses();
        viewMeditationTechniques = new ViewMeditationTechniques();
        viewBreathingExercises = new ViewBreathingExercises();
        viewPracticeHistory = new ViewPracticeHistory();
        viewImprovements = new ViewImprovements();
        viewReminders = new ViewReminders();
        deleteReminder = new DeleteReminder();
        createReminder = new CreateReminder();

        // Set parent references
        mainMenuPanel.setParent(this);
        sessionSchedulingPanel.setParent(this);
        libraryPanel.setParent(this);
        progressTrackingPanel.setParent(this);
        reminderPanel.setParent(this);

        // Add panels to the main panel
        mainPanel.add(mainMenuPanel, "MAIN_MENU");
        mainPanel.add(sessionSchedulingPanel, "SESSION_SCHEDULING");
        mainPanel.add(libraryPanel, "LIBRARY");
        mainPanel.add(progressTrackingPanel, "PROGRESS_TRACKING");
        mainPanel.add(reminderPanel, "REMINDER");
        mainPanel.add(scheduleSessionForm, "scheduleSessionForm");
        mainPanel.add(viewScheduledSessions, "viewScheduledSessions");
        mainPanel.add(viewYogaPoses, "viewYogaPoses");
        mainPanel.add(viewMeditationTechniques, "viewMeditationTechniques");
        mainPanel.add(viewBreathingExercises, "viewBreathingExercises");
        mainPanel.add(viewPracticeHistory, "viewPracticeHistory");
        mainPanel.add(viewImprovements, "viewImprovements");
        mainPanel.add(viewReminders, "viewReminders");
        mainPanel.add(deleteReminder, "deleteReminder");
        mainPanel.add(createReminder, "createReminder");

        add(mainPanel);
        showLoginPanel();

        // Add window listener to close database connection
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                DatabaseHelper.closeConnection();
            }
        });
    }

    /**
     * @brief Creates the login/register panel with modern tabbed interface
     * @return JPanel The configured login/register panel
     */
    private JPanel createLoginRegisterPanel() {
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(new Color(245, 243, 230));

        // Sol panel (logo ve başlık)
        JPanel leftPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(196, 210, 180));
                g.fillOval(40, 90, 200, 200);
                Graphics2D g2 = (Graphics2D) g;
                g2.setStroke(new BasicStroke(4));
                g2.setColor(new Color(80, 90, 100));
                g2.fillOval(130, 110, 30, 30);
                g2.drawLine(145, 140, 145, 200);
                g2.drawArc(110, 160, 70, 50, 200, 140);
                g2.drawArc(120, 200, 50, 30, 0, -180);
            }
        };
        leftPanel.setBackground(new Color(235, 230, 210));
        leftPanel.setPreferredSize(new Dimension(300, 0));
        leftPanel.setLayout(null);
        JLabel title = new JLabel("Yoga & Meditation Scheduler", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setBounds(20, 40, 260, 30);
        leftPanel.add(title);

        // Sağ panel (login ve register panellerini içeren CardLayout)
        rightPanel = new JPanel(new CardLayout());
        rightPanel.setBackground(new Color(196, 210, 180));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        // Login ve Register panellerini ekle
        rightPanel.add(loginPanel, "LOGIN");
        rightPanel.add(registerPanel, "REGISTER");
        
        // Başlangıçta login panelini göster
        CardLayout cl = (CardLayout) rightPanel.getLayout();
        cl.show(rightPanel, "LOGIN");

        // Copyright label
        JLabel copyright = new JLabel("© 2025 Yoga Scheduler. All rights reserved.", SwingConstants.CENTER);
        copyright.setFont(new Font("SansSerif", Font.PLAIN, 12));
        copyright.setForeground(new Color(160, 120, 80));
        
        // Sağ paneli bir container içine al
        JPanel rightContainer = new JPanel(new BorderLayout());
        rightContainer.setBackground(new Color(196, 210, 180));
        rightContainer.add(rightPanel, BorderLayout.CENTER);
        rightContainer.add(copyright, BorderLayout.SOUTH);

        container.add(leftPanel, BorderLayout.WEST);
        container.add(rightContainer, BorderLayout.CENTER);
        
        // Login panelindeki register butonuna listener ekle
        loginPanel.getRegisterButton().addActionListener(e -> {
            CardLayout cl2 = (CardLayout) rightPanel.getLayout();
            cl2.show(rightPanel, "REGISTER");
        });
        
        // Register panelindeki back butonuna listener ekle
        registerPanel.getBackButton().addActionListener(e -> {
            CardLayout cl2 = (CardLayout) rightPanel.getLayout();
            cl2.show(rightPanel, "LOGIN");
        });

        return container;
    }

    /**
     * @brief Shows the login panel
     */
    public void showLoginPanel() {
        cardLayout.show(mainPanel, "LOGIN_REGISTER");
    }

    /**
     * @brief Shows the registration panel
     */
    public void showRegisterPanel() {
        cardLayout.show(mainPanel, "LOGIN_REGISTER");
        if (rightPanel != null) {
            CardLayout cl = (CardLayout) rightPanel.getLayout();
            cl.show(rightPanel, "REGISTER");
        }
    }

    /**
     * @brief Shows the main menu panel
     */
    public void showMainMenuPanel() {
        cardLayout.show(mainPanel, "MAIN_MENU");
    }

    /**
     * @brief Shows the session scheduling panel
     */
    public void showSessionSchedulingPanel() {
        cardLayout.show(mainPanel, "SESSION_SCHEDULING");
    }

    /**
     * @brief Shows the library panel
     */
    public void showLibraryPanel() {
        cardLayout.show(mainPanel, "LIBRARY");
    }

    /**
     * @brief Shows the progress tracking panel and refreshes the session list
     */
    public void showProgressTrackingPanel() {
        progressTrackingPanel.refreshSessionList();
        cardLayout.show(mainPanel, "PROGRESS_TRACKING");
    }

    /**
     * @brief Shows the reminder panel
     */
    public void showReminderPanel() {
        cardLayout.show(mainPanel, "REMINDER");
    }

    /**
     * @brief Gets the database helper instance
     * @return DatabaseHelper The database helper instance
     */
    public DatabaseHelper getDbHelper() {
        return dbHelper;
    }

    /**
     * @brief Sets up action listeners for all interactive components
     * 
     * Configures event handlers for login, registration, and navigation buttons.
     */
    private void setupActionListeners() {
        // Login Panel
        loginPanel.getLoginButton().addActionListener(e -> {
            // TODO: Validate credentials
            cardLayout.show(mainPanel, "mainMenu");
        });

        loginPanel.getRegisterButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "register");
        });

        // Register Panel
        registerPanel.getRegisterButton().addActionListener(e -> {
            // TODO: Register user
            cardLayout.show(mainPanel, "login");
        });

        registerPanel.getBackButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "login");
        });

        // Main Menu Panel
        mainMenuPanel.getSessionSchedulingButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "sessionScheduling");
        });

        mainMenuPanel.getLibraryButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "library");
        });

        mainMenuPanel.getProgressTrackingButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "progressTracking");
        });

        mainMenuPanel.getRemindersButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "reminder");
        });

        mainMenuPanel.getLogoutButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "login");
        });

        // Session Scheduling Panel
        // sessionSchedulingPanel.getBackButton().addActionListener(e -> {
        //     cardLayout.show(mainPanel, "mainMenu");
        // });

        // Library Panel
        libraryPanel.getViewYogaPosesButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "viewYogaPoses");
        });

        libraryPanel.getViewMeditationTechniquesButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "viewMeditationTechniques");
        });

        libraryPanel.getViewBreathingExercisesButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "viewBreathingExercises");
        });

        libraryPanel.getBackButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "mainMenu");
        });

        // Progress Tracking Panel
        progressTrackingPanel.getBackButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "mainMenu");
        });

        // Reminder Panel
        reminderPanel.getCreateReminderButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "createReminder");
        });

        reminderPanel.getViewRemindersButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "viewReminders");
        });

        reminderPanel.getDeleteReminderButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "deleteReminder");
        });

        reminderPanel.getBackButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "mainMenu");
        });

        // Schedule Session Form
        scheduleSessionForm.getBackButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "sessionScheduling");
        });

        // View Scheduled Sessions
        viewScheduledSessions.getBackButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "sessionScheduling");
        });

        // View Yoga Poses
        viewYogaPoses.getBackButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "library");
        });

        // View Meditation Techniques
        viewMeditationTechniques.getBackButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "library");
        });

        // View Breathing Exercises
        viewBreathingExercises.getBackButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "library");
        });

        // View Practice History
        viewPracticeHistory.getBackButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "progressTracking");
        });

        // View Improvements
        viewImprovements.getBackButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "progressTracking");
        });

        // View Reminders
        viewReminders.getBackButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "reminder");
        });

        // Delete Reminder
        deleteReminder.getBackButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "reminder");
        });

        // Create Reminder
        createReminder.getBackButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "reminder");
        });
    }

    /**
     * @brief Switches to the registration tab
     */
    public void switchToRegisterTab() {
        if (rightPanel != null) {
            CardLayout cl = (CardLayout) rightPanel.getLayout();
            cl.show(rightPanel, "REGISTER");
        }
    }

    /**
     * @brief Switches to the login tab
     */
    public void switchToLoginTab() {
        if (rightPanel != null) {
            CardLayout cl = (CardLayout) rightPanel.getLayout();
            cl.show(rightPanel, "LOGIN");
        }
    }

    /**
     * @brief Main method to start the application
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new YogaAppGUI().setVisible(true);
        });
    }
} 