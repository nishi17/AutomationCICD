@tag
Feature: Purchase order from Ecommerrce website

Background:
Given I landed on Ecommerce website

@Regression
Scenario Outline: Positive Test of submitting order
	Given Logged in with username <name> and password <password>
	When I add product <productname> to cart
	And  checkout <productname> and submit the order
	Then "Thankyou for the order." message is displayed on confirmationPage
	
	Examples:
		| name             | password | productname     |
		|test175@gmail.com | Test@123 | ADIDAS ORIGINAL |