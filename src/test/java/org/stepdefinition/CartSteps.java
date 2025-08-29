package org.stepdefinition;

import org.base.BaseClass;
import org.junit.Assert;
import org.pom.CartProduct;
import org.pom.HomePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CartSteps extends BaseClass {

	public HomePage homePage = new HomePage();
	
	public CartProduct cartProduct = new CartProduct();
	
	@Given("We should be in the myntra homepage")
	public void weShouldBeInTheHomepage() {
	    
		String titileText = homePage.getTitileText();
	    
	    Assert.assertEquals("Is in the Myntra Webpage","RISING STARS",titileText);
	   
	}

	@When("we need to enter the {string} to search the product")
	public void weNeedToEnterTheToSearchTheProduct(String string) {
	    homePage.inputSearch("plants");
	}
	
	@When("Click the product which is present in the {int} th index and add the prodcut to the Cart")
	public void clickTheProductWhichIsPresentInTheThIndexAndAddTheProdcutToTheCart(Integer int1) throws InterruptedException {
	   
		homePage.clickProduct(7);
		Thread.sleep(2000);
		homePage.addtoCartBtn();
	}

	@When("Click the cart icon and remove the product which is added in the cart")
	public void clickTheCartIconAndRemoveTheProductWhichIsAddedInTheCart() throws InterruptedException {
	    homePage.cartIconClick();
	    Thread.sleep(2000);
	    cartProduct.removeProduct();
	    cartProduct.confirm();
	    
	}

	@Then("We need to close the Browser")
	public void weNeedToCloseTheBrowser() {
	    quitBrowser();
	}


}
