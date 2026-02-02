@searchEmployee
Feature: Search Employee

    Scenario: Search for Employee by ID
    Given user is logged in valid credentials
    And   user navigate to the employee list page
    When  user enters valid employee id
    And   clicks on search button
    Then  employee information is displayed
    
    Scenario: Search for Employee by Name
    Given user is logged in valid credentials
    And   user navigate to the employee list page
    When  user enters valid employee name
    And   clicks on search button
    Then  employee information is displayed