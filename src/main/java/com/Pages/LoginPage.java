package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;

import com.Utils.WaitUtils;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		
		this.driver = driver;
	}
	
	By signin = By.id("signin");
	By username = By.id("username");
	By selectUser = By.xpath("//div[text()='demouser']");
	By password = By.id("password");
	By selectPassword = By.xpath("//div[text()='testingisfun99']");
	By loginBtn = By.id("login-btn");
	
	By errorMessage = By.xpath("//div[contains(@class,'api-error')]");
	
	public void clickSignIn() {
		 
		driver.findElement(signin).click();
	}
	
	public void validLogin() {
		
		WaitUtils wait = new WaitUtils();
		
		wait.waitDriver(driver);
		wait.waitVisibility(username);	
		driver.findElement(username).click();
		driver.findElement(selectUser).click();
		wait.waitVisibility(password);
		driver.findElement(password).click();
		driver.findElement(selectPassword).click();
		driver.findElement(loginBtn).click();
	}
	
	public void emptyPasswordLogin() {

		WaitUtils wait = new WaitUtils();
		
		wait.waitDriver(driver);

	    // Select valid username
		wait.waitVisibility(username);	
	    driver.findElement(username).click();
	    driver.findElement(By.xpath("//div[text()='fav_user']")).click();

	    driver.findElement(loginBtn).click();
	    
	}
	
	public void emptyUsernameLogin() {
		
		WaitUtils wait = new WaitUtils();
		
		wait.waitDriver(driver);

		wait.waitVisibility(password);
		driver.findElement(password).click();
		driver.findElement(selectPassword).click();
		driver.findElement(loginBtn).click();
		
	}
	
	public void emptyLogin() {
		
		WaitUtils wait = new WaitUtils();

		wait.waitDriver(driver);
		
		wait.waitVisibility(loginBtn);
		driver.findElement(loginBtn).click();
		
	}
	
//	public String getErrorMessage() {
//		
//		System.out.println("Current URL: " + driver.getCurrentUrl());
//		System.out.println("Page Source: " + driver.getPageSource());
//		
//		WaitUtils wait = new WaitUtils();
//		wait.waitDriver(driver);
//		
//		try {
//			wait.waitVisibility(errorMessage);
//			return driver.findElement(errorMessage).getText();
//		}
//		catch(TimeoutException e) {
//	        System.out.println("Error message not displayed!");
//	        return "";
//	    }
//	}

}
