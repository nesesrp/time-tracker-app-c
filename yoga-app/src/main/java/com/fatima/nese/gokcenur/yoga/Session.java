/**
 * @file Session.java
 * @brief This file contains the Session class implementation.
 * @details The Session class represents a yoga session in the application,
 *          storing information about the session's type, date, time, duration,
 *          and associated user.
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024-03-19
 */

package com.fatima.nese.gokcenur.yoga;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;

/**
 * @class Session
 * @brief A class representing a yoga session in the application.
 * @details This class stores and manages information about yoga sessions,
 *          including their identification, type, date, time, duration,
 *          and the user who scheduled the session.
 */
public class Session implements Comparable<Session> {
    private String id;
    private String username;
    private LocalDate date;
    private LocalTime time;
    private int duration;
    private String type;
    private String subtype;
    private String attribute;

    /**
     * @brief Constructor for creating a new Session instance.
     * @param id The unique identifier for the session
     * @param username The ID of the user who scheduled the session
     * @param date The date of the session
     * @param time The time of the session
     * @param duration The duration of the session in minutes
     * @param type The type of yoga session
     * @param subtype The subtype of the session
     * @param attribute The special attribute of the session
     */
    public Session(String id, String username, LocalDate date, LocalTime time, 
                   int duration, String type, String subtype, String attribute) {
        this.id = id;
        this.username = username;
        this.date = date;
        this.time = time;
        this.duration = duration;
        this.type = type;
        this.subtype = subtype;
        this.attribute = attribute;
    }

    /**
     * @brief Gets the unique identifier of the session.
     * @return The ID of the session
     */
    public String getId() {
        return id;
    }

    /**
     * @brief Gets the ID of the user who scheduled the session.
     * @return The user ID
     */
    public String getUserId() {
        return username;
    }

    /**
     * @brief Gets the date of the session.
     * @return The session date
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * @brief Gets the time of the session.
     * @return The session time
     */
    public LocalTime getTime() {
        return time;
    }

    /**
     * @brief Gets the duration of the session.
     * @return The session duration in minutes
     */
    public int getDuration() {
        return duration;
    }

    /**
     * @brief Gets the type of the session.
     * @return The session type
     */
    public String getType() {
        return type;
    }

    /**
     * @brief Gets the subtype of the session.
     * @return The session subtype
     */
    public String getSubtype() {
        return subtype;
    }

    /**
     * @brief Gets the special attribute of the session.
     * @return The session special attribute
     */
    public String getSpecialAttribute() {
        return attribute;
    }

    // Comparator tanımlaması
    public static final Comparator<Session> DURATION_COMPARATOR = 
        Comparator.comparingInt(Session::getDuration);

    // Comparable metodunu implement etme
    @Override
    public int compareTo(Session other) {
        // Önce tarihe, sonra saate göre karşılaştır
        int dateComparison = this.date.compareTo(other.date);
        if (dateComparison != 0) {
            return dateComparison;
        }
        return this.time.compareTo(other.time);
    }

    @Override
    public String toString() {
        return date + " " + time + " - " + type + (subtype != null && !subtype.isEmpty() ? " (" + subtype + ")" : "");
    }
}