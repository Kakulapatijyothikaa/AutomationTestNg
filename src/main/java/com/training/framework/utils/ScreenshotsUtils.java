package com.training.framework.utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import base.baseTest;

public class ScreenshotsUtils {

    public static String captureScreenshot(
    String screenshotName) {

        String path =
        System.getProperty("user.dir")
        + "/screenshots/"
        + screenshotName
        + ".png";

        try {

            File folder =
            new File("screenshots");

            if (!folder.exists()) {

                folder.mkdir();
            }

            File src =
            ((TakesScreenshot)
            baseTest.driver)
            .getScreenshotAs(
            OutputType.FILE);

            File dest =
            new File(path);

            FileUtils.copyFile(
            src, dest);

            System.out.println(
            "Screenshot Saved Successfully");

        } catch (IOException e) {

            e.printStackTrace();
        }

        return path;
    }
}