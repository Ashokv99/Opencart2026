package testcases;

import Testbase.Baseclass;
import pageobject.Homepage;
import pageobject.Loginpage;
import pageobject.Myaccount;

public class T003datadriven  extends Baseclass
{
	
	public void verifylogin()
	{
//homepage
	Homepage hp=new Homepage(driver);
	hp.clickMyAccount();
	hp.clicklogin();
		
	//loginpage
	Loginpage lp=new Loginpage(driver);
	lp.setEmail("ashokv.sas99@gmail.com");
	lp.setPassword("smartguy@143");
	lp.clickLogin();
	
	//myacount
	Myaccount ma=new Myaccount(driver);
    boolean	targetpage=ma.isMyAccountPageExists();
	
		
		
	}
	
	
	
}
