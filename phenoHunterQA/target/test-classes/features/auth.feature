Feature: Authentication
  As a user
  I want to login, signup, and access the dashboard

  @smoke
  Scenario: Successful login
    Given I am on the login page
    When I enter valid credentials
    And I click the login button
    Then I should see the dashboard

  @smoke
  Scenario: Signup flow
    Given I am on the signup page
    When I enter valid signup details
    And I submit the signup form
    Then I should see a welcome message

  @smoke
  Scenario: Dashboard access after login
    Given I am logged in
    When I navigate to the dashboard
    Then I should see my dashboard
