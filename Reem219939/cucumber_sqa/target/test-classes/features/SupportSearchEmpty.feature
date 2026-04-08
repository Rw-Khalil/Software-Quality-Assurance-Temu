 Feature: Support Center Search Action
 Scenario: Search with empty input
    Given User is logged in and in a country or region that supports this feature
   	 And User navigates to the support center page
    When User clicks the search button without typing
    Then Prompt stating "Please enter your question" is displayed
