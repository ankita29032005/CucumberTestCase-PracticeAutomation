Feature: Checking Login functionaliity

  Scenario:
    Given User should Open Chrome Browser
    When User should Enter Url in Browser
    When User should Navigate Home Page
    And Enter Valid Username and InValid Password in edit box
    And Click On Login PushButton
    Then Error Message should be displayed
    And Verify Password Error Message Text