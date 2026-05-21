//package com.training.framework.pages;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class ContinuePage {
//
//	WebDriver driver;
//
//	By firstName = By.id("first-name");
//
//	By lastName = By.id("last-name");
//
//	By postalCode = By.id("postal-code");
//
//	By continueBtn = By.id("continue");
//
////	By finishBtn = By.id("finish");
//
//	public ContinuePage(WebDriver driver) {
//
//		this.driver = driver;
//	}
//
//	public void enterFirstName() {
//
//		driver.findElement(firstName)
//		.sendKeys("emily");
//	}
//
//	public void enterLastName() {
//
//		driver.findElement(lastName)
//		.sendKeys("johnson");
//	}
//
//	public void enterPostalCode() {
//
//		driver.findElement(postalCode)
//		.sendKeys("290112");
//	}
//
//	public void clickContinue() {
//
//	    driver.findElement(continueBtn).click();
//
//	    WebDriverWait wait =
//	    new WebDriverWait(driver,
//	    Duration.ofSeconds(10));
//
//	    wait.until(ExpectedConditions
//	            .urlToBe(
//	            "https://www.saucedemo.com/checkout-step-one.html"));
//	}
//	public void continueMethods() {
//
//	    WebDriverWait wait =
//	    new WebDriverWait(driver,
//	    Duration.ofSeconds(10));
//
//	    // wait until firstname field visible
//	    wait.until(ExpectedConditions
//	            .visibilityOfElementLocated(firstName));
//
//	    driver.findElement(firstName)
//	            .sendKeys("emily");
//
//	    driver.findElement(lastName)
//	            .sendKeys("johnson");
//
//	    driver.findElement(postalCode)
//	            .sendKeys("290112");
//
//	    driver.findElement(continueBtn)
//	            .click();
//	}

//	public void clickFinish() {
//
//		WebDriverWait wait =
//		new WebDriverWait(driver,
//		Duration.ofSeconds(10));
//
//		wait.until(
//		ExpectedConditions
//		.elementToBeClickable(finishBtn));
//
//		driver.findElement(finishBtn)
//		.click();
//	}
//}

package com.training.framework.pages;
 
import java.time.Duration;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
public class ContinuePage {
 
    WebDriver driver;
    WebDriverWait wait;
 
    public ContinuePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
 
    By firstName = By.id("first-name");
    By lastName = By.id("last-name");
    By zipCode = By.id("postal-code");
    By continueBtn = By.id("continue");
 
    public void enterFirstName(String fname) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).clear();
        driver.findElement(firstName).sendKeys(fname);
    }
 
    public void enterLastName(String lname) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastName)).clear();
        driver.findElement(lastName).sendKeys(lname);
    }
 
    public void enterPostalCode(String zip) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(zipCode)).clear();
        driver.findElement(zipCode).sendKeys(zip);
    }
 
    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
    }
    public void completeCheckout(String fname, String lname, String zip) {
 
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(fname);
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastName)).sendKeys(lname);
        wait.until(ExpectedConditions.visibilityOfElementLocated(zipCode)).sendKeys(zip);
 
        System.out.println("Entered First Name");
        System.out.println("Entered Last Name");
        System.out.println("Entered Zip");
 
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
 
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
 
        try {
            String error = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
            System.out.println("FORM ERROR: " + error);
            throw new RuntimeException("Form submission failed: " + error);
        } catch (Exception e) {
            System.out.println("No form error");
        }
 
        wait.until(ExpectedConditions.urlContains("checkout-step-two"));
 
        System.out.println("SUCCESS: Reached Step Two → " + driver.getCurrentUrl());
    }
}