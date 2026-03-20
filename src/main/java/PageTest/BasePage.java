package PageTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;

import org.apache.logging.log4j.Logger;

public class BasePage {
	  WebDriver driver;
	  Logger log;
	  ExtentTest test;
	    public BasePage(WebDriver driver, Logger log, ExtentTest test) {
	        this.driver = driver;
	        this.log = log;
	        this.test = test;
	    }
	    
	    public ElementActions $(By locator) {
	      
			return new ElementActions(driver, locator, log, test);
	    }
}
