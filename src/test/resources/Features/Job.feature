@job
Feature: Create Job

  Scenario: HR creates job

    Given User is logged into HireAccel for job
    When User clicks on Jobs menu
    And User clicks on Post New Job
    And User enters job details
    And User selects application deadline
    And User selects interview rounds
    And User clicks Create Job
    Then Job should be created successfully