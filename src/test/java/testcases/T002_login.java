package testcases;



import org.testng.Assert;
import org.testng.annotations.Test;

import Testbase.Baseclass;
import pageobject.Homepage;
import pageobject.Loginpage;
import pageobject.Myaccount;

public class T002_login extends Baseclass

{
   @Test
	public void verify_login()
	{
		//Home page
		logger.info("*****starting the test case******");
		try
		{
		Homepage hr=new Homepage(driver);
		hr.clickMyAccount();
		hr.clicklogin();
		
		//loginpage
		Loginpage lp=new Loginpage(driver);
		lp.setEmail("ashokv.sas99@gmail.com");
		lp.setPassword("smartguy@143");
		lp.clickLogin();
		
		
		//Myaccountpage
		
		Myaccount my=new Myaccount(driver);
		 boolean targetpage=my.isMyAccountPageExists();
		// Assert.assertEquals(targetpage, true,"login failed");
		 Assert.assertTrue(targetpage);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		
		 logger.info("******finised test T002**********");
		
	}
	

	
	
	
}
