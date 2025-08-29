package org.pom;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartProduct extends BaseClass {

	public CartProduct() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//button[contains(text(),'REMOVE')]")
	private WebElement removeBtnElement;
	
	@FindBy(xpath = "//button[@class='inlinebuttonV2-base-actionButton ']")
	private WebElement confirmRemove;

	public WebElement getRemoveBtnElement() {
		return removeBtnElement;
	}
	
	public WebElement getConfirmRemove() {
		return confirmRemove;
	}
	
	public void removeProduct() {
		click(removeBtnElement);
	}
	
	public void confirm() {
		click(getConfirmRemove());
	}
}
