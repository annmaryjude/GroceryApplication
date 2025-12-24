package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import automationcore.Base;
import constant.Constant;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;



public class LoginTest extends Base {
	HomePage home;
	@Test(priority=1, description="user is trying to login with valid credentials",groups= {"smoke"})
	public void verifyUserLoginwithValidCredentials() throws IOException {
		String usernamevalue=ExcelUtility.getStringData(0,0,"loginpage");
		String passwordvalue=ExcelUtility.getStringData(0,1,"loginpage");
	LoginPage lp=new LoginPage(driver);
	lp.enterUsernameonusernameField(usernamevalue).enterPasswordonPasswordField(passwordvalue);
	home=lp.clickonSignInButton();//navigates to homepage
	boolean dashbdDisplayed=lp.isDashboardDisplayed();
	Assert.assertTrue(dashbdDisplayed,Constant.VALIDCREDENTIALERROR);
	
	}
	
	@Test(priority=2,description="user is trying to login with Invalid password",retryAnalyzer=retry.Retry.class)
	public void verifyUserLoginwithInValidPassword() throws IOException {
		String usernamevalue=ExcelUtility.getStringData(10,0,"loginpage");
		String passwordvalue=ExcelUtility.getStringData(1,1,"loginpage");
	LoginPage lp=new LoginPage(driver);
	lp.enterUsernameonusernameField(usernamevalue).enterPasswordonPasswordField(passwordvalue).clickonSignInButton();
	String expected="7rmart supermarket";
	String actual=lp.isTitleDisplayed();
	Assert.assertEquals(actual, expected, Constant.INVALIDPASSWORDCREDENTIALERROR);
	}
	
	@Test(priority=3,description="user is trying to login with invalid user")
	public void verifyUserLoginwithInValiduser() throws IOException {
		String usernamevalue=ExcelUtility.getStringData(2,0,"loginpage");
		String passwordvalue=ExcelUtility.getStringData(2,1,"loginpage");
	LoginPage lp=new LoginPage(driver);
	lp.enterUsernameonusernameField(usernamevalue).enterPasswordonPasswordField(passwordvalue).clickonSignInButton();
	String expected="7rmart supermarket";
	String actual=lp.isTitleDisplayed();
	Assert.assertEquals(actual, expected, Constant.INVALIDUSERCREDENTIALERROR);
	
	}
	
	@Test(priority=4,description="user is trying to login with invalid user and password",groups= {"smoke"}, dataProvider="loginProvider")
	public void verifyUserLoginwithInValidpasswordanduser(String usernamevalue, String passwordvalue) throws IOException {
		
		
	LoginPage lp=new LoginPage(driver);
	lp.enterUsernameonusernameField(usernamevalue).enterPasswordonPasswordField(passwordvalue).clickonSignInButton();
	String expected="7rmart supermarket";
	String actual=lp.isTitleDisplayed();
	Assert.assertEquals(actual, expected,Constant.INVALIDCREDENTIALERROR);
		
	}
	
	@DataProvider(name = "loginProvider")//testNG provides annotation 
	public Object[][] getDataFromDataProvider() throws IOException {//method dataprovider syntax

	return new Object[][] { new Object[] { "admin", "admin22" }, new Object[] { "admin123", "123" },
	// new Object[] {ExcelUtility.getStringData(3,
	// 0,"Login"),ExcelUtility.getStringData(3,1 ,"Login")}
	};
	}
	
	

}

