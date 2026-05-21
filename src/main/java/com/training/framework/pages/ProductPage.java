package com.training.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {

	WebDriver driver;

	By addToCart =
	By.id("add-to-cart-sauce-labs-backpack");

	By addToCart2 =
			By.id("add-to-cart-sauce-labs-bike-light");
//	By cart =
//	By.className("shopping_cart_link");

	public ProductPage(WebDriver driver) {

		this.driver = driver;
	}

	public void addProduct() {

		driver.findElement(addToCart).click();
	}

	public void addProduct2() {

		driver.findElement(addToCart2).click();
	}
}