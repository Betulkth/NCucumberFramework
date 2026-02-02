@AddEmployeeHW
Feature: Add Employee

  #Scenario: Add Employee with first and last name
  #Scenario: Add Employee without employee id (delete employee id before saving)
  #Scenario: Add Employee and create login Credentials
  Background: 
    Given Admin is logged in with valid credentials
    When Admin navigates to the PIM section
    And Admin clicks on Add Employee button
    And Admin sees the AddEmployee modal pop up page displayed

  Scenario: Add Employee with First and Lastname
    Given Admin enters firstname
    When Admin enters lastname
    And Admin selects a location
    And Admin clicks on the save button
    Then Admin validates the employee added successfully

  Scenario: Add Employee without Employee ID
    Given Admin enters firstname
    When Admin enters lastname
    And Admin selects a location
    And Admin leaves the Employee Id field empty
    And Admin clicks on the save button
    Then Admin validates the employee added successfully

  Scenario: Add Employee and create login Credentials
    Given Admin enters firstname
    When Admin enters lastname
    And Admin selects a location
    Then Admin clicks on Create Login Details
    And Admin enters username
    And Admin enters password
    Then Admin enters confirmpassword
    And Admin clicks on the save button in the credentials page
    Then Admin validates the employee added successfully
