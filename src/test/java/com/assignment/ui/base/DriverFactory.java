package com.assignment.ui.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverFactory {
	private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

	private DriverFactory() {
	}

	public static void start() {
		ChromeOptions options = new ChromeOptions();
		if (Boolean.parseBoolean(Config.get("headless", "false")))
			options.addArguments("--headless=new");
		options.addArguments("--window-size=1440,1000", "--disable-dev-shm-usage", "--no-sandbox");
		DRIVER.set(new ChromeDriver(options));
	}

	public static WebDriver get() {
		if (DRIVER.get() == null)
			throw new IllegalStateException("Driver not initialized");
		return DRIVER.get();
	}

	public static void stop() {
		if (DRIVER.get() != null) {
			DRIVER.get().quit();
			DRIVER.remove();
		}
	}
}