/**
 * @file Reminder.java
 * @brief This file contains the Reminder class implementation.
 * @details The Reminder class represents a reminder in the yoga application,
 *          storing information about the reminder's message, date, time, and status.
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024-03-19
 */

package com.fatima.nese.gokcenur.yoga;
import java.time.LocalDate;
import java.time.LocalTime;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.SQLException;

/**
 * @class Reminder
 * @brief A class representing a reminder in the yoga application.
 * @details This class stores and manages information about reminders,
 *          including their identification, message, date, time, and completion status.
 */
public class Reminder {
    private String id;
    private String userId;
    private LocalDate date;
    private LocalTime time;
    private String message;

    /**
     * @brief Constructor for creating a new Reminder instance.
     * @param id The unique identifier for the reminder
     * @param userId The user ID associated with the reminder
     * @param unusedSessionId Unused session ID
     * @param date The date of the reminder
     * @param time The time of the reminder
     * @param unusedReminderMinutes Unused reminder minutes
     * @param message The reminder message
     */
    public Reminder(String id, String userId, Object unusedSessionId, LocalDate date, LocalTime time, int unusedReminderMinutes, String message) {
        this.id = id;
        this.userId = userId;
        this.date = date;
        this.time = time;
        this.message = message;
    }

    /**
     * @brief Gets the unique identifier of the reminder.
     * @return The ID of the reminder
     */
    public String getId() {
        return id;
    }

    /**
     * @brief Gets the user ID associated with the reminder.
     * @return The user ID of the reminder
     */
    public String getUserId() {
        return userId;
    }

    /**
     * @brief Gets the date of the reminder.
     * @return The date of the reminder
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * @brief Gets the time of the reminder.
     * @return The time of the reminder
     */
    public LocalTime getTime() {
        return time;
    }

    /**
     * @brief Gets the message of the reminder.
     * @return The message of the reminder
     */
    public String getMessage() {
        return message;
    }

    /**
     * @brief Gets the completion status of the reminder.
     * @return The completion status of the reminder
     */
    public boolean isCompleted() {
        // Implementation needed
        return false;
    }

    /**
     * @brief Sets the completion status of the reminder.
     * @param completed The new completion status
     */
    public void setCompleted(boolean completed) {
        // Implementation needed
    }

    @Override
    public String toString() {
        return message + " - " + date + " " + time;
    }
}