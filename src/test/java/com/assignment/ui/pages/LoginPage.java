package com.assignment.ui.pages;

import com.assignment.ui.utils.SeleniumUtils;
import org.openqa.selenium.*;

public class LoginPage {
	private final WebDriver driver;
	private final SeleniumUtils ui;
	private final By username = By.id("user-name"), password = By.id("password"), login = By.id("login-button"),
			error = By.cssSelector("[data-test='error']");

	public LoginPage(WebDriver d) {
		driver = d;
		ui = new SeleniumUtils(d);
	}

	public void open(String url) {
		driver.get(url);
	}

	public void login(String user, String pass) {
		ui.type(username, user);
		ui.type(password, pass);
		ui.click(login);
	}

	public String errorMessage() {
		return ui.text(error);
	}
}