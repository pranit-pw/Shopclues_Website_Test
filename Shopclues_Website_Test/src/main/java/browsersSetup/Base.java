package browsersSetup;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Base {
	
	//Method for Launch Web browser
	public static WebDriver openChromeBrowser () {
		System.setProperty("webdriver.chrome.driver", "src\\main\\resources\\BrowsersExe\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		return driver;
	}
	
	public static WebDriver openEdgeBrowser() {
		System.setProperty("webdriver.edge.driver", "src\\main\\resources\\BrowsersExe\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		return driver;
	}
	
	public static WebDriver openFirefoxDriver() {
		System.setProperty("webdriver.gecho.driver", "src\\main\\resources\\BrowsersExe\\");
		WebDriver driver = new FirefoxDriver();
		return driver;
	}

}
