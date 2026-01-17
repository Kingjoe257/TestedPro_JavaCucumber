
Feature: Login functionality
   @skip
  Scenario: comfirm if wrong username will show error message

    Given I am on the homepage
    And I press on the signin button
    And I enter the wrong username
    When I enter a valid password
    And i enter the login button
    Then I should see an error message
