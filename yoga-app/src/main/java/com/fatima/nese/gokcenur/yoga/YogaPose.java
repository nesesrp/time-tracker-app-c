/**
 * @file YogaPose.java
 * @brief This file contains the YogaPose class implementation.
 * @details The YogaPose class represents a yoga pose in the application,
 *          storing information about the pose's name, description, benefits,
 *          difficulty level, and category.
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024-03-19
 */

package com.fatima.nese.gokcenur.yoga;

/**
 * @class YogaPose
 * @brief A class representing a yoga pose in the application.
 * @details This class stores and manages information about yoga poses,
 *          including their identification, name, description, benefits,
 *          difficulty level, and category.
 */
public class YogaPose {
    private String id;
    private String name;
    private String sanskritName;
    private String description;
    private String difficultyLevel;
    private String benefits;

    /**
     * @brief Constructor for creating a new YogaPose instance.
     * @param id The unique identifier for the yoga pose
     * @param name The name of the yoga pose
     * @param sanskritName The Sanskrit name of the yoga pose
     * @param description A detailed description of the pose
     * @param difficultyLevel The difficulty level of the pose
     * @param benefits The benefits of practicing this pose
     */
    public YogaPose(String id, String name, String sanskritName, String description, String difficultyLevel, String benefits) {
        this.id = id;
        this.name = name;
        this.sanskritName = sanskritName;
        this.description = description;
        this.difficultyLevel = difficultyLevel;
        this.benefits = benefits;
    }

    /**
     * @brief Gets the unique identifier of the yoga pose.
     * @return The ID of the yoga pose
     */
    public String getId() {
        return id;
    }

    /**
     * @brief Gets the name of the yoga pose.
     * @return The name of the yoga pose
     */
    public String getName() {
        return name;
    }

    /**
     * @brief Gets the Sanskrit name of the yoga pose.
     * @return The Sanskrit name of the yoga pose
     */
    public String getSanskritName() {
        return sanskritName;
    }

    /**
     * @brief Gets the description of the yoga pose.
     * @return The description of the yoga pose
     */
    public String getDescription() {
        return description;
    }

    /**
     * @brief Gets the difficulty level of the yoga pose.
     * @return The difficulty level of the yoga pose
     */
    public String getDifficultyLevel() {
        return difficultyLevel;
    }

    /**
     * @brief Gets the benefits of the yoga pose.
     * @return The benefits of the yoga pose
     */
    public String getBenefits() {
        return benefits;
    }

    @Override
    public String toString() {
        return String.format("%s (%s)\nDifficulty: %s\nDescription: %s\nBenefits: %s",
            name, sanskritName, difficultyLevel, description, benefits);
    }
}