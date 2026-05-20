/**
@file Yoga.java
@brief This file serves as a demonstration file for the Yoga class.
@details This file contains the implementation of the Yoga class, which provides various mathematical operations.
*/
/**
@package com.fatima.nese.gokcenur.yoga
@brief The com.fatima.nese.gokcenur.yoga package contains all the classes and files related to the Yoga App.
*/
package com.fatima.nese.gokcenur.yoga;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

/**
@class Yoga
@brief This class represents a Yoga that performs mathematical operations.
@details The Yoga class provides methods to perform mathematical operations such as addition, subtraction, multiplication, and division. It also supports logging functionality using the logger object.
@author ugur.coruh
*/
public class Yoga {

  private static final String DEFAULT_USER_ID = "default_user"; // Temporary user ID
  public static Scanner scanner = new Scanner(System.in);
  private static List<Session> sessions = new ArrayList<>(); // In-memory session storage

  // Library data structures
  private static List<String> yogaPoses = new ArrayList<>();
  private static List<String> meditationTechniques = new ArrayList<>();
  private static List<String> breathingExercises = new ArrayList<>();
  private static Map<String, String> users = new HashMap<>();
  private static String loggedInUser = null; // The currently logged-in user

  public Yoga() {
    // Empty constructor since we don't need instance fields
  }

  /**
   * Get the currently logged in user
   * @return The username of the logged in user, or null if no user is logged in
   */
  public static String getLoggedInUser() {
    return loggedInUser;
  }

  /**
   * Set the logged in user
   * @param username The username to set as logged in
   */
  public static void setLoggedInUser(String username) {
    loggedInUser = username;
  }

  /**
   * Clear the console screen
   */
  public static void clearScreen() {
    try {
      if (System.getProperty("os.name").contains("Windows")) {
        new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
      } else {
        System.out.print("\033[H\033[2J");
        System.out.flush();
      }
    } catch (Exception e) {
      // If clearing fails, print multiple newlines as fallback
      for (int i = 0; i < 50; i++) {
       
      }
    }
  }

  public static void main(String[] args) {
    DatabaseHelper.initializeDatabase();
    initializeLibrary();
    boolean exit = false;

    while (!exit) {
      System.out.println("\n=== YOGA & MEDITATION SCHEDULER ===");
      System.out.println("1. Register");
      System.out.println("2. Login");
      System.out.println("3. Exit");
      System.out.print("\nChoose an option: ");
      int choice = getUserChoice(1, 3);

      if (choice == 1) {
        register();
      } else if (choice == 2) {
        boolean loginSuccess = false;
        while (!loginSuccess) {
          loginSuccess = login();
          if (!loginSuccess) {
            
            scanner.nextLine();
          }
        }
        if (loginSuccess) {
          while (mainMenu()) {
            // Main menu loop
          }
        }
      } else {
        exit = exitProgram();
      }
    }
    DatabaseHelper.closeConnection();
  }

  public static boolean register() {
    System.out.print("Choose a username: ");
    String username = scanner.next();

    if (DatabaseHelper.userExists(username)) {
      System.out.println("Username already exists! Try another.");
      return false;
    }

    System.out.print("Choose a password: ");
    String password = scanner.next();

    if (DatabaseHelper.registerUser(username, password)) {
      System.out.println("Registration successful! You can now log in.");
      return true;
    } else {
      System.out.println("Registration failed. Please try again.");
      return false;
    }
  }

  public static boolean login() {
    System.out.println("\n=== LOGIN ===");
    System.out.print("Username: ");
    String username = scanner.next();
    System.out.print("Password: ");
    String password = scanner.next();
    
    if (DatabaseHelper.validateUser(username, password)) {
      loggedInUser = username;
      System.out.println("\nWelcome, " + username + "!");
      return true;
    } else {
      System.out.println("\nInvalid username or password.");
      return false;
    }
  }

  public static boolean mainMenu() {
    System.out.println("\n=== MAIN MENU ===");
    System.out.println("1. Session Scheduling");
    System.out.println("2. Pose and Technique Library");
    System.out.println("3. Progress Tracking");
    System.out.println("4. Reminder for Daily Practice");
    System.out.println("5. Logout");
    System.out.print("\nChoose an option: ");
    int choice = getUserChoice(1, 5);

    if (choice == 1) {
      return sessionSchedulingMenu();
    } else if (choice == 2) {
      return libraryMenu();
    } else if (choice == 3) {
      return progressTrackingMenu();
    } else if (choice == 4) {
      return reminderMenu();
    } else {
      return logout();
    }
  }

