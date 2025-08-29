package org.pom;

import java.util.ArrayList;
import java.util.List;

import org.base.BaseClass;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class HomePage extends BaseClass{

	
	public HomePage() {
		
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//h4[@class='text-banner-title']")
	private WebElement bannerTitlElement;
	
	@FindBy(xpath ="//input[@class='desktop-searchBar']")
	private WebElement inputSearch;
	
	@FindBy(xpath = "//a[@data-refreshpage='true']")
	private List<WebElement> listProdcutElements;
	
	@FindBy(xpath = "//div[contains(text(),'ADD TO BAG')]")
	private WebElement cartBtnElement;
	
	
	@FindBy(xpath = "//a[@class='desktop-cart']")
	private WebElement cartIconElement;
	
	public WebElement getCartIconElement() {
		return cartIconElement;
	}

	public List<WebElement> getListProdcutElements() {
		return listProdcutElements;
	}

	public WebElement getInputSearch() {
		return inputSearch;
	}

	public WebElement getCartBtnElement() {
		return cartBtnElement;
	}
	
	public String getTitileText() {
		return bannerTitlElement.getText();
	}
	
	public void inputSearch(String inputData ) {
		sendKeys(inputSearch, inputData);
		inputSearch.sendKeys(Keys.ENTER);
	}
	
	public void clickProduct(int index) {
		
		List<WebElement> element = getListProdcutElements();
		for (int i = 0; i < element.size(); i++) {
			if(i==index) {
				click(element.get(i));
			}
		}
	}
	
	public void addtoCartBtn() {
		List<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(tabs.size() - 1));
		click(getCartBtnElement());
	}
	
	public void cartIconClick() {
		click(getCartIconElement());
	}
	
}
