Feature: OrangeHRM Login

  Scenario: Successful login with valid credentials
    Given User is on OrangeHRM login page
    When User enters username "Admin" and password "admin123"
    And User clicks on login button
    Then User should see dashboard page
