//package com.training.framework.pages;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class CartPage {
//	WebDriver driver;
////	By ProductName=(By.className("inventory_item_name"));
//	By cart =By.className("shopping_cart_link");
//	By checkOut=(By.id("checkout"));
//	public CartPage(WebDriver driver) {
//		this.driver=driver;
//	}
////	public void addItem() {
////		driver.findElement(ProductName).click();
////	}
//	public void CartItem() {
//		driver.findElement(cart).click();
//	}
//	public void checkout() {
//
//	    WebDriverWait wait =
//	    new WebDriverWait(driver,
//	    Duration.ofSeconds(10));
//
//	    wait.until(ExpectedConditions
//	            .elementToBeClickable(checkOut));
//
//	    driver.findElement(checkOut).click();
//
//	    System.out.println("Checkout button clicked");
//
//	    wait.until(ExpectedConditions
//	            .urlContains("checkout-step-one"));
//	}
//}



package com.training.framework.pages;
 
import java.time.Duration;
 
import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;
 
public class CartPage {
 
    WebDriver driver;

    WebDriverWait wait;
 
    public CartPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }
 
    // Locators

    By cart = By.className("shopping_cart_link");

    By checkout = By.id("checkout");
 
    // Click cart icon

    public void clickCart() {

        wait.until(ExpectedConditions.elementToBeClickable(cart)).click();

    }
 
    // Click checkout button

    public void clickCheckout() {

        wait.until(ExpectedConditions.elementToBeClickable(checkout)).click();

    }
 
    // 🔥 FINAL METHOD USED IN TEST

    public void cartDetails() {
 
      

        clickCart();
 
        

        wait.until(ExpectedConditions.urlContains("cart"));

        System.out.println("Cart Page URL: " + driver.getCurrentUrl());
 
        

        clickCheckout();
 
        wait.until(ExpectedConditions.urlContains("checkout-step-one"));

        System.out.println("Checkout Step One URL: " + driver.getCurrentUrl());

    }

}

 