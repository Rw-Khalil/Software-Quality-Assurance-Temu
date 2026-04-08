Feature: Request an Item Action
Scenario: Item successfully requested
	Given user is logged in and has a linked copied 
		And user navigates to the Request an item page
	When user pastes the link into the text box 
		And clicks on the submit feedback button
	Then a prompt stating "Submitted successfully" appears