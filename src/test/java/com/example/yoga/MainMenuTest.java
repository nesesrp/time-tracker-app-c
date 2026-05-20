package com.example.yoga;

import org.junit.Test;
import static org.mockito.Mockito.*;

public class MainMenuTest {

  @Test
  public void testRegister() {
    // Test successful registration
    when(scanner.nextLine())
    .thenReturn("testuser")  // username
    .thenReturn("testpass")  // password
    .thenReturn("testpass"); // confirm password
    when(yoga.register(anyString(), anyString())).thenReturn(true);
    mainMenu.register();
    verify(yoga).register("testuser", "testpass");
    // Test password mismatch
    when(scanner.nextLine())
    .thenReturn("testuser")  // username
    .thenReturn("testpass")  // password
    .thenReturn("wrongpass"); // confirm password
    mainMenu.register();
    verify(yoga, never()).register("testuser", "wrongpass");
    // Test registration failure
    when(scanner.nextLine())
    .thenReturn("testuser")  // username
    .thenReturn("testpass")  // password
    .thenReturn("testpass"); // confirm password
    when(yoga.register(anyString(), anyString())).thenReturn(false);
    mainMenu.register();
    verify(yoga, times(2)).register("testuser", "testpass");
  }

  @Test
  public void testLogin() {
    // Test successful login
    when(scanner.nextLine())
    .thenReturn("testuser")  // username
    .thenReturn("testpass"); // password
    when(yoga.login(anyString(), anyString())).thenReturn(true);
    mainMenu.login();
    verify(yoga).login("testuser", "testpass");
    // Test failed login
    when(scanner.nextLine())
    .thenReturn("testuser")  // username
    .thenReturn("wrongpass"); // password
    when(yoga.login(anyString(), anyString())).thenReturn(false);
    mainMenu.login();
    verify(yoga).login("testuser", "wrongpass");
  }
}
