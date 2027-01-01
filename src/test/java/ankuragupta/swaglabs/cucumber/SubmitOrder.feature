@Regression
Feature: Purchase Order
  A customer can buy a product from the website

  Scenario Outline: Order <productName>
    Given I landed on Ecommerce Page
    And Logged in
    When I add product <productName> to Cart
    And Checkout <productName> and submit the order
    Then "Thank you for your order!" message is displayed on OrderPage

    Examples:
      | productName              |
      | Sauce Labs Fleece Jacket |
      | Sauce Labs Backpack      |
