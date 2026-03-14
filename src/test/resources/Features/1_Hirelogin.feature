@login
Feature: Validate HR Login functionality of HireAccel

  Scenario: Verify HR use login
    Given User opens chrome browser
    And User navigates to HireAccel login page
    When User enters email id "ahu786@gmail.com"
    And User enters password "Abcd@123"
    And User clicks login button
    Then User should see HR dashboard




























































































# @negative
#  Scenario Outline: Verify email field validation with invalid inputs
#    Given User opens chrome browser
#    And User navigates to login page
#    When User enters email id "<email>"
#    And User clicks login
#    Then User should see email error message "Please enter a valid email address or phone number"
#
#    Examples:
#      | email       |
#      | 123456      |
#      | user@gmail  |
#      | user@domain |
#      | abc123      |
#      | test@       |