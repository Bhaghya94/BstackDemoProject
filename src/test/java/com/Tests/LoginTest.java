package com.Tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Pages.LoginPage;

public class LoginTest extends BaseTest{
	
  @Test
  public void TC_01_ValidLogin() {
	  
	  LoginPage login = new LoginPage(driver);
	  
	  login.clickSignIn();
	  
	  login.validLogin();
	  
	  Assert.assertTrue(driver.getCurrentUrl().contains("signin"));
	  System.out.println("Test Pass!!! Login Successful");
  }
  
  @Test
  public void TC_02_InvalidLogin() {
	  
	  LoginPage login = new LoginPage(driver);

	  login.clickSignIn();
	  
	  login.emptyUsernameLogin();
	  
	  // Validate still on signin page
	  Assert.assertTrue(driver.getCurrentUrl().contains("signin"),
	            "User should not login with empty username");
	  
	  System.out.println("Test Pass!!! Login Failed for Empty Username");

	  login.emptyPasswordLogin();

	  // Validate still on signin page
	  Assert.assertTrue(driver.getCurrentUrl().contains("signin"),
	            "User should not login with empty password");

	  System.out.println("Test Pass!!! Login Failed for Empty Password");
  
  }
  
  @Test
  public void TC_03_EmptyLogin() {
	  
	  LoginPage login = new LoginPage(driver);
	  
	  login.clickSignIn();
	  
	  login.emptyLogin();
	  
	  // Validate still on signin page
	  Assert.assertTrue(driver.getCurrentUrl().contains("signin"),
		        "User should not login with empty username & password");
	  System.out.println("Test Pass!!! Login Failed for Both Username & Password Empty");
  }
}
