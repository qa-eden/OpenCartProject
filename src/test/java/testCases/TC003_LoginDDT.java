package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

/*
 Data is Valid - Login Success - Test Passed - logout
 							Login Failed - Test Fail
 Data is invalid - Login Success - Test Failed - logout
 							Login Failed - Test Passed
 */

public class TC003_LoginDDT extends BaseClass {
	
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups="Datadriven")
	public void verifyLoginDTT(String email,String password, String result)
	{
		logger.info("******Starting TC003_LoginDDT Test**********");
		
		try 
		{
		// Home Page
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		// Login Page
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(email);
		lp.setPassword(password);
		lp.clickLogin();
		
		// Validation
		MyAccountPage myacc=new MyAccountPage(driver);
		boolean targetPage=myacc.isMyAccountPageExist();			
		
		// Condition 1
		if(result.equalsIgnoreCase("valid"))
		{
			if(targetPage==true)
			{
				myacc.clickLogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		
		// Condition 2
		if(result.equalsIgnoreCase("invalid"))
		{
			if(targetPage==true)
			{
				myacc.clickLogout();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
	}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("*********Finished TC003_LoginDDT********");
	}
}
