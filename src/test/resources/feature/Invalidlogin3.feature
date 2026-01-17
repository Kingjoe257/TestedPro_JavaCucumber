
Feature: Login Functionality
  @skip
  Scenario Outline: i shoud get a correct error message when I enter a wrong username and password

    Given I am onthe homepage
    And I click on The signin button
    And  I input my "<username>"
    When I enter my "<password>"
    And I click on the login
    Then I should get a correct "<error>"

Examples:
 |   username                  |    password |    error                   |
 | josephkingjoe257@gmail.com  | kingjoe27   | Authentication failed.     |
 | josephkijoe257@gmail.com    | Kingjoe257  | Authentication failed.     |
 |                             |             | An email address required. |
 |josephkingjoe257@gmail.com   |             | Password is required.      |