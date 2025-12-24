package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationcore.Base;
import constant.Constant;
import pages.AdminUsersPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utilities.ExcelUtility;
import utilities.ExcelUtilityNew;

public class ManageNewsTest extends Base {
	HomePage hp;
	ManageNewsPage manewspg;
	@Test(description="user is trying to add new news")
	
	public void verifyUserIsAbleToAddNewNews() throws IOException {
		String usernamevalue=ExcelUtility.getStringData(0,0,"loginpage");
		String passwordvalue=ExcelUtility.getStringData(0,1,"loginpage");
	LoginPage lp=new LoginPage(driver);
	lp.enterUsernameonusernameField(usernamevalue).enterPasswordonPasswordField(passwordvalue).clickonSignInButton();
	
	
	manewspg=hp.clickOnMoreInfoOnNewsIcon();
	
	String nw_news=ExcelUtility.getStringData(0,0,"news");
	
	
	manewspg.clickOnNewButton().enterNewsOnNewsField(nw_news).clickOnSaveButton();
	//manewspg.clickOnCancelButton();
	
	String expected="News *";
	String actual=manewspg.isNewsTitleDisplayed();
	Assert.assertEquals(actual, expected, Constant.ADDNEWSERROR);
	
}
	@Test(description="user is trying to search the news")
	
	public void verifyUserIsAbleToSearchNews() throws IOException {
		String usernamevalue=ExcelUtility.getStringData(0,0,"loginpage");
		String passwordvalue=ExcelUtility.getStringData(0,1,"loginpage");
	LoginPage lp=new LoginPage(driver);
	lp.enterUsernameonusernameField(usernamevalue).enterPasswordonPasswordField(passwordvalue).clickonSignInButton();
	
	
	manewspg=hp.clickOnMoreInfoOnNewsIcon();
	
	String nw_news=ExcelUtility.getStringData(0,0,"news");
	
	
	manewspg.clickOnSearchbutton().enterTitleOnNewsField(nw_news).clickOnSearchOnSearchSection();
	//manewspg.clickOnResetOnSearchSection();
	
	String expected="News";
	String actual=manewspg.isNewsSisplayedInSearchSection();
	Assert.assertEquals(actual, expected, Constant.SEARCHNEWSERROR);
		
	}
	
	@Test(description="user is trying to reset")
	
	public void verifyUserIsAbleToReset() throws IOException {
		String usernamevalue=ExcelUtility.getStringData(0,0,"loginpage");
		String passwordvalue=ExcelUtility.getStringData(0,1,"loginpage");
	LoginPage lp=new LoginPage(driver);
	lp.enterUsernameonusernameField(usernamevalue).enterPasswordonPasswordField(passwordvalue).clickonSignInButton();
	
	
	manewspg=hp.clickOnMoreInfoOnNewsIcon();
	
	String nw_news=ExcelUtility.getStringData(0,0,"news");
	
	
	manewspg.clickOnResetButton();
		
	String expected="Manage News";
	String actual=manewspg.isManageNewsDisplayed();
	Assert.assertEquals(actual, expected, Constant.RESETNEWSERROR);
	}
	
	}


