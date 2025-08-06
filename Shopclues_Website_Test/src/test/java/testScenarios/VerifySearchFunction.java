package testScenarios;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import browsersSetup.Base;
import utils.Utility;
import websitePages.HomePage;
public class VerifySearchFunction extends Base {
	
	WebDriver driver;
	HomePage homePage;
	SoftAssert soft;
	String testId;
	
	
	
	@Parameters ("browser")
	@BeforeTest
	public void openWebBrowser(String browserName) {
		System.out.println("VerifySearchFunction.@BeforeTest");
		if(browserName.equals("Chrome"))
		{
			driver = openChromeBrowser();
		}
		if(browserName.equals("Edge"))
		{
			driver = openEdgeBrowser();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	
	
	
	
	@BeforeClass
	public void createPomObject() {
		System.out.println("VerifySearchFunction.@BeforeClass");
		homePage = new HomePage(driver);
		soft = new SoftAssert();
	}
	
	
	
	
	@BeforeMethod
	public void launchWebApplication() {
		System.out.println("VerifySearchFunction.@BeforeTest");
		driver.get("https://www.shopclues.com/");
	}
	
	
	
	
	@Test(priority = 1)
	public void verifySearchingForProductWithValidKeywordDisplaysRelevantResults() throws Exception {
		System.out.println("VerifySearchFunction.verifySearchingForProductWithValidKeywordDisplaysRelevantResults");
		testId = "TC_SF_001";
		try
		{
			homePage.clickOnpopUpDontAllowButton();
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		homePage.enterSearchKeywordInSearchBox(Utility.getDataFromExcelSheet("SearchFunction", 2, 5));
		homePage.clickOnSearchButton();
		
		String actualResult = homePage.getProductCategory();
		System.out.println(actualResult);
		String expectedResult = Utility.getDataFromExcelSheet("SearchFunction", 3, 6);
		System.out.println(expectedResult);
		
		homePage.clearSearchBox();
		homePage.enterSearchKeywordInSearchBox(Utility.getDataFromExcelSheet("SearchFunction", 3, 5));
		homePage.clickOnSearchButton();
		
		String actualResult1 = homePage.getProductCategory();
		System.out.println(actualResult1);
		String expectedResult1 = Utility.getDataFromExcelSheet("SearchFunction", 3, 7);
		System.out.println(expectedResult1);
		
		soft.assertEquals(actualResult, expectedResult);
		soft.assertEquals(actualResult1, expectedResult1);
		
		soft.assertAll();
		
	}
	
	
	
	
	@Test(priority = 2)
	public void verifySearchingForAnInvalidKeyword() throws Exception {
		System.out.println("VerifySearchFunction.verifySearchingForAnInvalidKeyword");
		testId = "TC_SF_001";
		homePage.enterSearchKeywordInSearchBox(Utility.getDataFromExcelSheet("SearchFunction", 4, 5));
		homePage.clickOnSearchButton();
		
		String actalResult = homePage.getInvalidSearchErrorMessage();
		System.out.println(actalResult);
		String expectedResult = Utility.getDataFromExcelSheet("SearchFunction", 5, 6);
		System.out.println(expectedResult);
		
		soft.assertEquals(actalResult, expectedResult);
		soft.assertAll();
	}
	
	
	
	
	@AfterClass
	public void clearPomObject() {
		homePage = null;
		soft = null;
	}
	
	
	
	
	@AfterTest
	public void tearDown() {
		if(driver != null)
		{
			driver.quit();
		}
		driver = null;
		System.gc();
	}	
	
	
	

}
