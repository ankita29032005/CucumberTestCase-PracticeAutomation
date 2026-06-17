Feature: Checking login Functionality 

  Scenario: Successful Login with Valid Credentials
    Given User should open Chrome Browser
    When User should Enter url in Browser
    When User should Navigate Home Page
    And Enter UserName and Password in Edit Box
    And Click On Login PushButton
    Then Message displayed Login Successfully