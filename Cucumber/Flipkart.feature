Feature: Add to cart

  Scenario: validate add to cart button by clicking on it.
    Given User should launch chrome browser
    And User should navigate to flipkart.com
    And User should search "mobile" as product
    And User should click on "mobile"
    When user click on add to cart
    Then user should redirected to viewcart page And validate use has been redirected to the page with pageTitle.

   