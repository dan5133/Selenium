Feature: customer is trying to login to the account

Scenario: customer logging with right detail
  Given user is on login page
  When user enter the right password and right id
  Then user should get into the account


Scenario: customer logging with wrong details
  Given user is on login page
  When user enter wrong password and right id
  Then user should not be able to login



