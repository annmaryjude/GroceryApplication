package reportGeneration;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import utilities.ExtentReportUtility;

public class Listeners implements ITestListener {//ITestlistener -interface
	ExtentTest test;
	ExtentReports extent = ExtentReportUtility.createExtentReports();//ExtendReportUtility class is configured in Listeners class
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();

	public void onTestStart(ITestResult result) {//tc execute before starting execution of tc -onTestStart overrided from methods in ITestListener interface

	ITestListener.super.onTestStart(result);
	test = extent.createTest(result.getMethod().getMethodName());//it fetches the method name of the test case
	extentTest.set(test);

	}

	public void onTestSuccess(ITestResult result) {//executes automatically when a tc is passed

	ITestListener.super.onTestSuccess(result);
	extentTest.get().log(Status.PASS, "Test Passed");

	}

	public void onTestFailure(ITestResult result) {//it executes automatically after failure of a tc

	ITestListener.super.onTestFailure(result);

	extentTest.get().log(Status.FAIL, "Test Failed");
	extentTest.get().fail(result.getThrowable());

	WebDriver driver = null;

	String testMethodName = result.getMethod().getMethodName();

	try {

	driver = (WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver")
	.get(result.getInstance());
	} catch (IllegalArgumentException e) {

	e.printStackTrace();//to print the error in report
	} catch (IllegalAccessException e) {

	e.printStackTrace();
	} catch (NoSuchFieldException e) {

	e.printStackTrace();
	} catch (SecurityException e) {

	e.printStackTrace();
	}

	try {
	driver = (WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver")
	.get(result.getInstance());
	} catch (Exception e) {
	}
	}

	public void onTestSkipped(ITestResult result) {// tc runs when a tc skipped

	ITestListener.super.onTestSkipped(result);
	extentTest.get().log(Status.SKIP, "Test Skipped");
	String testMethodName = result.getMethod().getMethodName();

	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {//tc runs if the tc failed within success percentage

	ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	public void onTestFailedWithTimeout(ITestResult result) {//testcase runs if testcase failed on timed out

	ITestListener.super.onTestFailedWithTimeout(result);
	}

	public void onStart(ITestContext context) {//method runs before starting the execution of  tc

	ITestListener.super.onStart(context);
	}

	public void onFinish(ITestContext context) {//method runs only after running all the other methods

	ITestListener.super.onFinish(context);
	extent.flush();//flush()-details fetched are logged into report using flush method**
	}

}
