package com.svecw.Assesment.SeliniumwithTestNg;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.baseTest;

import com.training.framework.listeners.TestListeners;
import com.training.framework.pages.LoginPage;
import com.training.framework.pages.ProductPage;
import com.training.framework.utils.ExcelReader;
import com.training.framework.utils.ScreenshotsUtils;

// Log4j imports
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Listeners(TestListeners.class)

public class ProductTest
extends baseTest {

    // Logger object
    private static final Logger log =
    LogManager.getLogger(ProductTest.class);

    @Test
    public void addProductToCartTest() {

        log.info(
        "===== Product Test Started =====");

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

            // Product Page
            ProductPage pp =
            new ProductPage(driver);

            pp.addProduct();

            log.info(
            "First Product Added");

            pp.addProduct2();

            log.info(
            "Second Product Added");

            // Screenshot
            ScreenshotsUtils
            .captureScreenshot(
            "ProductPage");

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
            "inventory"));

            log.info(
            "Product Test Passed Successfully");

        } catch (Exception e) {

            log.error(
            "Product Test Failed");

            log.error(
            "Failure Reason : {}",
            e.getMessage());

            ScreenshotsUtils
            .captureScreenshot(
            "ProductTestFailed");

            throw e;
        }

        log.info(
        "===== Product Test Ended =====");
    }
}