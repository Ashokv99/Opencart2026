package testcases;

import java.time.Duration;



import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import Testbase.Baseclass;
import pageobject.Accountregistrationpage;
import pageobject.Homepage;





public class T001_registration extends Baseclass
{
   
	@Test
	public void login() 
	{
		
		logger.info("*** Starting T001_registration ****");

		Homepage hm = new Homepage(driver);
		hm.clickMyAccount();
		logger.info("Clicked My Account");

		hm.clickRegister();
		logger.info("Clicked Register");

		Accountregistrationpage apage = new Accountregistrationpage(driver);
		logger.info("Providing customer details");

		apage.setfirstname("Ashok");
		apage.setfirstname("vemula"); // Updated from lastname() to match setfirstname()
		apage.setemail("ashokvsah99@gmail.com");
		apage.setpassword("smartguy143");
		apage.clickagree();
		apage.clickcontinue();

		logger.info("Validating expected message");
		
		
		
			
		
	}	
	
	
	
	
}
