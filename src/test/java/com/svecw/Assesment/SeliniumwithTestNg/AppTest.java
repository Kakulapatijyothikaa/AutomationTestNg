//package com.svecw.Assesment.SeliniumwithTestNg;
//
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//import base.baseTest;
//
//import com.training.framework.pages.LoginPage;
//import com.training.framework.pages.ProductPage;
//import com.training.framework.utils.ConfigReader;
//
//public class AppTest extends baseTest {
//
//	@Test
//	public void loginTest() {
//
//		LoginPage lp = new LoginPage(driver);
//
//		lp.login(
//		ConfigReader.getProperty("username"),
//		ConfigReader.getProperty("password"));
//
//		String actualUrl = driver.getCurrentUrl();
//
//		Assert.assertTrue(actualUrl.contains("inventory"));
//	}
//
//	@Test
//	public void addProductTest() {
//
//		LoginPage lp = new LoginPage(driver);
//
//		lp.login(
//		ConfigReader.getProperty("username"),
//		ConfigReader.getProperty("password"));
//
//		ProductPage pp = new ProductPage(driver);
//
//		pp.addProduct();
//
//		pp.clickCart();
//
//		String cartUrl = driver.getCurrentUrl();
//
//		Assert.assertTrue(cartUrl.contains("cart"));
//	}
//}