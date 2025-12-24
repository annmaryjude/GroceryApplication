package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {
public WebDriver driver;
	
	public ManageNewsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);// to initialise initElements included in PageFactory
		
	}
	@FindBy(xpath="//a[@class='btn btn-rounded btn-danger']") WebElement newbutton;
	@FindBy(id="news") WebElement news;
	@FindBy(xpath="//button[@class='btn btn-danger']") WebElement save;
	@FindBy(xpath="//a[@class='btn btn-default btn-fix']") WebElement cancelbtn;
	@FindBy(xpath="//a[@class='btn btn-rounded btn-primary']") WebElement searchbtn;
	@FindBy(xpath="//button[@class='btn btn-danger btn-fix']") WebElement srchbutton;
	@FindBy(xpath="//input[ @name='un']") WebElement title;
	@FindBy(xpath="//a[@class='btn btn-default btn-fix']") WebElement reset;
	@FindBy(xpath="//a[@class='btn btn-rounded btn-warning']") WebElement resetbutton;
	@FindBy(xpath="//label[@for='news']") WebElement news_title;
	@FindBy(xpath="//label[text()='News']") WebElement nws_title;
	@FindBy(xpath="//h4[text()='Manage News']") WebElement managenewstitle;
	
	public ManageNewsPage clickOnNewButton() {
		newbutton.click();
		return this;
	}
	public ManageNewsPage enterNewsOnNewsField(String nw_news) {
		news.sendKeys(nw_news);
		return this;
		
	}
	public ManageNewsPage clickOnSaveButton() {
		save.click();
		return this;
	}
	public ManageNewsPage clickOnCancelButton() {
		cancelbtn.click();
		return this;
	}
	public ManageNewsPage clickOnSearchbutton() {
		searchbtn.click();
		return this;
	}
	public ManageNewsPage enterTitleOnNewsField(String nw_news) {
		title.sendKeys(nw_news);
		return this;
	   	
	}
	public ManageNewsPage clickOnSearchOnSearchSection() {
		srchbutton.click();
		return this;
	}
	public void clickOnResetOnSearchSection() {
		reset.click();
		
	}
	public ManageNewsPage clickOnResetButton() {
		resetbutton.click();
		return this;
	}
	public String isNewsTitleDisplayed() {
		return news_title.getText();
	}
	public String isNewsSisplayedInSearchSection() {
		return nws_title.getText();
	}
    public String isManageNewsDisplayed() {
    	return managenewstitle.getText();
    }
}
