
Feature: End-to-end purchase flow on SauceDemo

  @E2E @Smoke
  Scenario: Complete purchase of Sauce Labs Backpack successfully
    Given the user is on the SauceDemo login page
    When the user enters username "standard_user"
    And the user enters password "secret_sauce"
    And the user clicks the login button
    Then the inventory page should be displayed

    When the user selects the product "Sauce Labs Backpack"
    Then the product details page should be displayed
    And the product name should be "Sauce Labs Backpack"
    And the product price should be displayed

    When the user clicks the Add to Cart button
    Then the product should be added to the shopping cart

    When the user opens the shopping cart
    Then the cart product name should be "Sauce Labs Backpack"
    And the cart product price should match the product details price

    When the user clicks the Checkout button
    And the user enters a random first name
    And the user enters a random last name
    And the user enters a random postal code
    And the user clicks the Continue button
    Then the checkout overview page should be displayed

    And the overview product name should be "Sauce Labs Backpack"
    And the overview product price should match the product details price

    When the user reviews the checkout overview
    And the user clicks the Finish button
    Then the order confirmation message should be "Thank you for your order!"