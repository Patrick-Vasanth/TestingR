Feature:   Add the product in to the cart


	Scenario:To Add the product into the cart and then remove it
	
		Given We should be in the myntra homepage
		When we need to enter the "Search Data" to search the product
		And Click the product which is present in the 6 th index and add the prodcut to the Cart
		And Click the cart icon and remove the product which is added in the cart
		Then We need to close the Browser
		
		
		