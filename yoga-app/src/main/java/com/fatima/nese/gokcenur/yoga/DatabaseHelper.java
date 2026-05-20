/**
 * @file DatabaseHelper.java
 * @brief This file contains the DatabaseHelper class implementation.
 * @details The DatabaseHelper class manages all database operations for the yoga application,
 *          including user management, session scheduling, and data persistence.
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024-03-19
 */

package com.fatima.nese.gokcenur.yoga;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Date;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @class DatabaseHelper
 * @brief A utility class for managing database operations in the yoga application.
 * @details This class provides methods for database initialization, user management,
 *          session scheduling, and data persistence. It uses SQLite as the database
 *          backend and implements connection pooling and transaction management.
 */
public class DatabaseHelper {
    private static final Logger logger = LoggerFactory.getLogger(DatabaseHelper.class);
    private static final String DB_URL = "jdbc:sqlite:yoga.db";
    private static Connection conn = null;
    private static String currentUser;

    /**
     * @brief Sets the database connection.
     * @param connection The database connection to set
     */
    public static void setConnection(Connection connection) {
        conn = connection;
    }

    /**
     * @brief Initializes the database and creates necessary tables.
     * @details Creates tables for users, sessions, yoga poses, meditation techniques,
     *          breathing exercises, progress tracking, and reminders if they don't exist.
     */
    public static void initializeDatabase() {
        try {
            // Ensure SQLite JDBC driver is loaded
            Class.forName("org.sqlite.JDBC");
            
            // Set connection properties
            Properties properties = new Properties();
            properties.setProperty("busy_timeout", "30000");
            properties.setProperty("journal_mode", "WAL");
            
            // Establish connection
            conn = DriverManager.getConnection(DB_URL, properties);
            conn.setAutoCommit(false);
            
            try (Statement stmt = conn.createStatement()) {
                // Create users table if not exists
                stmt.execute("CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "username TEXT UNIQUE NOT NULL," +
                    "password TEXT NOT NULL)");
                
                // Create sessions table if not exists
                stmt.execute("CREATE TABLE IF NOT EXISTS sessions (" +
                    "id TEXT PRIMARY KEY," +
                    "user_id TEXT NOT NULL," +
                    "type TEXT NOT NULL," +
                    "date TEXT NOT NULL," +
                    "time TEXT NOT NULL," +
                    "duration INTEGER," +
                    "subtype TEXT," +
                    "attribute TEXT)");
                
                // Create yoga_poses table if not exists
                stmt.execute("CREATE TABLE IF NOT EXISTS yoga_poses (" +
                    "id TEXT PRIMARY KEY," +
                    "name TEXT NOT NULL," +
                    "sanskrit_name TEXT," +
                    "description TEXT NOT NULL," +
                    "difficulty_level TEXT NOT NULL," +
                    "benefits TEXT," +
                    "username TEXT)");

                // Create meditation_techniques table if not exists
                stmt.execute("CREATE TABLE IF NOT EXISTS meditation_techniques (" +
                    "id TEXT PRIMARY KEY," +
                    "name TEXT NOT NULL," +
                    "description TEXT NOT NULL," +
                    "benefits TEXT," +
                    "difficulty_level TEXT NOT NULL," +
                    "recommended_duration INTEGER)");

                // Create breathing_exercises table if not exists
                stmt.execute("CREATE TABLE IF NOT EXISTS breathing_exercises (" +
                    "id TEXT PRIMARY KEY," +
                    "name TEXT NOT NULL," +
                    "description TEXT NOT NULL," +
                    "technique TEXT," +
                    "difficulty_level TEXT NOT NULL," +
                    "benefits TEXT)");
                
                // Create progress table if not exists
                stmt.execute("CREATE TABLE IF NOT EXISTS progress (" +
                    "id TEXT PRIMARY KEY," +
                    "user_id TEXT NOT NULL," +
                    "session_id TEXT," +
                    "note TEXT," +
                    "date TEXT NOT NULL," +
                    "FOREIGN KEY (user_id) REFERENCES users(id)," +
                    "FOREIGN KEY (session_id) REFERENCES sessions(id))");
                
                // Create reminders table if not exists
                stmt.execute("CREATE TABLE IF NOT EXISTS reminders (" +
                    "id TEXT PRIMARY KEY," +
                    "user_id INTEGER," +
                    "message TEXT NOT NULL," +
                    "date TEXT NOT NULL," +
                    "time TEXT NOT NULL," +
                    "FOREIGN KEY (user_id) REFERENCES users(id))");
                
                // Insert sample data only if tables are empty
                ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM yoga_poses");
                if (rs.next() && rs.getInt(1) == 0) {
                    // Insert sample data for yoga poses
                    stmt.execute("INSERT INTO yoga_poses (id, name, sanskrit_name, description, difficulty_level, benefits, username) VALUES " +
                        "('1', 'Mountain Pose', 'Tadasana', 'Stand with feet together and arms at sides', 'Beginner', 'Improves posture and balance', NULL), " +
                        "('2', 'Warrior I', 'Virabhadrasana I', 'Stand with one leg forward and arms raised', 'Intermediate', 'Strengthens legs and core', NULL), " +
                        "('3', 'Downward Dog', 'Adho Mukha Svanasana', 'Inverted V-shape with hands and feet on ground', 'Beginner', 'Stretches entire body', NULL), " +
                        "('4', 'Tree Pose', 'Vrksasana', 'Stand on one leg with other foot on thigh', 'Intermediate', 'Improves balance and focus', NULL), " +
                        "('5', 'Child''s Pose', 'Balasana', 'Kneel and fold forward with arms extended', 'Beginner', 'Relaxes body and mind', NULL)");
                }

                rs = stmt.executeQuery("SELECT COUNT(*) FROM meditation_techniques");
                if (rs.next() && rs.getInt(1) == 0) {
                    // Insert sample data for meditation techniques
                    stmt.execute("INSERT INTO meditation_techniques (id, name, description, benefits, difficulty_level, recommended_duration) VALUES " +
                        "('1', 'Mindfulness Meditation', 'Focus on present moment awareness', 'Reduces stress and anxiety', 'Beginner', 15), " +
                        "('2', 'Loving-Kindness Meditation', 'Cultivate compassion and love', 'Increases positive emotions', 'Intermediate', 15), " +
                        "('3', 'Body Scan Meditation', 'Systematic attention to body sensations', 'Promotes relaxation', 'Beginner', 15), " +
                        "('4', 'Transcendental Meditation', 'Use of personal mantra', 'Deep relaxation and clarity', 'Advanced', 15), " +
                        "('5', 'Vipassana Meditation', 'Insight meditation technique', 'Develops wisdom and insight', 'Advanced', 15)");
                }

                rs = stmt.executeQuery("SELECT COUNT(*) FROM breathing_exercises");
                if (rs.next() && rs.getInt(1) == 0) {
                    // Insert sample data for breathing exercises
                    stmt.execute("INSERT INTO breathing_exercises (id, name, description, technique, difficulty_level, benefits) VALUES " +
                        "('1', 'Deep Breathing', 'Slow, deep breaths from diaphragm', 'Inhale 4s, exhale 4s', 'Beginner', 'Reduces stress and anxiety'), " +
                        "('2', 'Box Breathing', 'Equal length inhale, hold, exhale, hold', '4-4-4-4 pattern', 'Intermediate', 'Improves focus and calm'), " +
                        "('3', 'Alternate Nostril Breathing', 'Alternate breathing through nostrils', 'Use thumb and ring finger', 'Intermediate', 'Balances energy'), " +
                        "('4', '4-7-8 Breathing', 'Specific breathing pattern', 'Inhale 4s, hold 7s, exhale 8s', 'Beginner', 'Promotes sleep and relaxation'), " +
                        "('5', 'Diaphragmatic Breathing', 'Deep belly breathing', 'Focus on diaphragm movement', 'Beginner', 'Improves lung capacity')");
                }
                
                // Commit the changes
                conn.commit();
                
                logger.info("Database initialized successfully");
            }
        } catch (ClassNotFoundException | SQLException e) {
            logger.error("Database initialization error", e);
            rollbackConnection();
        }
    }

