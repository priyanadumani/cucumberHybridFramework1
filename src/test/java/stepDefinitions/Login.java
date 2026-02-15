package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


import factory.DriverFactory;

import io.cucumber.java.en.And;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import pages.AccountPage;
import pages.HomePage;
import pages.LoginPage;

public class Login {
	
	WebDriver driver;
	private LoginPage lp;
	private AccountPage act;
	
	@Given("user is in Login page")
	public void user_is_in_Login_page() throws InterruptedException
	{
		driver=DriverFactory.getDriver();
		HomePage hp=new HomePage(driver);
		hp.clicOnMyAccount();
		lp=hp.selectLoginOption();
		
		//Thread.sleep(1000);
	}
	
	@When("user enters valid {string} in emailID field")
	public void user_enters_valid_in_emailID_field(String validEmail)
	{
		//LoginPage lp=new LoginPage(driver);   //declared in the Homepage to reduce code from stepdefinition file
		lp.enterEmailAddress(validEmail);
		
	}
	
	@And("enters valid password {string} in the password field")
	public void enters_valid_password_in_the_password_field(String validPwd)
	{
		//LoginPage lp=new LoginPage(driver);
		lp.enterPassword(validPwd);
	}
	
	@And("enters Login button")
	public void enters_Login_button()
	{
		//LoginPage lp=new LoginPage(driver);
		lp.clickLoginButton();
	}
	
	@Then("user login successfully")
	public void user_login_successfully() {
		AccountPage act=new AccountPage(driver);  //create in LoginPage 
		act.successfullymessage();
		
	}
		
	@When("user enters Invalid emailID {string} in the emaildID filed")
	public void user_enters_Invalid_emailID_in_the_emaildID_filed(String inValidEmail)
		{
		
		//LoginPage lp=new LoginPage(driver);
		lp.enterEmailAddress(inValidEmail);
		//driver.findElement(By.id("input-email")).sendKeys(inValidEmail);
			
		}
	
//	@And("enters valid password {string} in the password field")
//	public void enters_valid_password_in_the_password_field(String validEmail)
//	{
//		lp.clickLoginButton();
//		//driver.findElement(By.id("input-password")).sendKeys(validEmail);
//	}
	
	
	@Then("user get warning {string} message")
	public void user_get_warning_message(String messageText)
	{
		
		//lp.getinvalidMessagePopup();
		lp=new LoginPage(driver);
		Assert.assertTrue(lp.getinvalidMessagePopup().contains("Warning: No match for E-Mail Address and/or Password."));
		//System.out.println("user entered invalid credentials");
	}
		
	@When("user not entered emailID in the emailID field")
	public void user_not_entered_emailID_in_the_emailID_field()
	{
		//LoginPage lp=new LoginPage(driver);
		lp.enterEmailAddress("");
		//driver.findElement(By.id("input-email")).sendKeys("");
	}
	
	@And("user not enters password in the password field")
	public void user_not_enters_password_in_the_password_field()
	{
		//LoginPage lp=new LoginPage(driver);
		lp.enterPassword("");
		//driver.findElement(By.id("input-password")).sendKeys("");
		//System.out.println("User entered empty credentials");
	}
	
	

}
