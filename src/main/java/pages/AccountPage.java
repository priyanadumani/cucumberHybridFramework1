package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountPage {
	
	WebDriver driver;
	
	public AccountPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(linkText="Edit your account information")
	private WebElement SuccessMsg;
	
	@FindBy(xpath="//div[@id='content']/h1")
	private WebElement successMessages;
	
	
	public boolean successfullymessage()
	{
		 return SuccessMsg.isDisplayed();
	}
	
	public String successMessage()
	{
		return successMessages.getText();
	}

}
