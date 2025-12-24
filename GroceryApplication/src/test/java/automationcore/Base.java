package automationcore;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constant.Constant;
import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ScreenshotUtility;

public class Base {
	public WebDriver driver;
	Properties pro;
	FileInputStream file;
//object creation for WebDriver interface
	
    @BeforeMethod(alwaysRun=true)
    @Parameters("browsers")
	public void initialiseBrowser(String browsers) throws IOException {
    	pro=new Properties();
    	file=new FileInputStream(Constant.CONFIGFILE);
    	pro.load(file);
    	
    	if (browsers.equalsIgnoreCase("chrome"))
    	{
		driver=new ChromeDriver();
    	}
    	//initialize driver
    	else if(browsers.equalsIgnoreCase("firefox")){
    		driver=new FirefoxDriver();	
    	}
		//driver=new FirefoxDriver();//initialize driver
    	else if(browsers.equalsIgnoreCase("edge")){
    		WebDriverManager.edgedriver();
			driver=new EdgeDriver();

    	}
		driver.get(pro.getProperty("url"));//URL launching
		driver.manage().window().maximize();//to maximize the window browser
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));//implicit wait
		}
	 @AfterMethod(alwaysRun=true)
	 public void driverQuit(ITestResult iTestResult) throws IOException {//ITestResult -predefined interface, manages lifecycle of a test case,provides status

		 
		 if (iTestResult.getStatus() == ITestResult.FAILURE) {//ss taken when tc failed

		 ScreenshotUtility screenShot = new ScreenshotUtility();
		 screenShot.getScreenshot(driver, iTestResult.getName());//to store the method name of failed tc
		 }
		 //driver.quit();

		 }
     
	
     
	
	

	

}
