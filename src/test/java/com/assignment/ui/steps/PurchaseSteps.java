package com.assignment.ui.steps;

import com.assignment.ui.base.*;
import com.assignment.ui.pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class PurchaseSteps {
	private LoginPage login;
	private InventoryPage inventory;
	private CartPage cart;
	private CheckoutPage checkout;

	
	@Given("user opens the SauceDemo application")
	public void open() {
		
		login = new LoginPage(DriverFactory.get());
		inventory = new InventoryPage(DriverFactory.get());
		cart = new CartPage(DriverFactory.get());
		checkout = new CheckoutPage(DriverFactory.get());
		login.open(Config.get("ui.baseUrl", "https://www.saucedemo.com/"));
	}

	@When("user enters username {string}")
	public void username(String u) {
		DriverFactory.get().findElement(org.openqa.selenium.By.id("user-name")).sendKeys(u);
	}

	@When("user enters password {string}")
	public void password(String p) {
		DriverFactory.get().findElement(org.openqa.selenium.By.id("password")).sendKeys(p);
	}

	@When("user clicks on login button")
	public void clickLogin() {
		DriverFactory.get().findElement(org.openqa.selenium.By.id("login-button")).click();
	}

	@Then("login result should be {string}")
	public void result(String r) {
		if (r.equals("success"))
			Assert.assertTrue(inventory.isDisplayed());
		else
			Assert.assertTrue(login.errorMessage().length() > 0);
	}

	@Given("user logs in with valid credentials")
	public void validLogin() {
		login.login("standard_user", "secret_sauce");
		Assert.assertTrue(inventory.isDisplayed());
	}

	@When("user adds a product to the cart")
	public void add() {
		inventory.addFirstProduct();
	}

	@Then("product should be displayed in the cart")
	public void cartHasItem() {
		inventory.openCart();
		Assert.assertTrue(cart.hasItem());
	}

	@When("user proceeds to checkout")
	public void proceed() {
		inventory.openCart();
		cart.checkout();
	}

	@When("user enters checkout information")
	public void information() {
		checkout.enterInformation("Test", "User", "600001");
	}

	@When("user completes the order")
	public void finish() {
		checkout.finish();
	}

	@Then("order confirmation should be displayed")
	public void confirmation() {
		Assert.assertTrue(checkout.confirmation().toLowerCase().contains("thank you"));
	}
}