package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utilities.PageUtility;



public class AdminUsersPage {
public WebDriver driver;
	
	public AdminUsersPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);// to initialise initElements included in PageFactory
		
	}
	PageUtility pgutil=new PageUtility();
	
	@FindBy(xpath="//a[@class='btn btn-rounded btn-danger']") WebElement newbutton;
	@FindBy(id="username") WebElement usrname;
	@FindBy(id="password") WebElement pw;
	@FindBy(id="user_type") WebElement usertype;
	@FindBy(xpath="//button[@class='btn btn-block-sm btn-danger' and @name='Create']") WebElement savebtn;
	@FindBy(xpath="//a[@class='btn btn-rounded btn-primary']") WebElement search;
	@FindBy(xpath="//input[@id='un']") WebElement new_user;
	@FindBy(id="ut") WebElement usr_type;
	@FindBy(xpath="//button[@class='btn btn-block-sm btn-danger' and @name='Search']") WebElement srch;
	@FindBy(xpath="//a[@class='btn btn-rounded btn-warning']") WebElement reset;
	@FindBy(xpath="//label[@for='password']") WebElement pw_title;
	@FindBy(xpath="//label[text()='User Type']") WebElement usertype_title;
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']") WebElement alert_title;
	@FindBy(xpath="//h1[text()='Admin Users']") WebElement adminuser_title;
	
	
	
	public AdminUsersPage clickOnnewbutton(){
		newbutton.click();
		return this;
	}
	public AdminUsersPage enterUserNameInNewSection(String usrname_nw)	{
		usrname.sendKeys(usrname_nw);
		return this;
	}
	public AdminUsersPage enterPasswordInNewSection(String pass_nw) {
		pw.sendKeys(pass_nw);
		return this;
	}
	public AdminUsersPage selectUserTypeInNewSection(int index1) {
		pgutil.selectDragDropWithIndex(usertype, index1);
		return this;
		
	}
	public AdminUsersPage clickOnSaveButtonInNewButton()	{
	   savebtn.click();
	   return this;
		
	}
	public AdminUsersPage clickOnSearchButton() {
		search.click();
		return this;
	}
	public AdminUsersPage enterUserNameInSearchSection(String username_nw) {
		new_user.sendKeys(username_nw);
		return this;
	}
	public AdminUsersPage selectUserTypeInSearchSection(int index1) {
		pgutil.selectDragDropWithIndex(usertype, index1);
		return this;
		
	}
	public AdminUsersPage clickOnSearchButtonInSearchSection() {	
		srch.click();
		return this;

}
	public AdminUsersPage clickOnReset() {
		reset.click();
		return this;
		
	}
	public boolean isAlertTitleDisplayed() {
		return alert_title.isDisplayed();
	}
	public String isUserTypeTitleDisplayed() {
		return usertype_title.getText();
	}
	public String isAdminUserTitleDisplayed() {
		return adminuser_title.getText();
	}
	}


	