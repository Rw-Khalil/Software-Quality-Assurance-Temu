Feature: Support Center Search Action
  Scenario: Search with invalid input
    Given User is logged in and is in a country or region that supports this feature
    And User navigates to support
    When User searches for "sfs"
    And User clicks search
    Then User should see "No results for "