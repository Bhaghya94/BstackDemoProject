package com.Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.Utils.WaitUtils;

public class CartPage {
	
	WebDriver driver;
	WaitUtils wait;
	
	public CartPage(WebDriver driver) {
		
		this.driver = driver;
		wait = new WaitUtils();
		wait.waitDriver(driver);
	}
	

}
