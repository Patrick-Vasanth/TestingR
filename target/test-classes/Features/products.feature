Feature:

	Scenario: To validate the product description page
		
		Given We should be in the "Automation Excercise" homepage
		When We should click the Products button and it will navigate to All Product Page
		And We should enter the product deatils in search and enter the search button
		And We should verify the searched product is visible
		And We should verify all the [rpduct listed below are related to the search product
		Then We should close the browser