Feature: Failed Test Case

  Scenario: Login With Invalid UserName
    Given User should open Chrome Browser
    When User should Enter url in Browser
    When User should Navigate to Home Page
    And Enter Invalid UserName and Valid Password in Edit Box
    And Click On Login PushButton
    Then Error Message should be displayed
    And Verify Error Message Text