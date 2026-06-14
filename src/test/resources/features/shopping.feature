Feature: Shopping Cart and Checkout

  Scenario: Add product to cart and complete checkout
    Given user is logged in
    When user adds a product to the cart
    And user proceeds to checkout
    And user enters checkout details
    Then order confirmation should be displayed

  Scenario: Add multiple products to cart
    Given user is logged in
    When user adds a product to the cart
    And user adds another product to the cart
    Then cart should show correct item count

  Scenario: Sort products by price low to high
    Given user is logged in
    When user sorts products by price low to high
    Then products should be displayed in ascending price order

  Scenario: Sort products by name A to Z
    Given user is logged in
    When user sorts products by name A to Z
    Then products should be displayed in alphabetical order

  Scenario: Remove product from cart
    Given user is logged in
    When user adds a product to the cart
    And user removes the product from the cart
    Then the cart should be empty
