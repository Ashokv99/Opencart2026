package pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Myaccount extends Basepage
{

	public Myaccount(WebDriver driver) {
	    super(driver);
	}

	@FindBy(xpath = "//h2[text()='My Account']") // MyAccount Page heading
	WebElement msgHeading;

	public boolean isMyAccountPageExists()
	{
	    try
	    {
	        return (msgHeading.isDisplayed());
	    }
	    catch(Exception e)
	    {
	        return false;
	    }
	}
	
	
}
