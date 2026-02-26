package com.Tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import com.Utils.WebDriverFactory;

@Listeners(com.Listeners.ExtentTestListeners.class)
public class BaseTest {
	
	public WebDriver driver;
	
	@BeforeMethod(alwaysRun=true)
	public void initDriver() {
		
		driver = WebDriverFactory.getDriver("chrome");
	    driver.manage().window().maximize();
	    driver.get("https://bstackdemo.com/");
	}
	
	@AfterMethod(alwaysRun=true)
	public void closeDriver() {
		
		if(driver != null) {
			
			driver.quit();
			WebDriverFactory.driver = null;
		}
	}
}