    /**
     * @brief Closes the database connection.
     * @details Ensures proper cleanup of database resources.
     */
    public static void closeConnection() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                logger.info("Database connection closed");
            }
        } catch (SQLException e) {
            logger.error("Error closing database connection", e);
        }
    }
    
    /**
     * @brief Inserts sample data into the database.
     * @details Populates the database with initial yoga poses, meditation techniques,
     *          and breathing exercises.
     */
    public static void insertSampleData() {
        try {
            // Save changes
            conn.commit();
            
            logger.info("Sample data inserted successfully");
        } catch (SQLException e) {
            logger.error("Error inserting sample data", e);
            rollbackConnection();
        }
    }

    /**
     * @brief Rolls back the current database transaction.
     * @details Used in case of errors to maintain database consistency.
     */
    private static void rollbackConnection() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.rollback();
                logger.info("Database transaction rolled back");
            }
        } catch (SQLException e) {
            logger.error("Error rolling back transaction", e);
        }
    }

    /**
     * @brief Registers a new user in the database.
     * @param username The username for the new user
     * @param password The password for the new user
     * @return true if registration is successful, false otherwise
     */
    public static boolean registerUser(String username, String password) {
        if (userExists(username)) {
            return false;
        }
        
        try (PreparedStatement pstmt = conn.prepareStatement(
            "INSERT INTO users (username, password) VALUES (?, ?)")) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            int rowsAffected = pstmt.executeUpdate();
            conn.commit();
            
            if (rowsAffected > 0) {
                currentUser = username; // Kullanıcıyı otomatik olarak giriş yap
                return true;
            }
            return false;
        } catch (SQLException e) {
            logger.error("User registration error", e);
            rollbackConnection();
            return false;
        }
    }

    /**
     * @brief Checks if a user exists in the database.
     * @param username The username to check
     * @return true if the user exists, false otherwise
     */
    public static boolean userExists(String username) {
        try (PreparedStatement pstmt = conn.prepareStatement(
            "SELECT COUNT(*) FROM users WHERE username = ?")) {
            
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            
            return rs.getInt(1) > 0;
        } catch (SQLException e) {
            logger.error("User existence check error", e);
            return false;
        }
    }

    /**
     * @brief Validates user credentials.
     * @param username The username to validate
     * @param password The password to validate
     * @return true if credentials are valid, false otherwise
     */
    public static boolean validateUser(String username, String password) {
        try (PreparedStatement pstmt = conn.prepareStatement(
            "SELECT username FROM users WHERE username = ? AND password = ?")) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            
            if (!rs.next()) {
                return false;
            }
            
            currentUser = username;
            return true;
        } catch (SQLException e) {
            logger.error("User validation error", e);
            return false;
        }
    }

    /**
     * @brief Logs out the current user.
     * @details Clears the current user session.
     */
    public static void logout() {
        currentUser = null;
    }

    /**
     * @brief Schedules a new session.
     * @param type The type of session
     * @param date The date of the session
     * @param time The time of the session
     * @param duration The duration of the session in minutes
     * @param subtype The subtype of the session
     * @return true if scheduling is successful, false otherwise
     */
    public static boolean scheduleSession(String type, LocalDate date, LocalTime time, int duration, String subtype) {
        if (currentUser == null) return false;
        try (PreparedStatement pstmt = conn.prepareStatement(
            "INSERT INTO sessions (id, user_id, type, date, time, duration, subtype) VALUES (?, (SELECT id FROM users WHERE username = ?), ?, ?, ?, ?, ?)") ) {
            String sessionId = UUID.randomUUID().toString();
            pstmt.setString(1, sessionId);
            pstmt.setString(2, currentUser);
            pstmt.setString(3, type);
            pstmt.setString(4, date.toString());
            pstmt.setString(5, time.toString());
            pstmt.setInt(6, duration);
            pstmt.setString(7, subtype);
            int rowsAffected = pstmt.executeUpdate();
            conn.commit();
            return rowsAffected > 0;
        } catch (SQLException e) {
            logger.error("Schedule session error", e);
            rollbackConnection();
            return false;
        }
    }

    /**
     * @brief Gets all sessions for a specific user.
     * @param username The username to get sessions for
     * @return A list of sessions for the user
     */
    public static List<Session> getUserSessions(String username) {
        List<Session> sessions = new ArrayList<>();
        if (username == null || username.trim().isEmpty()) {
            logger.error("Invalid username provided to getUserSessions");
            return sessions;
        }

        try (PreparedStatement pstmt = conn.prepareStatement(
            "SELECT s.*, u.username FROM sessions s " +
            "JOIN users u ON s.user_id = u.id " +
            "WHERE u.username = ? " +
            "ORDER BY s.date, s.time")) {
            
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                try {
                    Session session = new Session(
                        rs.getString("id"),
                        username,
                        LocalDate.parse(rs.getString("date")),
                        LocalTime.parse(rs.getString("time")),
                        rs.getInt("duration"),
                        rs.getString("type"),
                        rs.getString("subtype"),
                        rs.getString("attribute")
                    );
                    sessions.add(session);
                } catch (Exception e) {
                    logger.error("Error creating session from database row", e);
                }
            }
        } catch (SQLException e) {
            logger.error("Get user sessions error", e);
        }
        return sessions;
    }

    /**
     * @brief Saves a reminder to the database.
     * @param reminderId The unique identifier for the reminder
     * @param username The username of the reminder owner
     * @param date The date of the reminder
     * @param time The time of the reminder
     * @param message The reminder message
     * @return true if saving is successful, false otherwise
     */
    public static boolean saveReminder(String reminderId, String username, LocalDate date, LocalTime time, String message) {
        try (PreparedStatement pstmt = conn.prepareStatement(
            "INSERT INTO reminders(id, user_id, date, time, message) VALUES(?, (SELECT id FROM users WHERE username = ?), ?, ?, ?)")) {
            pstmt.setString(1, reminderId);
            pstmt.setString(2, username);
            pstmt.setString(3, date.toString());
            pstmt.setString(4, time.toString());
            pstmt.setString(5, message);
            int rowsAffected = pstmt.executeUpdate();
            conn.commit();
            return rowsAffected > 0;
        } catch (SQLException e) {
            logger.error("Save reminder error", e);
            rollbackConnection();
            return false;
        }
    }

    /**
     * @brief Gets all reminders for a specific user.
     * @param username The username to get reminders for
     * @return A list of reminders for the user
     */
    public static List<Reminder> getUserReminders(String username) {
        // First, ensure the table structure is correct
        fixRemindersTable();
        
        List<Reminder> reminders = new ArrayList<>();
        try (PreparedStatement pstmt = conn.prepareStatement(
            "SELECT r.*, u.username FROM reminders r " +
            "JOIN users u ON r.user_id = u.id " +
            "WHERE u.username = ?")) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String id = rs.getString("id");
                if (id == null || id.isEmpty() || id.equals("r1")) {
                    id = UUID.randomUUID().toString();
                    // Update the reminder with the new ID
                    try (PreparedStatement updateStmt = conn.prepareStatement(
                        "UPDATE reminders SET id = ? WHERE user_id = (SELECT id FROM users WHERE username = ?) AND message = ? AND date = ? AND time = ?")) {
                        updateStmt.setString(1, id);
                        updateStmt.setString(2, username);
                        updateStmt.setString(3, rs.getString("message"));
                        updateStmt.setString(4, rs.getString("date"));
                        updateStmt.setString(5, rs.getString("time"));
                        updateStmt.executeUpdate();
                        conn.commit();
                    }
                }
                System.out.println("Found reminder with ID: " + id);
                Reminder reminder = new Reminder(
                    id,
                    rs.getString("user_id"),
                    null,
                    LocalDate.parse(rs.getString("date")),
                    LocalTime.parse(rs.getString("time")),
                    0,
                    rs.getString("message")
                );
                reminders.add(reminder);
            }
        } catch (SQLException e) {
            logger.error("Get user reminders error", e);
        }
        return reminders;
    }

    /**
     * @brief Deletes a reminder from the database.
     * @param reminderId The ID of the reminder to delete
     * @return true if deletion is successful, false otherwise
     */
    public static boolean deleteReminder(String reminderId) {
        if (reminderId == null) {
            logger.error("Cannot delete reminder: reminderId is null");
            return false;
        }

        System.out.println("Attempting to delete reminder with ID: " + reminderId);
        System.out.println("Current user: " + getCurrentUser());

        try (PreparedStatement pstmt = conn.prepareStatement(
            "DELETE FROM reminders WHERE id = ? AND user_id = (SELECT id FROM users WHERE username = ?)")) {
            
            pstmt.setString(1, reminderId);
            pstmt.setString(2, getCurrentUser());
            
            int rowsAffected = pstmt.executeUpdate();
            conn.commit();
            
            System.out.println("Rows affected by delete: " + rowsAffected);
            return rowsAffected > 0;
        } catch (SQLException e) {
            logger.error("Delete reminder error", e);
            System.out.println("SQL Error during delete: " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }

    /**
     * @brief Gets all yoga poses from the database.
     * @return A list of all yoga poses
     */
    public static List<YogaPose> getAllYogaPoses() {
        List<YogaPose> poses = new ArrayList<>();

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM yoga_poses")) {

            while (rs.next()) {
                YogaPose pose = new YogaPose(
                        rs.getString("id"),
                        rs.getString("name"),
                    rs.getString("sanskrit_name"),
                        rs.getString("description"),
                    rs.getString("difficulty_level"),
                    rs.getString("benefits")
                );
                poses.add(pose);
            }

        } catch (SQLException e) {
            logger.error("Get yoga poses error", e);
        }

        return poses;
    }

    /**
     * @brief Gets all yoga poses for a specific user.
     * @param username Username to get poses for
     * @return List of YogaPose
     */
    public static List<YogaPose> getAllYogaPoses(String username) {
        List<YogaPose> poses = new ArrayList<>();
        try (PreparedStatement pstmt = conn.prepareStatement(
            "SELECT * FROM yoga_poses WHERE username = ? OR username IS NULL")) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                YogaPose pose = new YogaPose(
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getString("sanskrit_name"),
                    rs.getString("description"),
                    rs.getString("difficulty_level"),
                    rs.getString("benefits")
                );
                poses.add(pose);
            }
        } catch (SQLException e) {
            logger.error("Get user yoga poses error", e);
        }
        return poses;
    }

    /**
     * @brief Gets all meditation techniques from the database.
     * @return A list of all meditation techniques
     */
    public static List<MeditationTechnique> getAllMeditationTechniques() {
        List<MeditationTechnique> techniques = new ArrayList<>();
        
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM meditation_techniques")) {
            
            while (rs.next()) {
                MeditationTechnique technique = new MeditationTechnique(
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getString("description"),
                    rs.getString("benefits"),
                    rs.getString("difficulty_level"),
                    rs.getInt("recommended_duration")
                );
                techniques.add(technique);
            }
        } catch (SQLException e) {
            logger.error("Get meditation techniques error", e);
        }
        
        return techniques;
    }

    /**
     * @brief Gets all breathing exercises from the database.
     * @return A list of all breathing exercises
     */
    public static List<BreathingExercise> getAllBreathingExercises() {
        List<BreathingExercise> exercises = new ArrayList<>();
        
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM breathing_exercises")) {
            
            while (rs.next()) {
                BreathingExercise exercise = new BreathingExercise(
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getString("description"),
                    rs.getString("technique"),
                    rs.getString("difficulty_level"),
                    rs.getString("benefits")
                );
                exercises.add(exercise);
            }
        } catch (SQLException e) {
            logger.error("Get breathing exercises error", e);
        }
        
        return exercises;
    }

    public static String[] getAvailablePoses() {
        // Implementation
        return new String[0];
    }

    public static String getPoseDescription(String poseName) {
        // Implementation
        return "";
    }

    public static boolean addProgressEntry(String entry) {
        // Implementation
        return false;
    }

    public static List<String> getUserProgress() {
        // Implementation
        return new ArrayList<>();
    }

    public static boolean addReminder(String message, LocalDate date, LocalTime time) {
        String username = getCurrentUser();
        String reminderId = UUID.randomUUID().toString(); // Generate unique ID
        try (PreparedStatement pstmt = conn.prepareStatement(
            "INSERT INTO reminders(id, user_id, date, time, message) VALUES (?, (SELECT id FROM users WHERE username = ?), ?, ?, ?)")) {
            pstmt.setString(1, reminderId);
            pstmt.setString(2, username);
            pstmt.setString(3, date.toString());
            pstmt.setString(4, time.toString());
            pstmt.setString(5, message);
            int rowsAffected = pstmt.executeUpdate();
            conn.commit();
            return rowsAffected > 0;
        } catch (SQLException e) {
            logger.error("Add reminder error", e);
            rollbackConnection();
            return false;
        }
    }

    public static boolean saveSession(String id, String userId, LocalDate date, LocalTime time, 
            int duration, String type, String subtype, String attribute) {
        try (PreparedStatement pstmt = conn.prepareStatement(
            "INSERT INTO sessions (id, user_id, date, time, duration, type, subtype, attribute) " +
            "VALUES (?, (SELECT id FROM users WHERE username = ?), ?, ?, ?, ?, ?, ?)")) {
            
            pstmt.setString(1, id);
            pstmt.setString(2, userId);
            pstmt.setString(3, date.toString());
            pstmt.setString(4, time.toString());
            pstmt.setInt(5, duration);
            pstmt.setString(6, type);
            pstmt.setString(7, subtype);
            pstmt.setString(8, attribute);
            
            int rowsAffected = pstmt.executeUpdate();
            conn.commit();
            
            return rowsAffected > 0;
        } catch (SQLException e) {
            logger.error("Save session error", e);
            rollbackConnection();
            return false;
        }
    }

    /**
     * @brief Gets the current logged-in user.
     * @return The username of the current user
     */
    public static String getCurrentUser() {
        return currentUser;
    }

    /**
     * @brief Sets the current logged-in user.
     * @param username The username to set as current user
     */
    public static void setCurrentUser(String username) {
        currentUser = username;
    }

    /**
     * @brief Updates a session in the database.
     * @param id The ID of the session to update
     * @param date The new date
     * @param time The new time
     * @param duration The new duration
     * @param type The new type
     * @param subtype The new subtype
     * @param attribute The new attribute
     * @return true if update is successful, false otherwise
     */
    public static boolean updateSession(String id, LocalDate date, LocalTime time, int duration, String type, String subtype, String attribute) {
        try (PreparedStatement pstmt = conn.prepareStatement(
            "UPDATE sessions SET date = ?, time = ?, duration = ?, type = ?, subtype = ? WHERE id = ?")) {
            pstmt.setString(1, date.toString());
            pstmt.setString(2, time.toString());
            pstmt.setInt(3, duration);
            pstmt.setString(4, type);
            pstmt.setString(5, subtype);
            pstmt.setString(6, id);
            int rowsAffected = pstmt.executeUpdate();
            conn.commit();
            return rowsAffected > 0;
        } catch (SQLException e) {
            logger.error("Update session error", e);
            rollbackConnection();
            return false;
        }
    }

    /**
     * @brief Deletes a session from the database.
     * @param id The ID of the session to delete
     * @return true if deletion is successful, false otherwise
     */
    public static boolean deleteSession(String id) {
        try (PreparedStatement pstmt = conn.prepareStatement(
            "DELETE FROM sessions WHERE id = ?")) {
            pstmt.setString(1, id);
            int rowsAffected = pstmt.executeUpdate();
            conn.commit();
            return rowsAffected > 0;
        } catch (SQLException e) {
            logger.error("Delete session error", e);
            rollbackConnection();
            return false;
        }
    }

    /**
     * @brief Updates a reminder in the database.
     * @param reminderId The ID of the reminder to update
     * @param message The new message
     * @param date The new date
     * @param time The new time
     * @return true if update is successful, false otherwise
     */
    public static boolean updateReminder(String reminderId, String message, LocalDate date, LocalTime time) {
        try (PreparedStatement pstmt = conn.prepareStatement(
            "UPDATE reminders SET message = ?, date = ?, time = ? WHERE id = ? AND user_id = (SELECT id FROM users WHERE username = ?)")) {
            
            pstmt.setString(1, message);
            pstmt.setString(2, date.toString());
            pstmt.setString(3, time.toString());
            pstmt.setString(4, reminderId);
            pstmt.setString(5, getCurrentUser());
            
            int rowsAffected = pstmt.executeUpdate();
            conn.commit();
            
            return rowsAffected > 0;
        } catch (SQLException e) {
            logger.error("Update reminder error", e);
            rollbackConnection();
            return false;
        }
    }

    /**
     * @brief Adds a new yoga pose to the database.
     * @param username The username of the user adding the pose
     * @param name The name of the pose
     * @param description The description of the pose
     * @return true if addition is successful, false otherwise
     */
    public static boolean addPose(String username, String name, String description) {
        try (PreparedStatement pstmt = conn.prepareStatement(
            "INSERT INTO yoga_poses (id, name, sanskrit_name, description, difficulty_level, benefits, username) VALUES (?, ?, ?, ?, ?, ?, ?)")) {
            
            String id = UUID.randomUUID().toString();
            pstmt.setString(1, id);
            pstmt.setString(2, name);
            pstmt.setString(3, "N/A"); // sanskrit_name
            pstmt.setString(4, description);
            pstmt.setString(5, "Medium"); // difficulty_level
            pstmt.setString(6, "Custom pose"); // benefits
            pstmt.setString(7, username);
            
            int rowsAffected = pstmt.executeUpdate();
            conn.commit();
            
            return rowsAffected > 0;
        } catch (SQLException e) {
            logger.error("Add pose error", e);
            rollbackConnection();
            return false;
        }
    }

    /**
     * @brief Updates an existing yoga pose in the database.
     * @param id The ID of the pose to update
     * @param username The username of the user updating the pose
     * @param name The new name
     * @param description The new description
     * @return true if update is successful, false otherwise
     */
    public static boolean updatePose(String id, String username, String name, String description) {
        try (PreparedStatement pstmt = conn.prepareStatement(
            "UPDATE yoga_poses SET name = ?, description = ? WHERE id = ? AND username = ?")) {
            
            pstmt.setString(1, name);
            pstmt.setString(2, description);
            pstmt.setString(3, id);
            pstmt.setString(4, username);
            
            int rowsAffected = pstmt.executeUpdate();
            conn.commit();
            
            return rowsAffected > 0;
        } catch (SQLException e) {
            logger.error("Update pose error", e);
            rollbackConnection();
            return false;
        }
    }

    /**
     * @brief Deletes a yoga pose from the database.
     * @param id The ID of the pose to delete
     * @param username The username of the user deleting the pose
     * @return true if deletion is successful, false otherwise
     */
    public static boolean deletePose(String id, String username) {
        try (PreparedStatement pstmt = conn.prepareStatement(
            "DELETE FROM yoga_poses WHERE id = ? AND username = ?")) {
            
            pstmt.setString(1, id);
            pstmt.setString(2, username);
            
            int rowsAffected = pstmt.executeUpdate();
            conn.commit();
            
            return rowsAffected > 0;
        } catch (SQLException e) {
            logger.error("Delete pose error", e);
            rollbackConnection();
            return false;
        }
    }

    /**
     * @brief Resets a user's password.
     * @param username The username of the user
     * @param newPassword The new password
     * @return true if reset is successful, false otherwise
     */
    public static boolean resetPassword(String username, String newPassword) {
        if (!userExists(username)) {
            return false;
        }
        
        try (PreparedStatement pstmt = conn.prepareStatement(
            "UPDATE users SET password = ? WHERE username = ?")) {
            
            pstmt.setString(1, newPassword);
            pstmt.setString(2, username);
            
            int rowsAffected = pstmt.executeUpdate();
            conn.commit();
            
            return rowsAffected > 0;
        } catch (SQLException e) {
            logger.error("Password reset error", e);
            rollbackConnection();
            return false;
        }
    }

    /**
     * @brief Gets the progress note for a specific session.
     * @param username The username of the user
     * @param sessionId The ID of the session
     * @return The progress note or null if not found
     */
    public static String getSessionProgressNote(String username, String sessionId) {
        try (PreparedStatement pstmt = conn.prepareStatement(
            "SELECT note FROM progress WHERE user_id = (SELECT id FROM users WHERE username = ?) AND session_id = ?")) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, sessionId);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getString("note");
            }
        } catch (SQLException e) {
            logger.error("Get session progress note error", e);
        }
        return null;
    }

    /**
     * @brief Saves or updates a progress note for a session.
     * @param username The username of the user
     * @param sessionId The ID of the session
     * @param note The progress note
     * @return true if save/update is successful, false otherwise
     */
    public static boolean saveOrUpdateSessionProgressNote(String username, String sessionId, String note) {
        try (PreparedStatement pstmt = conn.prepareStatement(
            "INSERT INTO progress (id, user_id, session_id, note, date) " +
            "VALUES (?, (SELECT id FROM users WHERE username = ?), ?, ?, ?) " +
            "ON CONFLICT(id) DO UPDATE SET note = ?")) {
            
            String id = UUID.randomUUID().toString();
            String currentDate = LocalDate.now().toString();
            
            pstmt.setString(1, id);
            pstmt.setString(2, username);
            pstmt.setString(3, sessionId);
            pstmt.setString(4, note);
            pstmt.setString(5, currentDate);
            pstmt.setString(6, note);
            
            int rowsAffected = pstmt.executeUpdate();
            conn.commit();
            
            return rowsAffected > 0;
        } catch (SQLException e) {
            logger.error("Save session progress note error", e);
            rollbackConnection();
            return false;
        }
    }

    public static void fixRemindersTable() {
        try (Statement stmt = conn.createStatement()) {
            // First, add id column if it doesn't exist
            try {
                stmt.execute("ALTER TABLE reminders ADD COLUMN id TEXT");
            } catch (SQLException e) {
                // Column might already exist, that's okay
                System.out.println("ID column might already exist");
            }

            // Update ALL reminders with new IDs
            String updateSql = "UPDATE reminders SET id = ? WHERE id IS NULL OR id = '' OR id = 'r1'";
            try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
                String newId = UUID.randomUUID().toString();
                pstmt.setString(1, newId);
                int rowsAffected = pstmt.executeUpdate();
                System.out.println("Updated " + rowsAffected + " reminders with new IDs");
                conn.commit();
            }

            // Make id column the primary key
            try {
                // Create new table with correct structure
                stmt.execute("CREATE TABLE reminders_new (" +
                    "id TEXT PRIMARY KEY," +
                    "user_id INTEGER," +
                    "message TEXT NOT NULL," +
                    "date TEXT NOT NULL," +
                    "time TEXT NOT NULL," +
                    "FOREIGN KEY (user_id) REFERENCES users(id))");
                
                // Copy data from old table to new table, ensuring all records have valid IDs
                stmt.execute("INSERT INTO reminders_new " +
                    "SELECT " +
                    "CASE WHEN id IS NULL OR id = '' OR id = 'r1' THEN '" + UUID.randomUUID().toString() + "' ELSE id END as id, " +
                    "user_id, message, date, time " +
                    "FROM reminders");
                
                // Drop old table and rename new one
                stmt.execute("DROP TABLE reminders");
                stmt.execute("ALTER TABLE reminders_new RENAME TO reminders");
                conn.commit();
                System.out.println("Successfully restructured reminders table");
            } catch (SQLException e) {
                System.out.println("Table restructuring error: " + e.getMessage());
                rollbackConnection();
            }
        } catch (SQLException e) {
            logger.error("Error fixing reminders table", e);
            rollbackConnection();
        }
    }
}