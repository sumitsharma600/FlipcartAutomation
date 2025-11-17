package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Utility.MyUtilities;
import automationBase.BaseClass;

public class LoginPage extends BaseClass{
	WebDriver driver;
	MyUtilities action;
	MyUtilities wait;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		this.action=new MyUtilities(driver);
		this.wait=new MyUtilities(driver);
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='Login']")
	WebElement loginmenu;
	
	@FindBy(xpath="//a[text()='Login']")
	WebElement loginbtn;
	
	@FindBy(xpath="//input[@class='r4vIwl BV+Dqf']")
	WebElement loginBox;
	
	@FindBy(xpath="//button[text()='Request OTP']")
	WebElement otpbtn;
	
	
	public void clickOnLogin() {
	action.hoverAndClick(loginmenu, loginbtn);
	}
	
	public void enterDetail(String email) {
		loginBox.clear();
		loginBox.sendKeys(email);
	}
	
	public void clickOnOtp() {
		otpbtn.click();
	}

}
