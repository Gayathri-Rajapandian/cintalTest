package com.assignment.ui.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/features", glue = { "com.assignment.ui.steps",
		"com.assignment.ui.hooks" }, plugin = { "pretty", "html:target/cucumber-reports/ui-report.html",
				"json:target/cucumber-reports/ui-report.json" }, monochrome = true)
public class UiTestRunner extends AbstractTestNGCucumberTests {
}