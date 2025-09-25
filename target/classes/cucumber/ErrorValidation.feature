@tag
Feature: Purchase order from Ecommerrce website



@ErrorValidation
Scenario Outline: Negative Test of login
	Given I landed on Ecommerce website
	When Logged in with username <name> and password <password>
	Then "Incorrect email or password." message is displayed
	
	Examples:
		| name             | password | 
		|test175@gmail.com | Test@23  |  