@company
Feature: Create Company

  Scenario: Verify HR can create company

    Given User is logged into HireAccel
    When User clicks on Companies menu
    And User clicks on Add Company
    And User enters company details
    And User clicks Create button
    Then Company should be created successfully
