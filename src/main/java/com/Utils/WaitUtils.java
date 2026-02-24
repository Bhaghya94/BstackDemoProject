package com.Utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public void waitDriver(WebDriver driver) {
		
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	
	public void waitVisibility(By locator) {
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public void waitClickable(WebElement element ) {
		
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

}
