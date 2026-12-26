@ErrorValidation
Feature: Login errors
  A user who cannot log in sees the reason

  Scenario Outline: Login is refused for <name>
    Given I landed on Ecommerce Page
    When Logged in as <name>
    Then "Sorry, this user has been locked out." message is displayed

    Examples:
      | name            |
      | locked_out_user |