  public static boolean logout() {
    System.out.println("Logging out...");
    loggedInUser = null;
    return false; // The main menu will exit once the user logs out.
  }

  public static boolean exitProgram() {
    System.out.println("Exiting the application...");
    System.out.println("Thank you for using Yoga/Meditation Scheduler. Goodbye!");
    return true;
  }

  /**
   * Get user input for menu choices
   * @param min Minimum valid choice
   * @param max Maximum valid choice
   * @return User's validated choice
   */
  public static int getUserChoice(int min, int max) {
    int choice = -1;
    boolean validInput = false;

    while (!validInput) {
      try {
        String input = scanner.nextLine();
        choice = Integer.parseInt(input);

        if (choice >= min && choice <= max) {
          validInput = true;
        }
      } catch (NumberFormatException e) {
        // Silently continue the loop
      }
    }

    return choice;
  }

  /**
   * Initialize the library with sample poses, meditation techniques, and breathing exercises
   * @return Whether initialization was successful
   */
  public static boolean initializeLibrary() {
    try {
      // Library is now initialized from database
      return true;
    } catch (Exception e) {
      System.out.println("Error initializing library: " + e.getMessage());
      return false;
    }
  }

  public static boolean libraryMenu() {
    boolean returnToMainMenu = false;

    while (!returnToMainMenu) {
      System.out.println("\n=== POSE & TECHNIQUE LIBRARY ===");
      System.out.println("1. Yoga Poses");
      System.out.println("2. Meditation Techniques");
      System.out.println("3. Breathing Exercises");
      System.out.println("4. Return to Main Menu");
      System.out.print("\nChoose an option: ");
      int choice = getUserChoice(1, 4);

      switch (choice) {
        case 1:
          if (!browsePoses()) {
            System.out.println("\nNo yoga poses available.");
          }
          break;
        case 2:
          if (!browseMeditationTechniques()) {
           
          }
          break;
        case 3:
          if (!browseBreathingExercises()) {
            System.out.println("\nNo breathing exercises available.");
          }
          break;
        case 4:
          returnToMainMenu = true;
          break;
      }
    }
    return true;
  }

  /**
   * Browse and view yoga poses
   * @return Whether the operation was successful
   */
  public static boolean browsePoses() {
    try {
      System.out.println("\n=== Yoga Poses ===");
      List<YogaPose> poses = DatabaseHelper.getAllYogaPoses();

      if (poses.isEmpty()) {
        System.out.println("No yoga poses available in the library.");
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
        return true;
      }

      System.out.println("\nAvailable Yoga Poses:");
      System.out.println("------------------------");

      for (int i = 0; i < poses.size(); i++) {
        YogaPose pose = poses.get(i);
        System.out.println("\n" + (i + 1) + ". " + pose.toString());
      }

      System.out.println("\nPress Enter to continue...");
      scanner.nextLine();
      return true;
    } catch (Exception e) {
      System.out.println("Error browsing poses: " + e.getMessage());
      return false;
    }
  }

  public static boolean browseMeditationTechniques() {
    try {
      System.out.println("\n=== MEDITATION TECHNIQUES ===");
      List<MeditationTechnique> techniques = DatabaseHelper.getAllMeditationTechniques();

      if (techniques.isEmpty()) {
        System.out.println("No meditation techniques available.");
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
        return true;
      }

      for (int i = 0; i < techniques.size(); i++) {
        MeditationTechnique technique = techniques.get(i);
        System.out.println("\n" + (i + 1) + ". " + technique.getName());
        System.out.println("   Description: " + technique.getDescription());
        System.out.println("   Difficulty: " + technique.getDifficultyLevel());
        System.out.println("   Benefits: " + technique.getBenefits());
        System.out.println("   Duration: " + technique.getRecommendedDuration() + " minutes");
      }

      System.out.print("\nPress Enter to continue...");
      scanner.nextLine();
      return true;
    } catch (Exception e) {
      System.out.println("\nError: Unable to load meditation techniques.");
      return false;
    }
  }

