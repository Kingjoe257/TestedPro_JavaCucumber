
Feature: Login functionality
  @skip
  Scenario: login with invalid password should return an error message

    Given I am in the homepage screen
    And I click on the signin button
    When I enter the valid username
    And I press the invalid password
    And I enter on the signin button
    Then I should get an error message