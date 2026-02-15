package utils;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementUtils {
	
	WebDriver driver;
	public ElementUtils(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void ElementToBeClickable(WebElement element, long durationOfSeconds)
	{
		//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(durationOfSeconds));
		//WebElement wb=wait.until((ExpectedConditions.elementToBeClickable(element)));
		WebElement wb=waitForElement(element,durationOfSeconds);
		wb.click();
		
	}
	
	
	public void typeTextIntoElement(WebElement element,String textToBeType, long durationOfSeconds)
	{
		
		//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(durationOfSeconds));
		//WebElement wb=wait.until(ExpectedConditions.elementToBeClickable(element));
		
		//instead of writing two line code need to write single line code
		WebElement wb=waitForElement(element,durationOfSeconds);
		wb.click();
		wb.clear();
		wb.sendKeys(textToBeType);
	}
	
	//wait for element for to display/select dropdown
	public WebElement waitForElement(WebElement element, long durationOfSeconds)
	{
		WebElement elements=null;
		try{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(durationOfSeconds));
		
		WebElement WebElement=wait.until(ExpectedConditions.elementToBeClickable(element));
		WebElement.click();
		}
		catch(Throwable e)
		{
			e.printStackTrace();
		}
		return elements;
	}
	
	public void selectOptinInDropdown(WebElement element, String dropDownOption, long durationOfSeconds)
	{
		WebElement WebElement=waitForElement(element,durationOfSeconds);
		Select select=new Select(WebElement);
		select.selectByVisibleText(dropDownOption);
	}
	
	
	
	//Alerts
	public void acceptAlert(WebElement element, long durationOfSeconds)
	{
		//waiting for alert using waitForalert method
		Alert alert=waitForalert(durationOfSeconds);
		alert.accept();
	}
	
	//Alert dismiss
	public void dismiss(WebElement element, long durationOfSeconds)
	{
		Alert alert=waitForalert(durationOfSeconds);
		alert.dismiss();
	}
	
	//Wait method to alert to be accept/or show popup
	public Alert waitForalert(long durationOfSeconds)
	{
		Alert alert=null;
		try {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(durationOfSeconds));
		wait.until(ExpectedConditions.alertIsPresent());
		}
		catch(Throwable e)
		{
			e.printStackTrace();
		}
		return alert;
	}
	
	//Wait for mouseHoverElement to be click
	public void mouseHoverElement(WebElement element, long durationOfSeconds)
	{
		WebElement WebElement=waitForVisibilityForText(element, durationOfSeconds);
		Actions action=new Actions(driver);
		action.moveToElement(WebElement).click().build().perform();
	}
	
	public WebElement waitForVisibilityForText(WebElement element,long durationOfSeconds)
	{
		WebElement WebElement=null;
		
		try{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(durationOfSeconds));
		wait.until(ExpectedConditions.visibilityOf(element));

		}
		catch(Throwable e)
		{
			e.printStackTrace();
		}
		return WebElement;
	}
	
	
}
