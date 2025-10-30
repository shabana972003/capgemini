Feature: Store login
This feature deals with the login functionality.
Scenario Outline: Data driven testing using Scenarion Outline
 
	Given I navigate to login page
	#And I entered username and password
	When I insert "<userName>" and "<passWord>"
	And I clicked signin button
	Then Its navigated to the home page "<expected result>"
	
	@Invalid
	Examples:
	| userName | passWord | expected result|
	| mercury    | mercury | Login Successfully|
	| mercury    | aaa | Enter your userName and password correct |
	| bbb    | mercury | Enter your userName and password correct |