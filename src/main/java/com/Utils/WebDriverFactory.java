package com.Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverFactory {
	
	public static WebDriver driver;
	
	public static WebDriver getDriver(String browserName) {
		
		if(driver == null) {
			
			if(browserName.contentEquals("chrome")) {
			
				driver = new ChromeDriver();
			}
			else if(browserName.contentEquals("edge")) {
				
				driver = new EdgeDriver();
			}
			else if(browserName.contentEquals("firefox")) {
				
				driver = new FirefoxDriver();
			}
			else {
				
				System.out.println("Provide the correct browser name");
			}
		}
		
		return driver;
	}
}
