package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {
	public void getScreenshot(WebDriver driver, String failedTestCase) throws IOException {//parametrised, failed tc is used to store the method name of failed tc

		TakesScreenshot scrShot = (TakesScreenshot) driver;//casting(drivers control to interface), interface-TakeScreenshot to capture screenshot
		File screenShot = scrShot.getScreenshotAs(OutputType.FILE);//temporary file to save the captured ss

		String timeStamp = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss").format(new Date());//to store fetched date and time in timeStamp 

		File f1 = new File(System.getProperty("user.dir") + "//OutputScreenShot");// create file in directory, to fetch the localpath from the system and to create folder output screenshot
		if (!f1.exists()) {//in case folder creation does n't happen

		f1.mkdirs();//to create file
		}
		String destination = System.getProperty("user.dir") + "//outputScreenShot//" + failedTestCase + timeStamp
		+ ".png";
		// String destination = f1.getPath() + "//" + failedTestCase + timeStamp +
		// ".png";

		File finalDestination = new File(destination);
		FileHandler.copy(screenShot, finalDestination);//copying files to finalDestination from screenShot
		}

}
