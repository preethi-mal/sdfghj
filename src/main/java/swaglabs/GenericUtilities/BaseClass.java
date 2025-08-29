package swaglabs.GenericUtilities;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import io.github.bonigarcia.wdm.WebDriverManager;
public class BaseClass
{
	public FileUtility fu = new FileUtility();
	public JavaUtility ju = new JavaUtility();
	public WebDriverUtility wu = new WebDriverUtility();
	
	public WebDriver driver ;
	
	@BeforeSuite
	public void bsConfig()
	{
		System.out.println("Database connection established");
	}
	
	@BeforeClass
	public void bcConfig() throws IOException
	{
		String BROWSER = fu.readDataFromPropertyFile("browser");
		String URL = fu.readDataFromPropertyFile("url");
		
		if(BROWSER.equals("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if(BROWSER.equals("Edge"))
		{
			driver = new EdgeDriver();
		}
		else if(BROWSER.equals("firefox"))
		{
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		}
		else
		{
			driver = new ChromeDriver();
		}
		
		wu.implicitWait(driver);
		wu.maximizeWindow(driver);
		driver.get(URL);
		
		System.out.println("Browser launch successfull");	
	}
	
	@BeforeMethod
	public void bmConfig() throws IOException
	{
		String USERNAME = fu.readDataFromPropertyFile("username");
		String PASSWORD = fu.readDataFromPropertyFile("password");
		
		System.out.println("Login to App Successfull");
	}
	
	@AfterMethod
	public void amConfig()
	{
		
	}
	
	@AfterClass
	public void acConfig()
	{
		driver.quit();
		System.out.println("Browser closed successfully");	
	}
	
	@AfterSuite
	public void asConfig()
	{
		System.out.println("Database connection closed");
	}

}
