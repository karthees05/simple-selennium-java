package com.example.steps;

import com.example.driver.DriverManager;
import com.example.pages.WebFormPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class WebFormSteps {
    private WebFormPage webFormPage;

    @Given("I am on the Selenium web form page")
    public void openWebFormPage() {
        webFormPage = new WebFormPage(DriverManager.getDriver()).open();
    }

    @When("I submit the web form with text {string}, password {string}, and message {string}")
    public void submitWebForm(String text, String password, String message) {
        webFormPage
                .enterText(text)
                .enterPassword(password)
                .enterMessage(message)
                .submit();
    }

    @Then("I should see the result message {string}")
    public void verifyResultMessage(String expectedMessage) {
        String actualMessage = webFormPage.resultMessage();
        if (!expectedMessage.equals(actualMessage)) {
            throw new AssertionError("Expected result message '" + expectedMessage + "' but was '" + actualMessage + "'.");
        }
    }
}
