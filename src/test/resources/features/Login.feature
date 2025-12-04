Feature: Login functionality

  Scenario Outline: Validate the login scenario with valid and invalid credentials
    Given User is an login page
    When User enter the username "<username>"
    And User enter the password "<password>"
    And User click the login button
    Then User should be logged in successfully
    Examples:
    |username            |password |
    |arjun0106@gmail.com |Mine@9506|
    |arjun9506@gmail.com|Mine@9506|
