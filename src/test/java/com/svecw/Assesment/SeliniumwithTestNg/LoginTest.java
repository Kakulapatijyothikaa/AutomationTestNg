//package com.svecw.Assesment.SeliniumwithTestNg;
//
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//import base.baseTest;
//
//import com.training.framework.pages.LoginPage;
//import com.training.framework.utils.ExcelReader;
//import com.training.framework.utils.ScreenshotsUtils;
//
//public class LoginTest extends baseTest {
//
//    @Test
//    public void verifyLoginTest() {
//
//    	String username =
//    			ExcelReader.getData(0, 1);
//
//    			String password =
//    			ExcelReader.getData(1, 1);
//
//    			System.out.println(username);
//    			System.out.println(password);
//
//    			LoginPage lp =
//    			new LoginPage(driver);
//
//    			lp.login(username, password);;
//
//        ScreenshotsUtils
//        .captureScreenshot("LoginSuccess");
//
//        String actualUrl =
//        driver.getCurrentUrl();
//
//        Assert.assertTrue(
//        actualUrl.contains("inventory"));
//
//        System.out.println(
//        "Login Successful");
//    }
//}
package com.svecw.Assesment.SeliniumwithTestNg;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.training.framework.listeners.TestListeners;
import com.training.framework.pages.LoginPage;
import com.training.framework.utils.ExcelReader;

import base.baseTest;

// Log4j imports
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Listeners(TestListeners.class)

public class LoginTest
extends baseTest {

    private static final Logger log =
    LogManager.getLogger(LoginTest.class);

    @DataProvider(name = "loginData")
    public Object[][] loginDataProvider() {

        return ExcelReader.getLoginData();
    }

    @Test(dataProvider = "loginData")
    public void verifyLoginTest(
    String username,
    String password) {

        log.info(
        "Testing with user : "
        + username);

        LoginPage lp =
        new LoginPage(driver);

        lp.login(username, password);

        String actualUrl =
        driver.getCurrentUrl();

        if (username.equals(
        "locked_out_user")) {

            Assert.assertFalse(
            actualUrl.contains(
            "inventory"));

        } else {

            Assert.assertTrue(
            actualUrl.contains(
            "inventory"));
        }

        log.info(
        "Test completed for : "
        + username);
    }
}