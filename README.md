# Simple Selenium Java Cucumber

A small Selenium Java project using Gradle, Cucumber, and the Page Object pattern.

## Requirements

- Java 17 or newer
- Gradle wrapper included
- Chrome and/or Firefox installed

## Run Tests

Chrome headed mode:

```bash
./gradlew test -Dbrowser=chrome -Dheadless=false
```

Chrome headless mode:

```bash
./gradlew test -Dbrowser=chrome -Dheadless=true
```

Firefox headed mode:

```bash
./gradlew test -Dbrowser=firefox -Dheadless=false
```

Firefox headless mode:

```bash
./gradlew test -Dbrowser=firefox -Dheadless=true
```

Run both Chrome and Firefox headless and generate separate reports:

```bash
./gradlew browserTest -Dheadless=true
```

Run both Chrome and Firefox headed:

```bash
./gradlew browserTest -Dheadless=false
```

Report locations:

```text
build/reports/cucumber/chrome/index.html
build/reports/cucumber/firefox/index.html
```

## CI

GitHub Actions runs the Cucumber tests in Chrome and Firefox headless mode:

```bash
./gradlew clean browserTest -Dheadless=true
```

The workflow uploads Cucumber reports from `build/reports/cucumber/`.

## Project Structure

```text
src/test/java/com/example/config
  Browser.java
  DriverFactory.java

src/test/java/com/example/driver
  DriverManager.java

src/test/java/com/example/hooks
  Hooks.java

src/test/java/com/example/pages
  BasePage.java
  WebFormPage.java

src/test/java/com/example/steps
  WebFormSteps.java

src/test/resources/features
  web_form.feature
```

`DriverFactory` creates Chrome or Firefox based on the `browser` system property.
`Hooks` owns browser setup and teardown for each Cucumber scenario.
Page classes in `pages` contain locators and UI actions.
