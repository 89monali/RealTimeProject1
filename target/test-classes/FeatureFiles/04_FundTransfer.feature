Feature: Fund Transfer Between Two Accounts

  Background: 
    Given user opens the login of the application
    And user enters the username as "mngr654835"
    And user enters password as "gagedut"
    When user clicks on login button
    Then validate user will be navigated to homepage

  Scenario: Create two accounts for customer
    And user clicks on New Account link
    And user creates new account using Customer ID from Excel row 1
      | accountType    | Savings |
      | initialDeposit |    5000 |
    And user click on submit
    And user clicks on New Account link
    And user creates new account using Customer ID from Excel row 2
      | accountType    | Savings |
      | initialDeposit |    3000 |
    And user click on submit

  Scenario: Transfer fund between two accounts
    And user clicks on Fund Transfer link
    And user enters From Account ID (first account)
    And user enters To Account ID (second account)
    And user enters Amount "1000"
    And user enters Description "Test Transfer"
    When user clicks on submit button
    Then Fund Transfer Details should be displayed
    And user closes the browser
