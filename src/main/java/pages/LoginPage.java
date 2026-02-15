package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(id="input-email")
	private WebElement EmailAddress;
	
	@FindBy(id="input-password")
	private WebElement ValidPassword;
	
	@FindBy(xpath="//input[@value='Login']")
	private WebElement LoginButton;
	
	@FindBy(xpath="//div[contains(@class,'alert-dismissible')]")
	private WebElement warningMessage;
	
	
	public void enterEmailAddress(String emailText)
	{
		EmailAddress.sendKeys(emailText);
	}
	
	public void enterPassword(String validPassword)
	{
		ValidPassword.sendKeys(validPassword);
	}
	
	public LoginPage clickLoginButton()
	{
		LoginButton.click();
		return new LoginPage(driver);
	}
	
	public String getinvalidMessagePopup()
	{

		return warningMessage.getText();
	}
	
	
	
	
}
