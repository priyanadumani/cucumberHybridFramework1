package factory;

 import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
 
  
public class DriverFactory {
	
	static WebDriver driver=null;
	
	public  static void initialsBrowser(String browser)
	{
		if(browser.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		
		else if(browser.equals("fireFox"))
		{
			driver=new FirefoxDriver();
		}
		
		else if(browser.equals("edge"))
		{
			driver=new EdgeDriver();
		}
		
		
		
	}
	
	
		public static  WebDriver getDriver()
		{
			return driver;
		}
		
		
		
		
		
		
		
		
	
	

}
