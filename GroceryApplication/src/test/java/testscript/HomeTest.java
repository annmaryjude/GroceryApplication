package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationcore.Base;
import constant.Constant;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class HomeTest extends Base {
	HomePage hp;
	@Test(description="user is trying to logout")
	
	public void verifyUserisSuccessfullyLoggedOut() throws IOException {
		String usernamevalue=ExcelUtility.getStringData(0,0,"loginpage");
		String passwordvalue=ExcelUtility.getStringData(0,1,"loginpage");
	LoginPage lp=new LoginPage(driver);
	lp.enterUsernameonusernameField(usernamevalue).enterPasswordonPasswordField(passwordvalue);
	hp=lp.clickonSignInButton();
	
	hp.clickOnAdminField();
	hp.clickOnLogoutbutton();
	
	String expected="Sign in to start your session";
	String actual=hp.isTitledisplayed();
	Assert.assertEquals(actual, expected, Constant.LOGOUTERROR);
	
	}
	
	

}
