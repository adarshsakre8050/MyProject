package Utility;

import org.testng.annotations.Test;
import PageTest.HomePage;

public class TestClass extends BaseTestScript {
	public static HomePage homePage ;
	
	@Test
	public static void testFirst() {
		 try {
		
			test = extentReports.createTest(Thread.currentThread().getStackTrace()[1].getMethodName());
			homePage = new HomePage(driver, log, test);
			homePage.tfName().sendKeys("Adarsh");
			homePage.tfEmail().sendKeys("adarshsakre@gmail.com");
			homePage.tfPhone().sendKeys("9988005511");
			homePage.tfAddress().sendKeys("Pune");
			homePage.rbMale().click();
			homePage.cbSunday().click();
			Thread.sleep(1000);
			 
			homePage.cbMonday().click();
			homePage.cbTuesday().click();
			homePage.cbWednesday().click();
			homePage.cbThursday().click();
			homePage.cbFriday().click();
			Thread.sleep(1000);
			} catch (Exception e) {
				HandleExceptions.Exception(e);
				
			}
	}
	
}