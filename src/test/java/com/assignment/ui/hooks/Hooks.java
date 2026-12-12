package com.assignment.ui.hooks;

import com.assignment.ui.base.DriverFactory;
import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hooks {
	@Before
	public void before() {
		DriverFactory.start();
	}

	@After
	public void after() {
		DriverFactory.stop();
	}
}