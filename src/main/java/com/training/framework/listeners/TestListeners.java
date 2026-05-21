package com.training.framework.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.training.framework.utils.ScreenshotsUtils;

// Log4j imports
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

// Extent Report imports
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import com.training.framework.reports.ExtentManager;

public class TestListeners
implements ITestListener {

    // Logger object
    private static final Logger log =
    LogManager.getLogger(TestListeners.class);

    // Extent Report object
    ExtentReports extent =
    ExtentManager.getReport();

    ExtentTest test;

    @Override
    public void onStart(
    ITestContext context) {

        log.info(
        "===== Test Execution Started =====");
    }

    @Override
    public void onTestStart(
    ITestResult result) {

        log.info(
        "===== Test Started : "
        + result.getName()
        + " =====");

        // Create test in report
        test = extent.createTest(
        result.getName());
    }

    @Override
    public void onTestSuccess(
    ITestResult result) {

        log.info(
        "===== Test Passed : "
        + result.getName()
        + " =====");

        // Pass status in report
        test.pass("Test Passed");
    }
    @Override
    public void onTestFailure(
    ITestResult result) {

        log.error(
        "===== Test Failed : "
        + result.getName()
        + " =====");

        log.error(
        "Failure Reason : "
        + result.getThrowable());

        try {

            String path =
            ScreenshotsUtils
            .captureScreenshot(
            result.getName());

            test.fail(
            result.getThrowable());

            test.addScreenCaptureFromPath(
            path);

            log.info(
            "Screenshot Attached to Report");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(
    ITestResult result) {

        log.warn(
        "===== Test Skipped : "
        + result.getName()
        + " =====");

        // Skip status in report
        test.skip("Test Skipped");
    }

    @Override
    public void onFinish(
    ITestContext context) {

        log.info(
        "===== Test Execution Finished =====");

        // Save report
        extent.flush();
    }
}