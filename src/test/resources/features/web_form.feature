Feature: Selenium web form

  Scenario: Submit the Selenium web form
    Given I am on the Selenium web form page
    When I submit the web form with text "Selenium Java", password "secret", and message "Page object pattern example"
    Then I should see the result message "Received!"