  private static boolean browseBreathingExercises() {
    try {
      System.out.println("\n=== BREATHING EXERCISES ===");
      List<BreathingExercise> exercises = DatabaseHelper.getAllBreathingExercises();

      if (exercises.isEmpty()) {
        System.out.println("No breathing exercises available.");
        
        scanner.nextLine();
        return true;
      }

      for (int i = 0; i < exercises.size(); i++) {
        BreathingExercise exercise = exercises.get(i);
        System.out.println("\n" + (i + 1) + ". " + exercise.getName());
        System.out.println("   Description: " + exercise.getDescription());
        System.out.println("   Difficulty: " + exercise.getDifficultyLevel());
        System.out.println("   Benefits: " + exercise.getBenefits());
        System.out.println("   Technique: " + exercise.getTechnique());
      }

      System.out.print("\nPress Enter to continue...");
      scanner.nextLine();
      return true;
    } catch (Exception e) {
      System.out.println("\nError: Unable to load breathing exercises.");
      return false;
    }
  }

  /**
   * Session Scheduling Menu
   * @return Whether the operation was successful
   */
  public static boolean sessionSchedulingMenu() {
    boolean returnToMainMenu = false;

    while (!returnToMainMenu) {
      System.out.println("\n=== Session Scheduling Menu ===");
      System.out.println("1. Schedule Yoga Session");
      System.out.println("2. Schedule Meditation Session");
      System.out.println("3. Schedule Breathing Exercise Session");
      System.out.println("4. View Scheduled Sessions");
      System.out.println("5. Return to Main Menu");
      System.out.print("\nChoose an option: ");
      int choice = getUserChoice(1, 5);

      switch (choice) {
        case 1:
          scheduleYogaSession();
          break;

        case 2:
          scheduleMeditationSession();
          break;

        case 3:
          scheduleBreathingExerciseSession();
          break;

        case 4:
          viewScheduledSessions();
          break;

        case 5:
          returnToMainMenu = true;
          break;
      }
    }

    return true;
  }

  /**
   * Schedule a Yoga Session
   * @return Whether the operation was successful
   */
  private static boolean scheduleYogaSession() {
    System.out.println("\n=== Schedule Yoga Session ===");
    // Get date
    LocalDate sessionDate = getSessionDate();

    if (sessionDate == null) return false;

    // Get time
    LocalTime sessionTime = getSessionTime();

    if (sessionTime == null) return false;

    // Get duration
    Integer duration = getSessionDuration();

    if (duration == null) return false;

    // Get available yoga poses from database
    List<YogaPose> poses = DatabaseHelper.getAllYogaPoses();

    if (poses.isEmpty()) {
      
      scanner.nextLine();
      return false;
    }

    // Display available yoga poses
    System.out.println("\nAvailable Yoga Poses:");
    System.out.println("------------------------");

    for (int i = 0; i < poses.size(); i++) {
      YogaPose pose = poses.get(i);
      System.out.println((i + 1) + ". " + pose.getName());
      System.out.println("   Sanskrit Name: " + pose.getSanskritName());
      System.out.println("   Description: " + pose.getDescription());
      System.out.println("   Difficulty: " + pose.getDifficultyLevel());
      System.out.println("   Benefits: " + pose.getBenefits());
      System.out.println("------------------------");
    }

    // Get pose selection
    System.out.print("\nEnter the number of the pose to practice: ");
    int poseChoice = getUserChoice(1, poses.size());
    YogaPose selectedPose = poses.get(poseChoice - 1);
    // Create the new session
    Session newSession = new Session(
      UUID.randomUUID().toString(),
      loggedInUser,
      sessionDate,
      sessionTime,
      duration,
      "Yoga",
      selectedPose.getName(),
      selectedPose.getDifficultyLevel()
    );

    // Save to database
    if (DatabaseHelper.saveSession(
          newSession.getId(),
          newSession.getUserId(),
          newSession.getDate(),
          newSession.getTime(),
          newSession.getDuration(),
          newSession.getType(),
          newSession.getSubtype(),
          newSession.getSpecialAttribute()
        )) {
      System.out.println("\nYoga session scheduled successfully!");
      System.out.println("Pose: " + selectedPose.getName());
      System.out.println("Date: " + sessionDate);
      System.out.println("Time: " + sessionTime);
      System.out.println("Duration: " + duration + " minutes");
    } else {
      System.out.println("\nFailed to schedule session. Please try again.");
    }

   
    scanner.nextLine();
    return true;
  }
  /**
   * Schedule a Meditation Session
   * @return Whether the operation was successful
   */
  private static boolean scheduleMeditationSession() {
    System.out.println("\n=== Schedule Meditation Session ===");
    // Get date
    LocalDate sessionDate = getSessionDate();

    if (sessionDate == null) return false;

    // Get time
    LocalTime sessionTime = getSessionTime();

    if (sessionTime == null) return false;

    // Get duration
    Integer duration = getSessionDuration();

    if (duration == null) return false;

    // Get available meditation techniques from database
    List<MeditationTechnique> techniques = DatabaseHelper.getAllMeditationTechniques();

    if (techniques.isEmpty()) {
      System.out.println("No meditation techniques available in the database.");
  
      scanner.nextLine();
      return false;
    }

    // Display available meditation techniques
    System.out.println("\nAvailable Meditation Techniques:");
    System.out.println("------------------------");

    for (int i = 0; i < techniques.size(); i++) {
      MeditationTechnique technique = techniques.get(i);
      System.out.println((i + 1) + ". " + technique.getName());
      System.out.println("   Description: " + technique.getDescription());
      System.out.println("   Difficulty: " + technique.getDifficultyLevel());
      System.out.println("   Benefits: " + technique.getBenefits());
      System.out.println("   Recommended Duration: " + technique.getRecommendedDuration());
      System.out.println("------------------------");
    }

    // Get technique selection
    System.out.print("\nEnter the number of the meditation technique to practice: ");
    int techniqueChoice = getUserChoice(1, techniques.size());
    MeditationTechnique selectedTechnique = techniques.get(techniqueChoice - 1);

    // Create the new session
    String sessionId = UUID.randomUUID().toString();
    Session newSession = new Session(
      sessionId,
      loggedInUser,
      sessionDate,
      sessionTime,
      duration,
      "Meditation",
      selectedTechnique.getName(),
      selectedTechnique.getDifficultyLevel()
    );

    // Save to database
    if (DatabaseHelper.saveSession(
      sessionId,
      loggedInUser,
      sessionDate,
      sessionTime,
      duration,
      "Meditation",
      selectedTechnique.getName(),
      selectedTechnique.getDifficultyLevel()
    )) {
      System.out.println("\nMeditation session scheduled successfully!");
      System.out.println("Technique: " + selectedTechnique.getName());
      System.out.println("Date: " + sessionDate);
      System.out.println("Time: " + sessionTime);
      System.out.println("Duration: " + duration + " minutes");
    } else {
      System.out.println("\nFailed to schedule session. Please try again.");
    }

    System.out.print("\nPress Enter to continue...");
    scanner.nextLine();
    return true;
  }

