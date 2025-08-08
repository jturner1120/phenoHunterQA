Feature: Plant Management
  As a user
  I want to create, clone, and harvest plants

  @smoke @core
  Scenario: Create plant (seed)
    Given I am logged in
    When I create a new plant with a unique name
    Then I should see the plant UID
    And I should see a copy-to-clipboard toast

  Scenario: Clone from parent
    Given I have a parent plant
    When I clone the plant
    Then the new plant should have a cXX incremented UID

  Scenario: Harvest flow (basic)
    Given I have a plant ready for harvest
    When I perform the harvest action
    Then the plant should be marked as harvested

  Scenario: Strain Registry reuse
    Given I am on the strain registry page
    When I select a strain for a new plant
    Then the plant form should be pre-filled with strain details
