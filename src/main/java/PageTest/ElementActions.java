package PageTest ;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.aventstack.extentreports.ExtentTest;
import org.apache.logging.log4j.Logger;

public class ElementActions {

	WebDriver driver;
	By locator;
	Logger log;
	ExtentTest test;
	

	public ElementActions(WebDriver driver, By locator, Logger log, ExtentTest test) {
		this.driver = driver;
		this.locator = locator;
		this.log = log;
		this.test = test;
	}

	private WebElement getElement() {

		return driver.findElement(locator);
	}

	public ElementActions click() {
		getElement().click();

		//Auto Logging
		log.info("Clicked on " + locator);
		test.info("Clicked on " + locator);

		//Enables method chaining
		return this;
	}

	public ElementActions sendKeys(String value) {
		getElement().sendKeys(value);

		//Auto Logging
		log.info("Entered text '" + value + "' in element: " + locator);
		test.info("Entered text '" + value + "' in element: " + locator);
		return this;
	}
}
