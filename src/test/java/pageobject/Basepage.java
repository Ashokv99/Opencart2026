package pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Basepage
{
	WebDriver driver;

	public Basepage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	//if click button not worked try this
	//sol2
	//btnContinue.submit();

	//sol3
	//Actions act=new Actions(driver);
	//act.moveToElement(btnContinue).click().perform();

	//sol4
	//JavascriptExecutor js=(JavascriptExecutor)driver;
	//js.executeScript("arguments[0].click();", btnContinue);

	//Sol 5
	//btnContinue.sendKeys(Keys.RETURN);

	//Sol6
	//WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
	//mywait.until(ExpectedConditions.elementToBeClickable(btnContinue)).click();
	
}
