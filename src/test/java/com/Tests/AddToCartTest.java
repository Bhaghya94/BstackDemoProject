package com.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Pages.CartPage;
import com.Pages.LoginPage;
import com.Pages.ProductPage;

public class AddToCartTest extends BaseTest{
  @Test
  public void TC_04_addSingleItem() {
	  
	  LoginPage login = new LoginPage(driver);
	  
	  login.clickSignIn();
	  
	  login.validLogin();
	  
	  CartPage cart = new CartPage(driver);
	  
	  ProductPage product = new ProductPage(driver);
	  
	  product.addFirstProductToCart();

	  String cartCount = cart.getCartCount();
	  Assert.assertEquals(cartCount, "1");

	  System.out.println("Test Pass!!! Single item added successfully");
	  System.out.println("Cart Count: " + cartCount);
  }
  
  @Test
  public void TC_05_addMultipleItems() {
	  
	  LoginPage login = new LoginPage(driver);
	  
	  login.clickSignIn();
	  
	  login.validLogin();
	  
	  CartPage cart = new CartPage(driver);

	  ProductPage product = new ProductPage(driver);
	  product.addMultipleProducts();

	  String cartCount = cart.getCartCount();
	  Assert.assertEquals(cartCount, "2");

	  System.out.println("Test Pass!!! Multiple items added successfully");
	  System.out.println("Cart Count after adding multiple items: " + cartCount);
  }
  
  @Test
  public void TC_06_removeItem() {
	  
	  LoginPage login = new LoginPage(driver);
	  
	  login.clickSignIn();
	  
	  login.validLogin();

	  ProductPage product = new ProductPage(driver);
	  product.addMultipleProducts();
	  
	  CartPage cart = new CartPage(driver);
	  cart.removeProduct();

	  String cartCount = cart.getCartCount();
	  Assert.assertEquals(cartCount, "1");

	  System.out.println("Test Pass!!! Item removed successfully");
	  System.out.println("Cart Count after item removal: " + cartCount);
  }
  
}
