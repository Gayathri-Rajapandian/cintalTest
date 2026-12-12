package com.assignment.ui.pages;

import com.assignment.ui.utils.SeleniumUtils;
import org.openqa.selenium.*;

public class CheckoutPage {
	private final SeleniumUtils ui;
	private final By first = By.id("first-name"), last = By.id("last-name"), zip = By.id("postal-code"),
			next = By.id("continue"), finish = By.id("finish"),
			confirmation = By.cssSelector("[data-test='complete-header']");

	public CheckoutPage(WebDriver d) {
		ui = new SeleniumUtils(d);
	}

	public void enterInformation(String f, String l, String z) {
		ui.type(first, f);
		ui.type(last, l);
		ui.type(zip, z);
		ui.click(next);
	}

	public void finish() {
		ui.click(finish);
	}

	public String confirmation() {
		return ui.text(confirmation);
	}
}