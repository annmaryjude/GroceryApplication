package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
public WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);// to initialise initElements included in PageFactory
		
	}
	@FindBy(xpath="//a[@class='nav-link' and @data-toggle='dropdown']") WebElement admin;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/logout' and @class='dropdown-item']") WebElement logout;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and @class='small-box-footer']") WebElement adminUser;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news' and @class='small-box-footer']") WebElement moreinfonewsbutton;
	@FindBy(xpath="//p[@class='login-box-msg']") WebElement logouttxt;
	
	public HomePage clickOnAdminField () {
		admin.click();
		return this;
	}
	public LoginPage clickOnLogoutbutton() {
		logout.click();
		return new LoginPage(driver);
	}
	
	public AdminUsersPage clickOnAdminUser() {
		adminUser.click();
		return new AdminUsersPage(driver);
	}	
	public ManageNewsPage clickOnMoreInfoOnNewsIcon() {
		moreinfonewsbutton.click();
		return new ManageNewsPage(driver);
	}
	public String isTitledisplayed() {
		return logouttxt.getText();
		
	}
	}



