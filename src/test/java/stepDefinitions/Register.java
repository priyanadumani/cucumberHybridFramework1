package stepDefinitions;

import java.util.Map;



import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import factory.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AccountPage;
import pages.HomePage;
import pages.RegisterPage;

public class Register {
	
	WebDriver driver;
	//private DataTable dataTable;
	
	@Given("user is in Register page")
	public void user_is_in_Register_page()
	{
		driver=DriverFactory.getDriver();
		HomePage hp=new HomePage(driver);
		hp.clicOnMyAccount();
		//hp.RegisterLink();


	}
	
	@When("user enter the below details")
	public void user_enter_the_below_details(DataTable dataTable)
	{
		//<String, String> map=dataTable.asMap(String.class, String.class);
		Map<String, String> map=dataTable.asMap(String.class, String.class);
		RegisterPage RG=new RegisterPage(driver);
		RG.enterFirstname(map.get("firstName"));
		RG.enterLastName(map.get("lastName"));
		RG.enterEmailField(map.get("Email"));
		RG.enterTelephone(map.get("telephone"));
		RG.enterPassword(map.get("password"));
		RG.selectConfirmPassword(map.get("confirmPassword"));
		RG.selectNewsletter();
		RG.selectPrivatePolicy();
		
		//driver.findElement(By.id("input-firstname")).sendKeys(map.get("firstName"));
		//driver.findElement(By.id("input-lastname")).sendKeys(map.get("lastName"));
		//driver.findElement(By.id("input-email")).sendKeys(map.get("Email"));
		//driver.findElement(By.id("input-telephone")).sendKeys(map.get("telephone"));
		//driver.findElement(By.id("input-password")).sendKeys(map.get("password"));
		//driver.findElement(By.id("input-confirm")).sendKeys(map.get("confirmPassword"));
		//driver.findElement(By.name("newsletter")).click();
		//driver.findElement(By.name("agree")).click();
		
			}
	
	@And("user enters continue button")
	public void user_enters_continue_button()
	{
		RegisterPage RG=new RegisterPage(driver);
		RG.ContinueButton();
		//driver.findElement(By.xpath("//input[@value='Continue']")).click();
	}
	
	@Then("user successfully registered")
	public void user_successfully_registered()
	{
		AccountPage AP=new AccountPage(driver);
		Assert.assertTrue(AP.successMessage().contains("Your Account Has Been Created!"));
	}
	
	@And("user not enters the below details")
	public void user_not_enters_the_below_details()
	{
		//validations;
		
	}
	
	@Then("user get warning {string} messages")
	public void user_get_warning_messages(DataTable dataTable)
	{
		
		Map<String, String> map=dataTable.asMap(String.class, String.class);
		//RegisterPage RG=new RegisterPage(driver);
		
		Assert.assertEquals("First Name must be between 1 and 32 characters!", map.get("firstName"));
		Assert.assertEquals("Last Name must be between 1 and 32 characters!", map.get("lastName"));
		Assert.assertEquals("E-Mail Address does not appear to be valid!", map.get("Email"));
		Assert.assertEquals("Telephone must be between 3 and 32 characters!", map.get("telephone"));
		Assert.assertEquals("Password must be between 4 and 20 characters!", map.get("password"));
		
		//RG.enterFirstname1(map.get("firstName"));
		//RG.enterLastName1(map.get("lastName"));
		//RG.enterPassword1(map.get("Email"));
		//RG.enterTelephone1(map.get("telephone"));
		//RG.enterPassword1(map.get("password"));
		//RG.selectConfirmPassword1(map.get("confirmPassword"));
	}
}

