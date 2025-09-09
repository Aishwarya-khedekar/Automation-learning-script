Feature: TiraBeautySearch

  @tira
  Scenario Outline: Verify the functionality of search by providing search data.
    Given launch chrome browser.
    And navigate to tirabeauty.com site.
    When search "<Search>" as a product in element.
    Then validate the page title "<ExpUrl>" vs actUrl.

    Examples: 
      | Search      | ExpUrl                                             |
      | shampoo     | https://www.tirabeauty.com/products/?q=shampoo     |
      | lipstick    | https://www.tirabeauty.com/products/?q=lipstick    |
      | moisturiser | https://www.tirabeauty.com/products/?q=moisturiser |