  /**
   * Schedule a Breathing Exercise Session
   * @return Whether the operation was successful
   */
  private static boolean scheduleBreathingExerciseSession() {
    System.out.println("\n=== Schedule Breathing Exercise Session ===");
    // Get date
    LocalDate sessionDate = getSessionDate();

    if (sessionDate == null) return false;

    // Get time
    LocalTime sessionTime = getSessionTime();

    if (sessionTime == null) return false;

    // Get duration
    Integer duration = getSessionDuration();

    if (duration == null) return false;

    // Get available breathing exercises from database
    List<BreathingExercise> exercises = DatabaseHelper.getAllBreathingExercises();

    if (exercises.isEmpty()) {
      System.out.println("No breathing exercises available in the database.");
     
      scanner.nextLine();
      return false;
    }

    // Display available breathing exercises
    System.out.println("\nAvailable Breathing Exercises:");
    System.out.println("------------------------");

    for (int i = 0; i < exercises.size(); i++) {
      BreathingExercise exercise = exercises.get(i);
      System.out.println((i + 1) + ". " + exercise.getName());
      System.out.println("   Description: " + exercise.getDescription());
      System.out.println("   Difficulty: " + exercise.getDifficultyLevel());
      System.out.println("   Benefits: " + exercise.getBenefits());
      System.out.println("   Technique: " + exercise.getTechnique());
      System.out.println("------------------------");
    }

    // Get exercise selection
    System.out.print("\nEnter the number of the breathing exercise to practice: ");
    int exerciseChoice = getUserChoice(1, exercises.size());
    BreathingExercise selectedExercise = exercises.get(exerciseChoice - 1);
    // Create the new session
    Session newSession = new Session(
      UUID.randomUUID().toString(),
      loggedInUser,
      sessionDate,
      sessionTime,
      duration,
      "Breathing Exercise",
      selectedExercise.getName(),
      selectedExercise.getDifficultyLevel()
    );

    // Save to database
    if (DatabaseHelper.saveSession(
          newSession.getId(),
          newSession.getUserId(),
          newSession.getDate(),
          newSession.getTime(),
          newSession.getDuration(),
          newSession.getType(),
          newSession.getSubtype(),
          newSession.getSpecialAttribute()
        )) {
      System.out.println("\nBreathing exercise session scheduled successfully!");
      System.out.println("Exercise: " + selectedExercise.getName());
      System.out.println("Date: " + sessionDate);
      System.out.println("Time: " + sessionTime);
      System.out.println("Duration: " + duration + " minutes");
    } else {
      System.out.println("\nFailed to schedule session. Please try again.");
    }

    System.out.print("\nPress Enter to continue...");
    scanner.nextLine();
    return true;
  }

