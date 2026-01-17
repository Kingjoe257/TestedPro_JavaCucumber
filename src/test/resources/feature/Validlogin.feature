Feature: login functionality


  Background:
    Given I launch the homepage
    And I enter Signin

  Scenario: verify i login successfully

    #Given I am in the homepage
    #And I click on the login button
    When I enter my surename
    And I enter my Smartcard number
    And I click on the sign in button
    Then I should be able to login successfully