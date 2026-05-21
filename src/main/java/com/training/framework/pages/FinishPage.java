package com.training.framework.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FinishPage {
	WebDriver driver;
	By FinishBtn=By.id("finish");
	public FinishPage(WebDriver driver) {
		this.driver=driver;
	}
	public void FinishButton() {
		WebDriverWait wait =
				new WebDriverWait(driver,
				Duration.ofSeconds(10));

				wait.until(
				ExpectedConditions
				.elementToBeClickable(FinishBtn));
		driver.findElement(FinishBtn).click();
	}

}
