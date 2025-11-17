package Utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MyUtilities {
	WebDriver driver;
	Actions actions;
	WebDriverWait waits;
	public static Properties prop;
    
    public MyUtilities(WebDriver driver) {
    	this.driver=driver;
    	this.actions=new Actions(driver);
    	this.waits=new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void hover(WebElement element) {
    	actions.moveToElement(element).pause(500).perform();;
    }
    public void hoverAndClick(WebElement hoverElement, WebElement clickElement) {
    	actions.moveToElement(hoverElement)
    	.pause(500)
    	.moveToElement(clickElement)
    	.pause(500)
    	.click()
    	.build()
    	.perform();
    }
    public void clickableWait(WebElement element) {
    	 waits.until(ExpectedConditions.elementToBeClickable(element));
    }
    public void JsClick(WebElement element) {
    	JavascriptExecutor js=(JavascriptExecutor)driver;
    	js.executeScript("arguments[0].click();", element);
    	}
    public static Properties initProperties() {
    	prop=new Properties();
    	InputStream ip=MyUtilities.class.getClassLoader().getResourceAsStream("config.properties");
    	try {
			prop.load(ip);
		} catch (IOException e) {
			e.printStackTrace();
		}
    	return prop;
    }
	public static String get(String key) {
		
		return prop.getProperty(key);
	}
    	
    }
