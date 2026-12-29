package pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Accountregistrationpage extends Basepage
{

	public Accountregistrationpage(WebDriver driver) 
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txtfirstname;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txtlastname;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txtemail;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txtpasswd;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement butnagree;
	
	@FindBy(xpath="//button[normalize-space()='Continue']")
	WebElement butncontn;
	
	
	public void setfirstname(String fname)
	{
		
		txtfirstname.sendKeys(fname);
	}
	
	public void lastname(String lname)
	{
		
		txtlastname.sendKeys(lname);
	}
	
	public void setemail(String email)
	{
		
		txtemail.sendKeys(email);
	}
	
	public void setpassword(String pswd)
	{
		
		txtpasswd.sendKeys(pswd);
	}
	
	public void clickagree()
	{
		
		butnagree.click();
	}
	
	public void clickcontinue()
	{
		
		butncontn.click();
	}

	

	
	
	
	
}
