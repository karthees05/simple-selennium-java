package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WebFormPage extends BasePage {
    private static final String URL = "https://www.selenium.dev/selenium/web/web-form.html";

    private final By textInput = By.name("my-text");
    private final By passwordInput = By.name("my-password");
    private final By textArea = By.name("my-textarea");
    private final By submitButton = By.cssSelector("button[type='submit']");
    private final By resultMessage = By.id("message");

    public WebFormPage(WebDriver driver) {
        super(driver);
    }

    public WebFormPage open() {
        driver.get(URL);
        visible(textInput);
        return this;
    }

    public WebFormPage enterText(String value) {
        type(textInput, value);
        return this;
    }

    public WebFormPage enterPassword(String value) {
        type(passwordInput, value);
        return this;
    }

    public WebFormPage enterMessage(String value) {
        type(textArea, value);
        return this;
    }

    public WebFormPage submit() {
        click(submitButton);
        return this;
    }

    public String resultMessage() {
        return textOf(resultMessage);
    }
}
