package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{
	public MyAccountPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//h2[normalize-space()='My Account']")
	WebElement msgHeading;
	
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement myacctbutton;
	
	@FindBy(xpath="//div[@class='list-group']//a[text()='Logout']")
	WebElement lnkLogout;
	
	// Action 1
	public boolean isMyAccountPageExist()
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
	
	// Action 2
	public void clickMyAccount()
	{
		myacctbutton.click();
	}
	
	// Action 3
		public void clickLogout()
		{
			lnkLogout.click();
		}
}

