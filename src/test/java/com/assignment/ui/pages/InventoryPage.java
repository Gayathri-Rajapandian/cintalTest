package com.assignment.ui.pages;

import com.assignment.ui.utils.SeleniumUtils;
import org.openqa.selenium.*;

public class InventoryPage {
	private final SeleniumUtils ui;
	private final By title = By.cssSelector("[data-test='title']"), add = By.cssSelector("[data-test^='add-to-cart']"),
			cart = By.className("shopping_cart_link");

	public InventoryPage(WebDriver d) {
		ui = new SeleniumUtils(d);
	}

	public boolean isDisplayed() {
		return ui.displayed(title);
	}

	public void addFirstProduct() {
		ui.click(add);
	}

	public void openCart() {
		ui.click(cart);
	}
}