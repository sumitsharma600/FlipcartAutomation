package automationBase;

import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import Utility.MyUtilities;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	public WebDriver driver;
	public Properties prop;
	
	public void setUp() {
		//ChromeOptions options=new ChromeOptions();
		//options.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		//options.setExperimentalOption("useAutomationExtension", false);
		WebDriverManager.chromedriver().setup();
		prop=MyUtilities.initProperties();
		String browser=MyUtilities.get("browser");
		if(browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.get(MyUtilities.get("baseURL"));
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	public void quit() {
		driver.quit();
	}
	

}
