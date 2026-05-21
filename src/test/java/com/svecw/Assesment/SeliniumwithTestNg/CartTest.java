package com.svecw.Assesment.SeliniumwithTestNg;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.training.framework.listeners.TestListeners;
import com.training.framework.pages.CartPage;
import com.training.framework.pages.LoginPage;
import com.training.framework.pages.ProductPage;
import com.training.framework.utils.ExcelReader;
import com.training.framework.utils.ScreenshotsUtils;

// Log4j imports
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import base.baseTest;

@Listeners(TestListeners.class)

public class CartTest
extends baseTest {

    // Logger object
    private static final Logger log =
    LogManager.getLogger(CartTest.class);

    @Test
    public void addProductToCart() {

        log.info(
        "===== Cart Test Started =====");

        try {

            // Fetch data from Excel
            String username =
            ExcelReader.getData(1, 0);

            String password =
            ExcelReader.getData(1, 1);

            log.info(
            "Excel data fetched successfully");

            log.info(
            "Username : " + username);

            // Login
            LoginPage lp =
            new LoginPage(driver);

            lp.login(username, password);

            log.info(
            "Login Successful");

            // Add Products
            ProductPage pp =
            new ProductPage(driver);

            pp.addProduct();

            log.info(
            "First Product Added");

            pp.addProduct2();

            log.info(
            "Second Product Added");

            // Cart Page
            CartPage cp =
            new CartPage(driver);

            cp.cartDetails();

            log.info(
            "Navigated to Checkout Step One");

            // Screenshot
            ScreenshotsUtils
            .captureScreenshot(
            "CartPage");

            log.info(
            "Screenshot Captured");

            // Validation
            String currentUrl =
            driver.getCurrentUrl();

            log.info(
            "Current URL : "
            + currentUrl);

            Assert.assertTrue(
            currentUrl.contains(
            "checkout-step-one"));

            log.info(
            "Cart Test Passed Successfully");

            System.out.println(
            "Items added to cart and Process completed !!!");

        } catch (Exception e) {

            log.error(
            "Cart Test Failed");

            log.error(
            "Failure Reason : {}",
            e.getMessage());

            ScreenshotsUtils
            .captureScreenshot(
            "CartTestFailed");

            throw e;
        }

        log.info(
        "===== Cart Test Ended =====");
    }
}