@Login
Feature: Login Functionality

 @menu
  Scenario: Valid Login
    When I enter a valid username
    And I enter a valid password
    And I click on the submit button
    Then I validate that I am logged in

  @smoke @regression
  Scenario: Invalid Login
    # Invalid Password
    When I enter a valid username
    And I enter an invalid password
    And I click on the submit button
    Then I validate that Invalid credentials is displayed

  @outline
  Scenario Outline: Login using Scenario Outline
    When User enters login info "<username>" and "<password>"
    And User clicks on login button
    Then Welcome "<accountName>" message is displayed

    Examples: 
      | username | password    | accountName            |
      | admin    | Neotech@123 | Jacqueline White       |
      | test1    | test123456  | testName testLastname  |
      | test2    | test123456  | testName2 testLastname |

  @dataTable
  Scenario: Login using DataTable
    When User enters username and password clicks on login button
      | username | password    | accountName            |
      | admin    | Neotech@123 | Jacqueline White       |
      | test1    | test123456  | testName testLastname  |
      | test2    | test123456  | testName2 testLastname |
