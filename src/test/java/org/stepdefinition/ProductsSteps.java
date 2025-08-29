package org.stepdefinition;

import org.base.BaseClass;
import org.junit.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProductsSteps extends BaseClass {

	@Given("We should be in the Automation Excercise homepage")
	 public void weShouldBeInTheHomepage(String expectedTitle) {
	    
		String title = driver.getTitle();
		Assert.assertEquals("Title is being validated",expectedTitle, title);
		
	}

	@When("We should click the Products button and it will navigate to All Product Page")
	public void weShouldClickTheProductsButtonAndItWillNavigateToAllProductPage() {

	}

	@When("We should enter the product deatils in search and enter the search button")
	public void weShouldEnterTheProductDeatilsInSearchAndEnterTheSearchButton() {

	}

	@When("We should verify the searched product is visible")
	public void weShouldVerifyTheSearchedProductIsVisible() {
	   
	}

	@When("We should verify all the [rpduct listed below are related to the search product")
	public void weShouldVerifyAllTheRpductListedBelowAreRelatedToTheSearchProduct() {

	}

	@Then("We should close the browser")
	public void weShouldCloseTheBrowser() {
	    quitBrowser();
	}


}
