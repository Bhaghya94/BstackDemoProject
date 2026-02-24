package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.Utils.WaitUtils;

public class ProductPage {
	
	WebDriver driver;
	WaitUtils wait;
	
	public ProductPage(WebDriver driver) {
		
		this.driver = driver;
		wait = new WaitUtils();
		wait.waitDriver(driver);
	}
	
	By addToCartBtn = By.cssSelector(".shelf-item__buy-btn");
	By addToCartBtn1 = By.xpath("//div[@id=\"1\"]//div[@class=\"shelf-item__buy-btn\"]");
	By addToCartBtn2 = By.xpath("//div[@id=\"2\"]//div[@class=\"shelf-item__buy-btn\"]");
	By removeBtn = By.xpath("//div[@class=\"shelf-item__del\"]");
	By cartBtn = By.xpath("//span[@class=\"bag__quantity\"]");
	By closeBtn = By.xpath("//div[@class=\"float-cart__close-btn\"]");
	By cartRemoveBtn = By.cssSelector(".shelf-item__del");
	
	public void addFirstProductToCart() {
		
		wait = new WaitUtils();
		wait.waitDriver(driver);
		wait.waitVisibility(addToCartBtn);
		
	    driver.findElement(addToCartBtn).click();
	}

	public void addMultipleProducts() {
		
		wait = new WaitUtils();
		wait.waitDriver(driver);
		wait.waitVisibility(addToCartBtn);
	    
		//driver.findElement(closeBtn).click();
		driver.findElement(addToCartBtn1).click();
		
		WebElement cartCloseBtn = driver.findElement(closeBtn);
		wait.waitClickable(cartCloseBtn);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", cartCloseBtn);
		
		driver.findElement(addToCartBtn2).click();
	}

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
