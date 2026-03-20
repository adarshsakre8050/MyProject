package Utility;

import java.awt.Desktop;
import java.io.File;
import java.time.Duration;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;



public class BaseTestScript {
	public static  WebDriver driver;
	public static Logger log;
	public static ExtentSparkReporter extentSparkReporter;
	public static ExtentReports extentReports;
	public static ExtentTest test;
	@BeforeClass
	public static void testBeforeClass() {
		try {

			log = org.apache.logging.log4j.LogManager.getLogger(BaseTestScript.class);
			System.out.println(PropertyFileReader.properties("url"));
			
			log.info("Browser Launched");
			driver = WebDriverManager.chromedriver().create();
			
			log.info("Open Application");
			driver.get(PropertyFileReader.properties("url"));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10000));
			driver.manage().window().maximize();
			
			extentSparkReporter = new ExtentSparkReporter("reports/AutomationReport.html");
			extentReports = new ExtentReports();
			extentReports.attachReporter(extentSparkReporter);
			extentReports.setSystemInfo("Automation", "Name");
			
		} catch (Exception e) {
			HandleExceptions.Exception(e);
		}
	}
	
	@AfterClass
	public static void testAfterClass() {
		try {
			extentReports.flush();
			if (driver != null) driver.quit();
	        if (extentReports != null) extentReports.flush(); 
	        File htmlFile = new File("reports/AutomationReport.html");
	        // Open default browser
            if (htmlFile.exists() && Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(htmlFile.toURI());
            }
		} catch (Exception e) {
			HandleExceptions.Exception(e);
		}
	
	}
}
