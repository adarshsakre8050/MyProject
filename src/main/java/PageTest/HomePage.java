package PageTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import org.apache.logging.log4j.Logger;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver, Logger log, ExtentTest test) {
		super(driver, log, test);
	}
	
	public ElementActions tfName() {
		return $(By.xpath("//input[@id='name']"));
	}
	
	public ElementActions tfEmail() {
		return $(By.xpath("//input[@id='email']"));
	}
	
	public ElementActions tfPhone() {
		return $(By.xpath("//input[@id='phone']"));
	}
	
	public ElementActions tfAddress() {
		return $(By.xpath("//textarea[@id='textarea']"));
	}
	
	public ElementActions rbMale() {
		return $(By.xpath("//input[@id='male']"));
	}
	
	public ElementActions rbFemale() {
		return $(By.xpath("//input[@id='female']"));
	}
	
	public ElementActions cbSunday() {
		return $(By.xpath("//input[@id='sunday']"));
	}
	
	public ElementActions cbMonday() {
		return $(By.xpath("//input[@id='monday']"));
	}
	
	public ElementActions cbTuesday() {
		return $(By.xpath("//input[@id='tuesday']"));
	}
	
	public ElementActions cbWednesday() {
		return $(By.xpath("//input[@id='wednesday']"));
	}
	
	public ElementActions cbThursday() {
		return $(By.xpath("//input[@id='thursday']"));
	}
	
	public ElementActions cbFriday() {
		return $(By.xpath("//input[@id='friday']"));
	}
	
	public ElementActions cbSaturday() {
		return $(By.xpath("//input[@id='saturday']"));
	}
	
	
}
