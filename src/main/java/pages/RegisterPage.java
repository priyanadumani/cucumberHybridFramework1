package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

	
	private WebDriver driver;
	
	public RegisterPage(WebDriver driver)
	{
		driver=this.driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="input-firstname")
	private WebElement firstNameField;
	
	@FindBy(id="input-lastname")
	private WebElement lastNameField;
	
	
	@FindBy(id="input-email")
	private WebElement emailField;
	
	@FindBy(id="input-telephone")
	private WebElement telephoneField;
	
	@FindBy(id="input-password")
	private WebElement passwordField;
	
	@FindBy(id="input-confirm")
	private WebElement confirmField;
	
	@FindBy(name="newsletter")
	private WebElement newSletterField;
	
	@FindBy(name="agree")
	private WebElement privacyPolicy;
	
	@FindBy(xpath="//input[@value='Continue']")
	private WebElement continueButton;
	
	@FindBy(xpath="//div[text()='First Name must be between 1 and 32 characters!']")
	private WebElement firstNamefieldWarningMsg;
	
	@FindBy(xpath="//div[text()='Last Name must be between 1 and 32 characters!']")
	private WebElement lastNameWarningMsg;
	
	@FindBy(xpath="//div[text()='E-Mail Address does not appear to be valid!']")
	private WebElement emailWarningMsg;
	
	@FindBy(xpath="//div[text()='Telephone must be between 3 and 32 characters!']")
	private WebElement telephoneWarningMsg;
	
	@FindBy(xpath="//div[text()='Password must be between 4 and 20 characters!']")
	private WebElement passwordWarningMsg;
	
	
	public void enterFirstname(String firstNameText)
	{
		firstNameField.sendKeys(firstNameText);
	}
	
	public void enterLastName(String lastNameText)
	{
		lastNameField.sendKeys(lastNameText);
	}
	
	public void enterEmailField(String emailText)
	{
		emailField.sendKeys(emailText);
	}
	
	public void enterTelephone(String telephoneText)
	{
		telephoneField.sendKeys(telephoneText);
	}
	
	public void enterPassword(String passwordText)
	{
		passwordField.sendKeys(passwordText);
	}
	
	public void selectConfirmPassword(String ConfirmPasswordText)
	{
		confirmField.sendKeys(ConfirmPasswordText);
	}
	
	public void selectNewsletter()
	{
		newSletterField.click();
	}
	
	public void selectPrivatePolicy()
	{
		privacyPolicy.click();
	}
	
	public void ContinueButton()
	{
		continueButton.click();
	}
	
	public String enterFirstname1(String firstNameText)
	{
		return firstNamefieldWarningMsg.getText();
	}
	
	public String enterLastName1(String lastNameText)
	{
		 return lastNameWarningMsg.getText();
	}
	
	public String enterEmailField1(String emailText)
	{
		 return emailWarningMsg.getText();
	}
	
	public String enterTelephone1(String telephoneText)
	{
		return telephoneWarningMsg.getText();
	}
	
	public String enterPassword1(String passwordText)
	{
		return passwordWarningMsg.getText();
	}
	
	public String selectConfirmPassword1(String ConfirmPasswordText)
	{
		return confirmField.getText();
	}
	
	
}
