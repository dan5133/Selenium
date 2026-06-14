Feature: User Login

  Scenario: Successful login with valid credentials
    Given user is on the login page
    When user logs in with valid credentials
    Then user should be on the inventory page

  Scenario: Login attempt with a locked out account
    Given user is on the login page
    When user logs in with locked out account
    Then user should see invalid credentials error

  Scenario: User logout
    Given user is logged in
    When user clicks logout
    Then user should be returned to the login page