  /**
   * Get date input
   * @return Entered date or null (if canceled)
   */
  private static LocalDate getSessionDate() {
    LocalDate sessionDate = null;
    boolean validDate = false;

    while (!validDate) {
      System.out.print("Enter session date (YYYY-MM-DD) or type 'x' to cancel: ");
      String dateInput = scanner.nextLine();

      if (dateInput.equalsIgnoreCase("x")) {
        return null;
      }

      try {
        sessionDate = LocalDate.parse(dateInput);

        if (sessionDate.isBefore(LocalDate.now())) {
          System.out.println("Date cannot be in the past. Please enter a future date.");
        } else {
          validDate = true;
        }
      } catch (DateTimeParseException e) {
        System.out.println("Invalid date format. Please use YYYY-MM-DD format.");
      }
    }

    return sessionDate;
  }

  /**
   * Get time input
   * @return Entered time or null (if canceled)
   */
  private static LocalTime getSessionTime() {
    LocalTime sessionTime = null;
    boolean validTime = false;

    while (!validTime) {
      System.out.print("Enter session time (HH:MM) or type 'x' to cancel: ");
      String timeInput = scanner.nextLine();

      if (timeInput.equalsIgnoreCase("x")) {
        return null;
      }

      try {
        sessionTime = LocalTime.parse(timeInput);
        validTime = true;
      } catch (DateTimeParseException e) {
        System.out.println("Invalid time format. Please use HH:MM format.");
      }
    }

    return sessionTime;
  }

  /**
   * Get duration input
   * @return Entered duration or null (if canceled)
   */
  private static Integer getSessionDuration() {
    Integer duration = null;
    boolean validDuration = false;

    while (!validDuration) {
      System.out.print("Enter session duration in minutes (15-120) or type 'x' to cancel: ");
      String durationInput = scanner.nextLine();

      if (durationInput.equalsIgnoreCase("x")) {
        return null;
      }

      try {
        duration = Integer.parseInt(durationInput);

        if (duration >= 15 && duration <= 120) {
          validDuration = true;
        } else {
          System.out.println("Duration must be between 15 and 120 minutes.");
        }
      } catch (NumberFormatException e) {
        System.out.println("Invalid input. Please enter a number.");
      }
    }

    return duration;
  }

