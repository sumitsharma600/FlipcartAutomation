package automationTests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Pages.LoginPage;
import Utility.MyUtilities;
import automationBase.BaseClass;

public class LoginTest extends BaseClass {
	LoginPage ob;
	
	@BeforeClass
	public void setup() {
		setUp();
		ob=new LoginPage(driver);
	}
	
	@Test
	public void testLogin() {
		System.out.println("Login test Started....");
	}
	@Test
	public void clickonLogin() {
		ob.clickOnLogin();
	}
	@Test
	public void enterEmail() {
		String email=MyUtilities.get("email");
		ob.enterDetail(email);
	}
	public void clickonOtp() {
		ob.clickOnOtp();
	}
	@AfterClass
	public void quit1() {
		quit();
		
	}
	
	

}
