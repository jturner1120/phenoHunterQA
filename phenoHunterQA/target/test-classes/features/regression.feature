Feature: Regression and Stretch Scenarios

  Scenario: Plant list sorting and filtering
    Given I am on the plant list page
    When I sort and filter the plant list
    Then I should see the correct sorted and filtered results

  Scenario: Edit diary and add photo
    Given I am on a plant's diary page
    When I edit the diary and add a photo
    Then the diary should show the updated entry and photo

  Scenario: Competition submit, vote, winner banner
    Given a competition is open
    When I submit a plant and vote
    Then the winner banner should be displayed

  Scenario: Mobile viewport checks
    Given I am using a mobile device
    When I view the dashboard and plant list
    Then the UI should be responsive and usable

  Scenario: Accessibility spot checks
    Given I am on any main page
    When I run accessibility checks
    Then there should be no critical accessibility issues
