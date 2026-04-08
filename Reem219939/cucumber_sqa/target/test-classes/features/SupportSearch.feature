Feature: Support Center Search
  Scenario: Search with valid input
    Given User is logged into the system and in a country or region that supports this feature
    	And User is in the support center 
    When User inputs "order"
    	And User clicks the search icon
    Then User should see relevant articles with "Order"