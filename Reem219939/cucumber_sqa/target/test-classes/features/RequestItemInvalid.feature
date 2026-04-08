Feature: Request an Item Action
Scenario: Item not requested due to invalid field input
	Given user is logged in
		And user navigates to Request an item
	When user enters "hello" into the field
		And clicks on the button
	Then a warning stating "Please paste the link" appears