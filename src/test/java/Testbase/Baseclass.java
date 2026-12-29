package Testbase;

import org.testng.annotations.AfterClass;

import org.testng.annotations.BeforeClass;

import com.beust.jcommander.Parameter;

import java.time.Duration;


import org.apache.logging.log4j.Logger;//logt4j

import org.apache.logging.log4j.LogManager; //log4j

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;




public class Baseclass 
{
	 public WebDriver driver;
	public Logger logger;
		
	   @BeforeClass
	  
	  
	   public void setup(String os,String br)
	   {
		   
		   
		   logger=LogManager.getLogger(this.getClass());
		   
		   WebDriver driver=new ChromeDriver();
		   driver.manage().deleteAllCookies();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		     driver.get("https://www.opencart.com/index.php?route=cms/demo");
		     driver.manage().window().maximize();
		     driver.findElement(By.xpath("//span[normalize-space()='View Store Front']")).click();   

	   }
	   

		@AfterClass
		public void teardown()
		{
			driver.close();
		}
		
		
		public String randomeString()
		
		{
			String generatedstring=RandomStringUtils.randomAlphanumeric(10);
			return generatedstring;
			
		}
		
	public String randomeNumber()
		
		{
			String generatednumber=RandomStringUtils.randomNumeric(5);
			return generatednumber;
			
		}

	public String randomeAlphanumeric()

	{
		String generatednumber=RandomStringUtils.randomNumeric(5);
		String generatedstring=RandomStringUtils.randomAlphanumeric(10);
		return (generatednumber+"@"+generatedstring);
		
	}
	
	
	
}