  /**
   * View scheduled sessions
   * @return Always returns true
   */
  private static boolean viewScheduledSessions() {
    try {
      // Get sessions from database
      List<Session> filteredSessions = DatabaseHelper.getUserSessions(loggedInUser);
      
      System.out.println("\n=== Your Scheduled Sessions ===");
      
      if (filteredSessions == null || filteredSessions.isEmpty()) {
        System.out.println("You don't have any scheduled sessions yet.");
        System.out.print("\nPress Enter to return to the menu: ");
        scanner.nextLine();
        return true;
      }

      // Sort sessions by date and time
      Collections.sort(filteredSessions);
      
      DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH);
      DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

      for (int i = 0; i < filteredSessions.size(); i++) {
        Session session = filteredSessions.get(i);
        System.out.println("\n" + (i + 1) + ". " + session.getType() + " - " + session.getSubtype());
        System.out.println("   Date: " + session.getDate().format(dateFormatter));
        System.out.println("   Time: " + session.getTime().format(timeFormatter));
        System.out.println("   Duration: " + session.getDuration() + " minutes");

        if (session.getType().equals("Yoga")) {
          System.out.println("   Difficulty Level: " + session.getSpecialAttribute());
        } else {
          System.out.println("   Focus Area: " + session.getSpecialAttribute());
        }

        System.out.println("   -------------------------");
      }

      System.out.print("\nPress Enter to return to the menu: ");
      scanner.nextLine();
      return true;
    } catch (Exception e) {
      System.out.println("\nError viewing sessions: " + e.getMessage());
      System.out.print("\nPress Enter to return to the menu: ");
      scanner.nextLine();
      return true;
    }
  }

  /**
   * Progress Tracking Menu
   * @return Whether the operation was successful
   */
  public static boolean progressTrackingMenu() {
    boolean trackingMenu = true;
    boolean success = false;

    while (trackingMenu) {
      System.out.println("\n=== Progress Tracking ===");
      System.out.println("1. View Practice History");
      System.out.println("2. View Statistics");
      System.out.println("3. View Improvements");
      System.out.println("4. Return to Main Menu");
      System.out.print("\nChoose an option: ");
      int choice = getUserChoice(1, 4);

      switch (choice) {
        case 1:
          success = viewPracticeHistory();
          break;

        case 2:
          success = viewStatistics();
          break;

        case 3:
          success = viewImprovements();
          break;

        case 4:
          trackingMenu = false;
          break;
      }
    }

    return success;
  }

  /**
   * View practice history
   * @return Whether the operation was successful
   */
  public static boolean viewPracticeHistory() {
    System.out.println("\n=== Practice History ===");
    List<Session> userSessions = DatabaseHelper.getUserSessions(loggedInUser);

    if (userSessions.isEmpty()) {
      System.out.println("No practice sessions recorded yet.");
      System.out.print("\nPress Enter to continue...");
      scanner.nextLine();
      return false;
    }

    // Sort sessions by date and time (most recent first)
    Collections.sort(userSessions, Collections.reverseOrder());
    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
    DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
    System.out.println("\nYour Practice Sessions:");
    System.out.println("------------------------");

    for (Session session : userSessions) {
      System.out.println("Type: " + session.getType());
      System.out.println("Activity: " + session.getSubtype());
      System.out.println("Date: " + session.getDate().format(dateFormatter));
      System.out.println("Time: " + session.getTime().format(timeFormatter));
      System.out.println("Duration: " + session.getDuration() + " minutes");
      System.out.println("Level/Focus: " + session.getSpecialAttribute());
      System.out.println("------------------------");
    }

    System.out.print("\nPress Enter to continue...");
    scanner.nextLine();
    return true;
  }

  /**
   * View statistics
   * @return Whether the operation was successful
   */
  public static boolean viewStatistics() {
    System.out.println("\n=== Practice Statistics ===");
    List<Session> userSessions = DatabaseHelper.getUserSessions(loggedInUser);

    if (userSessions.isEmpty()) {
      System.out.println("No practice sessions recorded yet.");
      System.out.print("\nPress Enter to continue...");
      scanner.nextLine();
      return false;
    }

    // Calculate statistics
    int totalSessions = userSessions.size();
    int totalDuration = 0;
    Map<String, Integer> sessionsByType = new HashMap<>();
    Map<String, Integer> durationByType = new HashMap<>();
    Map<String, Integer> sessionsByLevel = new HashMap<>();

    for (Session session : userSessions) {
      totalDuration += session.getDuration();
      // Count sessions by type
      sessionsByType.merge(session.getType(), 1, Integer::sum);
      durationByType.merge(session.getType(), session.getDuration(), Integer::sum);
      // Count sessions by level
      sessionsByLevel.merge(session.getSpecialAttribute(), 1, Integer::sum);
    }

    // Display statistics
    System.out.println("\nOverall Statistics:");
    System.out.println("------------------------");
    System.out.println("Total Sessions: " + totalSessions);
    System.out.println("Total Practice Time: " + totalDuration + " minutes");
    System.out.println("Average Session Duration: " + (totalDuration / totalSessions) + " minutes");
    System.out.println("\nSessions by Type:");
    System.out.println("------------------------");

    for (Map.Entry<String, Integer> entry : sessionsByType.entrySet()) {
      System.out.println(entry.getKey() + ":");
      System.out.println("  Sessions: " + entry.getValue());
      System.out.println("  Total Duration: " + durationByType.get(entry.getKey()) + " minutes");
      System.out.println("  Average Duration: " + (durationByType.get(entry.getKey()) / entry.getValue()) + " minutes");
    }

    System.out.println("\nSessions by Level:");
    System.out.println("------------------------");

    for (Map.Entry<String, Integer> entry : sessionsByLevel.entrySet()) {
      System.out.println(entry.getKey() + ": " + entry.getValue() + " sessions");
    }

    System.out.print("\nPress Enter to continue...");
    scanner.nextLine();
    return true;
  }

  /**
   * View improvements
   * @return Whether the operation was successful
   */
  public static boolean viewImprovements() {
    System.out.println("\n=== Personal Improvements ===");
    List<Session> userSessions = DatabaseHelper.getUserSessions(loggedInUser);

    if (userSessions.isEmpty()) {
      System.out.println("No practice sessions recorded yet.");
      System.out.print("\nPress Enter to continue...");
      scanner.nextLine();
      return false;
    }

    // Sort sessions by date to track progression
    Collections.sort(userSessions);
    // Analyze progression through different levels
    Map<String, List<Session>> sessionsByType = new HashMap<>();

    for (Session session : userSessions) {
      sessionsByType.computeIfAbsent(session.getType(), k -> new ArrayList<>()).add(session);
    }

    System.out.println("\nYour Progress:");
    System.out.println("------------------------");

    for (Map.Entry<String, List<Session>> entry : sessionsByType.entrySet()) {
      String type = entry.getKey();
      List<Session> sessions = entry.getValue();
      System.out.println(type + " Progress:");
      System.out.println("  Total Sessions: " + sessions.size());
      // Track level progression
      Set<String> levels = new HashSet<>();

      for (Session session : sessions) {
        levels.add(session.getSpecialAttribute());
      }

      if (levels.size() > 1) {
        System.out.println("  Level Progression:");

        for (String level : levels) {
          long count = sessions.stream()
                       .filter(s -> s.getSpecialAttribute().equals(level))
                       .count();
          System.out.println("    " + level + ": " + count + " sessions");
        }
      }

      // Calculate average duration
      int totalDuration = sessions.stream()
                          .mapToInt(Session::getDuration)
                          .sum();
      System.out.println("  Average Duration: " + (totalDuration / sessions.size()) + " minutes");
      System.out.println("------------------------");
    }

    System.out.print("\nPress Enter to continue...");
    scanner.nextLine();
    return true;
  }

  /**
   * Reminder menu with enhanced integration
   * @return Whether the operation was successful
   */
  public static boolean reminderMenu() {
    boolean returnToMainMenu = false;

    while (!returnToMainMenu) {
      System.out.println("\n=== Reminder for Daily Practice ===");
      System.out.println("1. Create Reminder for Existing Session");
      System.out.println("2. View My Reminders");
      System.out.println("3. Delete Reminder");
      System.out.println("4. Return to Main Menu");
      System.out.print("\nChoose an option: ");
      int choice = getUserChoice(1, 4);

      switch (choice) {
        case 1:
          createReminderForExistingSession();
          break;

        case 2:
          viewReminders();
          break;

        case 3:
          deleteReminder();
          break;

        case 4:
          returnToMainMenu = true;
          break;
      }
    }

    return true;
  }

  public static boolean createReminderForExistingSession() {
    System.out.println("\n=== Create Reminder for Existing Session ===");
    // Get user's upcoming sessions
    List<Session> userSessions = DatabaseHelper.getUserSessions(loggedInUser);

    if (userSessions.isEmpty()) {
      
      scanner.nextLine();
      return false;
    }

    // Filter future sessions
    List<Session> futureSessions = userSessions.stream()
                                   .filter(session -> session.getDate().isAfter(LocalDate.now()) ||
                                           (session.getDate().equals(LocalDate.now()) &&
                                            session.getTime().isAfter(LocalTime.now())))
                                   .collect(Collectors.toList());

    if (futureSessions.isEmpty()) {
      System.out.println("You don't have any upcoming sessions.");
      System.out.print("\nPress Enter to continue...");
      scanner.nextLine();
      return false;
    }

    // Display upcoming sessions
    System.out.println("\nYour Upcoming Sessions:");
    System.out.println("------------------------");

    for (int i = 0; i < futureSessions.size(); i++) {
      Session session = futureSessions.get(i);
      System.out.println((i + 1) + ". " + session.getType() + " - " + session.getSubtype());
      System.out.println("   Date: " + session.getDate().format(DateTimeFormatter.ofPattern("dd MMMM yyyy")));
      System.out.println("   Time: " + session.getTime().format(DateTimeFormatter.ofPattern("HH:mm")));
      System.out.println("   Duration: " + session.getDuration() + " minutes");
      System.out.println("------------------------");
    }

    System.out.println((futureSessions.size() + 1) + ". Return to Reminder Menu");
    System.out.print("\nEnter the number of the session to create a reminder for (or " + (futureSessions.size() + 1) + " to return): ");
    int sessionChoice = getUserChoice(1, futureSessions.size() + 1);

    // If user chose to return
    if (sessionChoice == futureSessions.size() + 1) {
      return true;
    }

    Session selectedSession = futureSessions.get(sessionChoice - 1);
    // Get reminder time
    System.out.println("\nHow many minutes before the session would you like to be reminded?");
    System.out.println("Recommended: 15-30 minutes");
    System.out.print("Enter minutes (5-60): ");
    int reminderMinutes = getUserChoice(5, 60);
    // Get reminder message
    System.out.print("\nEnter a reminder message (or press Enter for default message): ");
    String message = scanner.nextLine();

    if (message.trim().isEmpty()) {
      message = "Reminder: Your " + selectedSession.getType() + " session with " +
                selectedSession.getSubtype() + " starts in " + reminderMinutes + " minutes!";
    }

    // Create and save reminder
    String reminderId = UUID.randomUUID().toString();
    if (DatabaseHelper.saveReminder(
            reminderId,
            loggedInUser,
            selectedSession.getDate(),
            selectedSession.getTime(),
            message
        )) {
      System.out.println("\nReminder created successfully!");
      System.out.println("You will be reminded " + reminderMinutes + " minutes before your session.");
    } else {
      System.out.println("\nFailed to create reminder. Please try again.");
    }

    System.out.print("\nPress Enter to continue...");
    scanner.nextLine();
    return true;
  }

  public static boolean viewReminders() {
    System.out.println("\n=== Your Reminders ===");
    List<Reminder> reminders = DatabaseHelper.getUserReminders(loggedInUser);

    if (reminders.isEmpty()) {
      System.out.println("You don't have any active reminders.");
      System.out.print("\nPress Enter to continue...");
      scanner.nextLine();
      return false;
    }

    // Sort reminders by date and time
    Collections.sort(reminders, (a, b) -> {
      int dateCompare = a.getDate().compareTo(b.getDate());
      return dateCompare != 0 ? dateCompare : a.getTime().compareTo(b.getTime());
    });
    // Display reminders
    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
    DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

    for (int i = 0; i < reminders.size(); i++) {
      Reminder reminder = reminders.get(i);
      System.out.println((i + 1) + ". Reminder: " + reminder.getMessage());
      System.out.println("   Date: " + reminder.getDate().format(dateFormatter));
      System.out.println("   Time: " + reminder.getTime().format(timeFormatter));
      System.out.println("------------------------");
    }

    System.out.print("\nPress Enter to continue...");
    scanner.nextLine();
    return true;
  }

  public static boolean deleteReminder() {
    System.out.println("\n=== Delete Reminder ===");
    List<Reminder> reminders = DatabaseHelper.getUserReminders(loggedInUser);

    if (reminders.isEmpty()) {
      System.out.println("You don't have any active reminders to delete.");
      System.out.print("\nPress Enter to continue...");
      scanner.nextLine();
      return false;
    }

    // Display reminders
    System.out.println("\nYour Active Reminders:");
    System.out.println("------------------------");

    for (int i = 0; i < reminders.size(); i++) {
      Reminder reminder = reminders.get(i);
      System.out.println((i + 1) + ". Reminder: " + reminder.getMessage());
      System.out.println("   Date: " + reminder.getDate().format(DateTimeFormatter.ofPattern("dd MMMM yyyy")));
      System.out.println("   Time: " + reminder.getTime().format(DateTimeFormatter.ofPattern("HH:mm")));
      System.out.println("------------------------");
    }

    System.out.println((reminders.size() + 1) + ". Return to Reminder Menu");
    System.out.print("\nEnter the number of the reminder to delete (or " + (reminders.size() + 1) + " to return): ");
    int reminderChoice = getUserChoice(1, reminders.size() + 1);

    // If user chose to return
    if (reminderChoice == reminders.size() + 1) {
      return true;
    }

    Reminder selectedReminder = reminders.get(reminderChoice - 1);
    // Confirm deletion
    System.out.println("\nAre you sure you want to delete this reminder?");
    System.out.println("1. Yes");
    System.out.println("2. No");
    System.out.print("\nChoose an option: ");
    int confirmChoice = getUserChoice(1, 2);

    if (confirmChoice == 1) {
      if (DatabaseHelper.deleteReminder(selectedReminder.getId())) {
        System.out.println("\nReminder deleted successfully!");
      } else {
       
      }
    } else {
      
    }

    System.out.print("\nPress Enter to continue...");
    scanner.nextLine();
    return true;
  }

  public static boolean addReminder(String message, LocalDate date, LocalTime time) {
    return DatabaseHelper.addReminder(message, date, time);
  }

public static void handleLoginFlow() {
	
}
}
