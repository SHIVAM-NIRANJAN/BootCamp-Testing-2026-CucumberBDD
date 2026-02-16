Feature: Checking Login & Logout Functionalities Of Swag Labs

Scenario: EndtoEnd Testing Swag Labs Functionalities 

	Given User should open Chrome browser.
	When  User should enter URL in the Browser.
	When User should navigate Home Page
	And User should enter the username in the textbox.
	And User should enter the password in the textbox.
	And User should Click on the login Pushbutton.
	Then Message displayed Swag Labs Successfully
	Then Place hand over on Sauce Labs Backpack item and click
	Then Click on Add to Cart Pushbutton
	Then Click on continue shopping Pushbutton
	And User should place handover on Sauce Labs Bike Light item
	And Click on Add to Cart Pushbutton
	And Click on Checkout 
	Then User Should Quit Swag Labs Application

