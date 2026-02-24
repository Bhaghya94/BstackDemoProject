package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Utils.WaitUtils;

public class CheckoutPage {
	
	WebDriver driver;
	WaitUtils wait;
	
	public CheckoutPage(WebDriver driver) {
		
		this.driver = driver;
		wait = new WaitUtils();
		wait.waitDriver(driver);
	}
	
	By checkoutBtn = By.xpath("//div[@class=\"buy-btn\"]");
	//By cartBtn = By.cssSelector(".bag");
	By cartBtn = By.xpath("//span[@class=\"bag__quantity\"]");
	
	By firstName = By.id("firstNameInput");
	By lastName = By.id("lastNameInput");
	By address = By.id("addressLine1Input");
	By state = By.id("provinceInput");
	By postCode = By.id("postCodeInput");
	By submitBtn = By.id("checkout-shipping-continue");
	By confirmMsg = By.id("confirmation-message");
	
	public void clickCheckout() {
		
		wait = new WaitUtils();
		wait.waitDriver(driver);
		
		wait.waitVisibility(checkoutBtn);
		
		//driver.findElement(cartBtn).click();
		driver.findElement(checkoutBtn).click();
	}
	
	public void checkoutForm(String fname, String lname, String addr, String st, String post) {
		
		wait = new WaitUtils();
		wait.waitDriver(driver);
		
		wait.waitVisibility(firstName);
		driver.findElement(firstName).sendKeys(fname);
		
		wait.waitVisibility(lastName);
		driver.findElement(lastName).sendKeys(lname);
		
		wait.waitVisibility(address);
		driver.findElement(address).sendKeys(addr);
		
		wait.waitVisibility(state);
		driver.findElement(state).sendKeys(st);
		
		wait.waitVisibility(postCode);
		driver.findElement(postCode).sendKeys(post);
		
		wait.waitVisibility(submitBtn);
		driver.findElement(submitBtn).click();
		
	}
	
	public String confirmationPage() {
		
		wait = new WaitUtils();
		wait.waitDriver(driver);
		
		wait.waitVisibility(confirmMsg);
		return driver.findElement(confirmMsg).getText();
	}
	
	public void clickContinueShopping() {
		
		wait = new WaitUtils();
		wait.waitDriver(driver);
		
		wait.waitVisibility(cartBtn);
		driver.findElement(cartBtn).click();
	}
}
