package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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
	
	By cartRemoveBtn = By.cssSelector(".shelf-item__del");
	By cartBtn = By.xpath("//span[@class=\"bag__quantity\"]");
	
	public void removeProduct() {
		
		WebElement delete = driver.findElement(cartRemoveBtn);
		
		wait = new WaitUtils();
		wait.waitDriver(driver);
		
		wait.waitClickable(delete);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", delete);

	}
	
	public String getCartCount() {
		
		 wait.waitVisibility(cartBtn);
	    return driver.findElement(cartBtn).getText().trim();
	}

}
