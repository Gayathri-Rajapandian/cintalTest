package com.assignment.ui.utils;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class SeleniumUtils {
	private final WebDriverWait wait;

	public SeleniumUtils(WebDriver d) {
		wait = new WebDriverWait(d,
				Duration.ofSeconds(Long.parseLong(System.getProperty("explicitWaitSeconds", "15"))));
	}

	public void click(By by) {
		wait.until(ExpectedConditions.elementToBeClickable(by)).click();
	}

	public void type(By by, String value) {
		WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		e.clear();
		e.sendKeys(value);
	}

	public String text(By by) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(by)).getText();
	}

	public boolean displayed(By by) {
		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(by)).isDisplayed();
		} catch (TimeoutException e) {
			return false;
		}
		
	}
}