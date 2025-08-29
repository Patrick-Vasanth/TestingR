package org.base;

import java.io.File;
//import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
//import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

//import com.fasterxml.jackson.annotation.JacksonInject.Value;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	/**
	 * This is the WebDriver reference
	 * 
	 */

	public static WebDriver driver;

	/**
	 * This method is use to launch the browser
	 * 
	 * @param browserName
	 * @return
	 */
	public static WebDriver browserLaunch(String browserName) {

		switch (browserName) {

		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			break;

		case "edge":
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			break;

		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			break;

		case "ie":
			WebDriverManager.iedriver().setup();
			driver = new InternetExplorerDriver();

		default:
			throw new WebDriverException();
		}
		return driver;

	}

	/**
	 * This method is used to launch the application and maximize the application
	 * 
	 * 
	 * @param url
	 */

	public static void urlLaunch(String url) {
		driver.get(url);
		driver.manage().window().maximize();
	}

	/**
	 * This method is used to wait until the element is find
	 * 
	 * @param sec
	 */

	public static void implicitWait(int sec) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
	}

	/**
	 * This method is used to send the value to the input field and also handle the
	 * exception
	 * 
	 * 
	 * @param element
	 * @param data
	 */

	public static void sendKeys(WebElement element, String data) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
		try {
			element.sendKeys(data);
		} catch (Exception e2) {
			e2.printStackTrace();
			jsSendKeys(element, data);
		}
	}

	/**
	 * This method is used for the exception handling for the send keys using
	 * javaScript executor
	 * 
	 * @param element
	 * @param data
	 */

	public static void jsSendKeys(WebElement element, String data) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].setAttribute('value','" + data + "')", element);
	}

	/**
	 * This method is used to return the title of the current web application
	 * 
	 * @return title
	 */

	public static String getTitle() {
		return driver.getTitle();
	}

	/**
	 * This method is used to return the current url of the web application
	 * 
	 * @return currentUrl
	 */

	public static String getCurrentUrl() {
		return driver.getCurrentUrl();

	}

	/**
	 * This method is used to return the text of the webElement by passing
	 * webElement as an arguments
	 * 
	 * @param e
	 * @return
	 */

	public static String getText(WebElement e) {
		return e.getText();
	}

	/**
	 * This method is used to return the getAttribute method based on the action
	 * given by user (like value, innerText)
	 * 
	 * @param e
	 * @param action
	 * @return
	 */

	public static String getAttribute(WebElement e, String action) {
		return e.getAttribute(action);
	}

	/**
	 * This method is used to click the webElement
	 * 
	 * @param e
	 */

	public static void click(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		wait.until(ExpectedConditions.elementToBeClickable(element));
		try {
			element.click();
		} catch (Exception e) {
			jsClick(element);
		}
	}
	
	/**
	 * This method is used to handle the exception for clicking
	 * 
	 * @param element
	 */

	public static void jsClick(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].click()", element);
	}

	/**
	 * This method is used to quit the whole browser
	 * 
	 * 
	 */

	public static void quitBrowser() {

		if (driver != null) {
			driver.quit();
		}
	}



	/**
	 * This method is use to select the value from the dropDown using index, value
	 * and text
	 * 
	 * 
	 * @param element
	 * @param locator
	 * @param userInput
	 */

	public static void dropDown(WebElement element, By locator, String userInput) {

		Select select = new Select(element);

		List<WebElement> options = select.getOptions();

		String selectionTypeString = "";

		if (userInput.matches("\\d+")) {

			int index = Integer.parseInt(userInput);
			if (index > 0 && index < options.size()) {
				selectionTypeString = "index";
			}

		} else {
			for (WebElement opt : options) {
				if (opt.getAttribute("value").equals(userInput)) {
					selectionTypeString = "value";
					break;
				} else if (opt.getText().equals(userInput)) {
					selectionTypeString = "text";
					break;

				}
			}
		}
		switch (selectionTypeString) {
		case "index":
			select.selectByIndex(Integer.parseInt(userInput));
			System.out.println("Selected by Index: " + userInput);
			break;

		case "value":
			select.selectByValue(userInput);
			System.out.println("Selected by Value: " + userInput);
			break;

		case "text":
			select.selectByVisibleText(userInput);
			System.out.println("Selected by Visible Text: " + userInput);
			break;

		default:
			System.out.println("Invalid selection input: " + userInput);
			break;
		}

	}

	/**
	 * This method is used to find the WebElements from the DOM (Note : we don't use
	 * it since we are using POM)
	 * 
	 * 
	 * @param locators
	 * @param locatorsValue
	 * @return elements
	 */

	public static WebElement findElement(String locators, String locatorsValue) {

		WebElement element = null;

		switch (locators) {
		case "id":
			element = driver.findElement(By.id(locatorsValue));
			break;
		case "name":
			element = driver.findElement(By.name(locatorsValue));
			break;

		case "xpath":
			element = driver.findElement(By.xpath(locatorsValue));
			break;
		default:
			System.out.println("Enter the correct locators");
			break;
		}
		return element;

	}

	public static String getValueFromProperty(String key) {

		String value = null;

		try {
			Properties prop = new Properties();
			prop.load(new FileReader(System.getProperty("user.dir") + "\\src\\test\\resources\\Config\\config.properties"));
			value = prop.getProperty(key);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return value;
	}

	public static void takeScreenshot(String imageName) throws IOException {

		TakesScreenshot tkScreenshot = (TakesScreenshot) driver;

		File screenshotAs = tkScreenshot.getScreenshotAs(OutputType.FILE);

		FileUtils.copyFile(screenshotAs, new File(
				System.getProperty("user.dir") + "\\src\\test\\resources\\Screenshots\\" + imageName + ".png"));
	}
}
