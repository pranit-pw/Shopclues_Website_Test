package Browser_Setup;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Base {
	
	// Methods for open browser
	public static WebDriver openChromeBrowser () {
		System.setProperty("webdriver.chrome.driver","src\\main\\resources\\BrowsersExe\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		return driver;
	}
	
	
	public static WebDriver openEdgeBrowser () {
		System.setProperty("webdriver.edge.driver","src\\main\\resources\\BrowsersExe\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();		
		return driver;
	}


}
