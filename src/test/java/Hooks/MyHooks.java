package Hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.configReader;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;

import factory.DriverFactory;

public class MyHooks {
	
	WebDriver driver;
	
	@Before
	public  void setUp( ) throws Throwable
	{
	Properties prop=configReader.initializeProperties();
		DriverFactory.initialsBrowser(prop.getProperty("browser"));
		driver=DriverFactory.getDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(prop.getProperty("url"));
	}
	
	
	@After
	public void tearDown()
	{
		driver.quit();
	}

}
