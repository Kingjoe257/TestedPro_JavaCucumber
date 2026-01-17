Feature: Create a new account

  Scenario: Steps to create a new account

    Given I enter the homepage
    And I click on The signIn button
    And I enter the email
   When I click on Create account
    And I enter all the details to create account
    And I click on Register
    Then I should be able to Login successfully