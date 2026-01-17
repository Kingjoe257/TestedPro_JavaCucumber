Feature: Homepage logo and Account button


  Scenario: Verify that logo and account button are displayed on the homepage

    Given I launch a browser
    And I enter application url
    When I wait for 5 seconds
    Then I should see application logo and account button