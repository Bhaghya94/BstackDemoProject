package com.Tests;

import static org.testng.Assert.assertFalse;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Pages.CheckoutPage;
import com.Pages.LoginPage;
import com.Pages.ProductPage;

public class CheckoutTest extends BaseTest{
  @Test
  public void TC_07_Valid_Placeorder() {
	  
	  LoginPage login = new LoginPage(driver);
	  
	  login.clickSignIn();
	  
	  login.validLogin();
	  
	  ProductPage product = new ProductPage(driver);
	  product.addMultipleProducts();
	  
	  CheckoutPage checkout = new CheckoutPage(driver);
	  
	  checkout.clickCheckout();
	  
	  checkout.checkoutForm("Test", "Test123", "RoseGarden", "MH", "12345");
	  
	  String confirmationMsg = checkout.confirmationPage();
	  Assert.assertTrue(confirmationMsg.contains("Your Order has been successfully placed."));
	  System.out.println("Test Pass!!! Order Placed Successfully");
	  
  }
  
  
  @Test
  public void TC_08_PlaceOrder_WithoutItems() {
	  
	  LoginPage login = new LoginPage(driver);
	  
	  login.clickSignIn();
	  
	  login.validLogin();
	  
	  CheckoutPage checkout = new CheckoutPage(driver);
	  
	  checkout.clickContinueShopping();
	  Assert.assertFalse(driver.getCurrentUrl().contains("checkout"));
	  System.out.println("Test Pass!!! Order cannot be placed without items");
  }
}
