package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtility;

public class LoginPage {
public WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);// to initialise initElements included in PageFactory
		
	}
	WaitUtility waitutl=new WaitUtility();
	@FindBy(name="username") WebElement username;
	@FindBy(name="password") WebElement password;
	@FindBy(xpath="//button[text()='Sign In']") WebElement signInbtn;
	@FindBy(xpath="//p[text()='Dashboard']") WebElement dashbd;
	@FindBy(xpath="//b[text()='7rmart supermarket']") WebElement logintext;
	
	public LoginPage enterUsernameonusernameField(String usernamevalue) {
		username.sendKeys(usernamevalue);
		return this;
	}
	public LoginPage enterPasswordonPasswordField(String passwordvalue) {
		password.sendKeys(passwordvalue);
		return this;
	}
	public HomePage clickonSignInButton() {
		waitutl.waitUntilElementToBeClickable(driver, signInbtn);
		signInbtn.click();
		return new HomePage(driver);
		
		
		
	}
    public  boolean isDashboardDisplayed() {
    	return dashbd.isDisplayed();
    	
    	 }
    public String isTitleDisplayed() {
    	return logintext.getText();
    }
}
