package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.AccountRegistrationPage;
import pageObject.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
 	
	
	@Test(groups= {"Regression","Master"})
	public void verify_account_registration()
	{
		logger.info("******** Starting TC001_AccountRegistrationTest***********");
		try 
		{
		HomePage hp=new HomePage(driver);
		
		hp.clickMyAccount();
		logger.info("******** Clicked My Account**********");
		hp.clickRegister();
		logger.info("******** Clicked Register**********");
		
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		// Username
		logger.info("******** Input Customer Details**********");
		
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString()+"@gmail.com");
		
		// Password
		regpage.setPassword(randomNumber());
		
		// Policy
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		
		// Validation
		logger.info("********Validating Confirmation Message**********");
		String confmsg=regpage.getConfirmationMsg();
		
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			logger.error("Test Case Failed");
			logger.debug("Debug Logs");
			Assert.fail();
		}
		
		logger.info("*********** Test Finished **********");
	}
	
}










