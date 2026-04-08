Feature: Request an Item Action
Scenario: Item not requested due to empty field
	Given user is logged into the system
		And user is on the request an item page
	When user leaves the field empty
		And clicks on the submit button
	Then a prompt stating "Please select at least one option" is shown