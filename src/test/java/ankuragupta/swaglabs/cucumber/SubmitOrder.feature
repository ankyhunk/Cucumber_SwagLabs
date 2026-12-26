@Regression
Feature: Purchase an order
  A customer can buy a product from the website

  Scenario Outline: Order <productName>
    Given I landed on Ecommerce Page
    And Logged in as <name>
    When I add product <productName> to Cart
    And Checkout <productName> and submit the order
    Then "Thank you for your order!" message is displayed on OrderPage

    Examples:
      | name          | productName              |
      | standard_user | Sauce Labs Fleece Jacket |
      | standard_user | Sauce Labs Backpack      |
