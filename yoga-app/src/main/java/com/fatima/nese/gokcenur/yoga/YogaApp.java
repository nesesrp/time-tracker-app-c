/**
@file YogaApp.java
@brief This file serves as the main application file for the Yoga App.
@details This file contains the entry point of the application, which is the main method. It initializes the necessary components and executes the Yoga App.
*/
/**
@package com.fatima.nese.gokcenur.yoga
@brief The com.fatima.nese.gokcenur.yoga package contains all the classes and files related to the Yoga App.
*/
package com.fatima.nese.gokcenur.yoga;

/**
 *
 * @class YogaApp
 * @brief This class represents the main application class for the Yoga App.
 * @details The YogaApp class provides the entry point for the Yoga App.
 *          It initializes the necessary components, performs calculations,
 *          and handles exceptions.
 * @author ugur.coruh
 */
public class YogaApp {
  
  /**
   * @brief The main entry point of the Yoga App.
   *
   * @details The main method is the starting point of the Yoga App. It
   *          initializes the necessary components, performs logging, displays a greeting
   *          message, and handles user input.
   *
   * @param args The command-line arguments passed to the application.
   */
  public static void main(String[] args) {
      try {
          // Call the Yoga class main method
          String[] yogaArgs = {};
          Yoga.main(yogaArgs);
          
          // Display application completion message
          System.out.println("Yoga/Meditation Session Scheduler application completed successfully.");
          
      } catch (Exception e) {
          // Display error message
          System.err.println("An error occurred while running the application: " + e.getMessage());
          e.printStackTrace();
      }
  }
}
