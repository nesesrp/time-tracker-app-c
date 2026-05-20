/**
 * @file MeditationTechnique.java
 * @brief This file contains the MeditationTechnique class implementation.
 * @details The MeditationTechnique class represents a meditation technique in the yoga application,
 *          storing information about the technique's name, description, benefits, difficulty level,
 *          and recommended duration.
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024-03-19
 */

package com.fatima.nese.gokcenur.yoga;

/**
 * @class MeditationTechnique
 * @brief A class representing a meditation technique in the yoga application.
 * @details This class stores and manages information about meditation techniques,
 *          including their identification, name, description, benefits, difficulty level,
 *          and recommended duration.
 */
public class MeditationTechnique {
    private String id;
    private String name;
    private String description;
    private String benefits;
    private String difficultyLevel;
    private int recommendedDuration;

    /**
     * @brief Constructor for creating a new MeditationTechnique instance.
     * @param id The unique identifier for the meditation technique
     * @param name The name of the meditation technique
     * @param description A detailed description of the technique
     * @param benefits The benefits of practicing this technique
     * @param difficultyLevel The difficulty level of the technique
     * @param recommendedDuration The recommended duration in minutes
     */
    public MeditationTechnique(String id, String name, String description, String benefits, String difficultyLevel, int recommendedDuration) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.benefits = benefits;
        this.difficultyLevel = difficultyLevel;
        this.recommendedDuration = recommendedDuration;
    }

    /**
     * @brief Gets the unique identifier of the meditation technique.
     * @return The ID of the meditation technique
     */
    public String getId() {
        return id;
    }

    /**
     * @brief Gets the name of the meditation technique.
     * @return The name of the meditation technique
     */
    public String getName() {
        return name;
    }

    /**
     * @brief Gets the description of the meditation technique.
     * @return The description of the meditation technique
     */
    public String getDescription() {
        return description;
    }

    /**
     * @brief Gets the benefits of the meditation technique.
     * @return The benefits of the meditation technique
     */
    public String getBenefits() {
        return benefits;
    }

    /**
     * @brief Gets the recommended duration of the meditation technique.
     * @return The recommended duration in minutes
     */
    public int getRecommendedDuration() {
        return recommendedDuration;
    }

    /**
     * @brief Gets the difficulty level of the meditation technique.
     * @return The difficulty level of the meditation technique
     */
    public String getDifficultyLevel() {
        return difficultyLevel;
    }
}