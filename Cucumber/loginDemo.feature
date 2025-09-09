Feature: Login

  @positive
  Scenario: verify the functionality of login by providing valid data
    Given launch chrome
    And navigate to practicetestautomation site.
    When enter username "student" into username field
    And enter pass "Password123" into pass field
    And click on submit button
    Then validate "Logged In Successfully" present in webelement.
    And click on logout button
    And close browser
