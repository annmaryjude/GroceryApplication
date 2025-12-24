package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationcore.Base;
import constant.Constant;
import pages.AdminUsersPage;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;
import utilities.ExcelUtilityNew;
import utilities.RandomDataUtility;

public class AdminUsersTest extends Base{
	HomePage hp;
	AdminUsersPage admpg;
	@Test(description="user is trying to add new users")
	public void verifyUserIsAbleToAddNewUsers() throws IOException  {
		String usernamevalue=ExcelUtility.getStringData(0,0,"loginpage");
		String passwordvalue=ExcelUtility.getStringData(0,1,"loginpage");
	LoginPage lp=new LoginPage(driver);
	lp.enterUsernameonusernameField(usernamevalue).enterPasswordonPasswordField(passwordvalue).clickonSignInButton();
	
	
	admpg=hp.clickOnAdminUser();
    RandomDataUtility random=new RandomDataUtility();
	String usrname_nw=random.randomUserName();

	String pass_nw=random.randomUserPassword();
	
	
	admpg.clickOnnewbutton().enterUserNameInNewSection(usrname_nw).enterPasswordInNewSection(pass_nw).selectUserTypeInNewSection(1).clickOnSaveButtonInNewButton();
	
	boolean alertDisplayed=admpg.isAlertTitleDisplayed();
	Assert.assertTrue(alertDisplayed, Constant.ADDUSERERROR);
	
}
	
	
	@Test(description="user is trying to search an user")
	
	public void verifyUserIsAbleToSearchUser() throws IOException{
		String usernamevalue=ExcelUtility.getStringData(0,0,"loginpage");
		String passwordvalue=ExcelUtility.getStringData(0,1,"loginpage");
	LoginPage lp=new LoginPage(driver);
	lp.enterUsernameonusernameField(usernamevalue).enterPasswordonPasswordField(passwordvalue).clickonSignInButton();
	
	
	admpg=hp.clickOnAdminUser();

	String usrname_nw=ExcelUtility.getStringData(0,0,"createusers");
	AdminUsersPage admpg = new AdminUsersPage(driver);
	admpg.clickOnSearchButton().enterUserNameInSearchSection(usrname_nw).selectUserTypeInSearchSection(1).clickOnSearchButtonInSearchSection();
	
	String expected="User Type";
	String actual=admpg.isUserTypeTitleDisplayed();
	Assert.assertEquals(actual, expected, Constant.SEARCHUSERERROR);
	}
	
	
	@Test(description="user is trying to reset")
	
	public void verifyUserIsAbleToReset() throws IOException{
		String usernamevalue=ExcelUtility.getStringData(0,0,"loginpage");
		String passwordvalue=ExcelUtility.getStringData(0,1,"loginpage");
	LoginPage lp=new LoginPage(driver);
	lp.enterUsernameonusernameField(usernamevalue).enterPasswordonPasswordField(passwordvalue).clickonSignInButton();
	
	HomePage hp=new HomePage(driver);
	admpg=hp.clickOnAdminUser();
	admpg.clickOnReset();
	String expected="Admin Users";
	String actual=admpg.isAdminUserTitleDisplayed();
	Assert.assertEquals(actual, expected, Constant.RESETUSERERROR);
	
	}	
		
		
		
		
	
	
		
	}


