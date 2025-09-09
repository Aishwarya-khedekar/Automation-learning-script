Feature: log in nimap

  @login
  Scenario: log in with only email
    Given Launch chrome browser and redirect to the login page of nimap
    When  enter only email "email" in email/mobile field 
    And leaves password field empty
    And click on submit button
    Then System should display error message

  @login
  Scenario: log in with only spaces
    Given Launch chrome browser and redirect to the login page of nimap
    When user enter spaces"    " in email/mobile field
    And leaves password field empty
    And click on submit button
    Then System should display error message

  @login
  Scenario: login with ten times zero in mobile field
    Given Launch chrome browser and redirect to the login page of nimap
    When user enter ten times zero "0000000000" in mobile field
    And Enter password ""
    And click on submit button
    Then System should display error message
