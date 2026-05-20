/**
 * @file BreathingExercise.java
 * @brief This file contains the BreathingExercise class implementation.
 * @details The BreathingExercise class represents a breathing exercise in the yoga application,
 *          storing information about the exercise's name, description, technique, difficulty level,
 *          and benefits.
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024-03-19
 */

package com.fatima.nese.gokcenur.yoga;

/**
 * @class BreathingExercise
 * @brief A class representing a breathing exercise in the yoga application.
 * @details This class stores and manages information about breathing exercises,
 *          including their identification, name, description, technique, difficulty level,
 *          and associated benefits.
 */
public class BreathingExercise {
    private String id;
    private String name;
    private String description;
    private String technique;
    private String difficultyLevel;
    private String benefits;

    /**
     * @brief Constructor for creating a new BreathingExercise instance.
     * @param id The unique identifier for the breathing exercise
     * @param name The name of the breathing exercise
     * @param description A detailed description of the exercise
     * @param technique The specific technique used in the exercise
     * @param difficultyLevel The difficulty level of the exercise
     * @param benefits The benefits of practicing this exercise
     */
    public BreathingExercise(String id, String name, String description,
                             String technique, String difficultyLevel, String benefits) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.technique = technique;
        this.difficultyLevel = difficultyLevel;
        this.benefits = benefits;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getTechnique() {
        return technique;
    }

    public String getDifficultyLevel() {
        return difficultyLevel;
    }

    public String getBenefits() {
        return benefits;
    }

    @Override
    public String toString() {
        return String.format("%s\nDifficulty: %s\nDescription: %s\nTechnique: %s\nBenefits: %s",
            name, difficultyLevel, description, technique, benefits);
    }
} 