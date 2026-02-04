Feature: Login Fuctionality

  Background:
    Given User should be on login page


Scenario: Valid Login_TC01

  When User enters valid credentials and click on login
  Then User should be navigated to home page
  And User can verify the logout link


  Scenario: InValid Login_TC02

   When User enters invalid credentials and click on login
   Then User should be navigated to login page
   And User can verify the error message

    @DF
  Scenario Outline: InValid Login_TC03

    When User enters invalid credentials as username "<userid>" and password "<password>"
    Then User should be navigated to login page
    And User can verify the error message
    Examples:
      | userid | password |
      | admin1 | pwd1     |
      | admin2 | pwd2     |
      | admin3 | pwd3     |





