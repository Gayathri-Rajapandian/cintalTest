package com.assignment.ui.pages;

import com.assignment.ui.utils.SeleniumUtils;
import org.openqa.selenium.*;

public class CartPage {
	private final SeleniumUtils ui;
	private final By item = By.className("cart_item"), checkout = By.id("checkout");

	public CartPage(WebDriver d) {
		ui = new SeleniumUtils(d);
	}

	public boolean hasItem() {
		return ui.displayed(item);
	}

	public void checkout() {
		ui.click(checkout);
	}
}