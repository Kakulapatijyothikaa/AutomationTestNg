package com.svecw.Assesment.SeliniumwithTestNg;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.training.framework.ConfigReader;
import com.training.framework.pages.CartPage;
import com.training.framework.pages.ContinuePage;
import com.training.framework.pages.LoginPage;
import com.training.framework.pages.ProductPage;

import base.baseTest;

public class ContinueTest extends baseTest{
	@Test
	public void continueTest() {
		LoginPage lp=new LoginPage(driver);
		lp.login(ConfigReader.getProperty("username"),
				ConfigReader.getProperty("password"));
		ProductPage pp = new ProductPage(driver);

		pp.addProduct();

		pp.addProduct2();
		CartPage cp=new CartPage(driver);
		cp.cartDetails();

		System.out.println(driver.getCurrentUrl());

		ContinuePage cop1 =
		new ContinuePage(driver);

//		cop1.continueMethods();
		cop1.completeCheckout("jyothika", "johnson", "209112");

		System.out.println(driver.getCurrentUrl());
		
//		String url =driver.getCurrentUrl();
//		Assert.assertTrue(url.contains("checkout-step-one"));
		Assert.assertTrue(
		        driver.getCurrentUrl()
		        .contains("checkout-step-two"));

		        System.out.println(
		        "Checkout Step Two Page Opened");

		System.out.println("ThankYou Page recieved !!!");
	}
	

}
