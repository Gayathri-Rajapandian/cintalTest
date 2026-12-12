# Java Automation Assignment

Starter project for the four QA exercises: UI automation (Selenium + Cucumber + POM), API automation (REST Assured), SQL validation, and CI/CD.

## Stack
Java 8+, Selenium WebDriver, Cucumber BDD, TestNG, REST Assured, Maven, Jenkins, GitHub Actions.

## Prerequisites
- JDK 8 or newer
- Maven 3.9+
- Google Chrome for UI tests
- Internet access to the public demo services

Selenium Manager handles ChromeDriver resolution in supported environments.

## Run
```bash
mvn clean test
```
Headless:
```bash
mvn clean test -Dheadless=true
```
API only:
```bash
mvn -Dtest=BookingApiTest test
```
UI only:
```bash
mvn -Dtest=UiTestRunner test
```

## Reports
- Surefire XML: `target/surefire-reports/`
- Cucumber HTML: `target/cucumber-reports/ui-report.html`
- Cucumber JSON: `target/cucumber-reports/ui-report.json`

## Exercise coverage
1. SauceDemo login Scenario Outline (valid/invalid), add to cart, checkout. Page classes separate locators/actions; SeleniumUtils centralizes waits and common interactions.
2. RESTful Booker create, fetch, schema validation, token generation, update, delete and post-delete verification. Negative tests cover no token, unknown ID and malformed JSON.
3. SQL queries are in `sql/solutions.sql`. PostgreSQL syntax is used; a MySQL interval alternative is commented.
4. GitHub Actions workflow and Jenkins pipeline execute headless tests and publish/archive reports.

## Parallel execution note
Parallel execution is not enabled by default in this starter. Before enabling it, configure Cucumber/TestNG parallel scenarios and confirm each scenario has an isolated WebDriver and test data. DriverFactory uses ThreadLocal WebDriver as a foundation, but thread-safe scenario state and runner configuration must also be validated.

## Publish to GitHub
Create an empty GitHub repository, then run:
```bash
git init
git add .
git commit -m "Add Java automation assignment"
git branch -M main
git remote add origin https://github.com/<username>/<repository>.git
git push -u origin main
```

This is a starter implementation and has not been executed against the live demo sites in this environment. Run it locally, inspect actual service responses, and resolve any environment-specific issues before submitting it as production-ready.

## Importing into Eclipse
Requires Eclipse IDE for Java Developers (includes m2e) and JDK 8+.
1. Extract the zip. Open the folder that directly contains `pom.xml`.
2. **File > Import > Maven > Existing Maven Projects** > Browse to that folder > Finish.
   (Alternatively, *General > Existing Projects into Workspace* also works because `.project` is included.)
3. Right-click the project > **Maven > Update Project** (Alt+F5), tick *Force Update*.
4. Install the *Cucumber Eclipse* plugin from the Marketplace if you want feature-file highlighting.
5. Run: right-click `UiTestRunner.java` > Run As > TestNG Test, or `mvn clean test` from the terminal.
