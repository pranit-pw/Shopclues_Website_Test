package testScenarios;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.asserts.SoftAssert;

import browsersSetup.Base;
import utils.Utility;
import websitePages.HomePage;
import websitePages.LogInPage;


public class VerifyLogInFunction extends Base {
	
	WebDriver driver;
	HomePage homePage;
	LogInPage logInPage;
	SoftAssert soft;
	String testId;
	
	
	
	@Parameters ("browser")
	@BeforeTest
	public void openWebBrowser(String browserName) {
		System.out.println("VerifyLogInFunction.@BeforeClass");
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
		System.out.println("VerifyLogInFunction.@BeforeMethod");
		homePage = new HomePage(driver);
		logInPage = new LogInPage(driver);
		soft = new SoftAssert();
	}
	
	
	
	
	
	@BeforeMethod
	public void launchWebApplication() {
		System.out.println("VerifyLogInFunction.@BeforeTest");
		driver.get("https://www.shopclues.com/");
	}
	
	
	
	
	
	@Test(priority = 1)
	public void verifyLogInWithValidCredentials() throws Exception {
		testId = "TC_LOGIN_001";
		System.out.println("VerifyLogInFunction.verifyLogInWithValidCredentials");
		try
		{
			homePage.clickOnpopUpDontAllowButton();
		}
		catch(Exception e)
		{
			System.out.println("Pop Up Not Appear" + e);
		}
		homePage.goAndClickOnSingInButton();
		logInPage.enterValidEmail();
		logInPage.clickOnLogInRegisterPageCloseButton();
	}
	
	
	
	
	
	@Test(priority = 2)
	public void verifyLogInWithInvalidUserName() throws Exception {
		testId = "TC_LOGIN_002";
		System.out.println("VerifyLogInFunction.verifyLogInWithInvalidUserName");
		homePage.goAndClickOnSingInButton();
		logInPage.enterInalidEmail();
		logInPage.clickOnLogInViaOTPButton();
		
		String actualErrorMessage = logInPage.getErrorMessageOfInvalidUser();
		System.out.println(actualErrorMessage);
		String ecpectedErrorMessage = Utility.getDataFromExcelSheet("LoginFunction", 10, 6);
		System.out.println(ecpectedErrorMessage);
		
		AssertJUnit.assertEquals(actualErrorMessage, ecpectedErrorMessage);
		soft.assertAll();
	}
	
	
	
	
	
	@Test(priority = 3)
	public void verifyLogInWithInvalidPassword() throws Exception {
		testId = "TC_LOGIN_003";
		System.out.println("VerifyLogInFunction.verifyLogInWithInvalidPassword");
		homePage.goAndClickOnSingInButton();
		logInPage.enterValidEmail();
		logInPage.clickOnLogInRegisterPageCloseButton();
	}
	
	
	
	
	
	@Test(priority = 4)
	public void verifyLoginWithEmptyUsernameField() throws Exception {
		testId = "TC_LOGIN_004";
		System.out.println("VerifyLogInFunction.verifyLoginWithEmptyUsernameField");
		homePage.goAndClickOnSingInButton();
		logInPage.clickOnLogInViaOTPButton();
		
		String actualErrorMessage = logInPage.getErrorMessageOfEmptyUser();
		System.out.println(actualErrorMessage);
		String ecpectedErrorMessage = Utility.getDataFromExcelSheet("LoginFunction", 19, 6);
		System.out.println(ecpectedErrorMessage);
		
		AssertJUnit.assertEquals(actualErrorMessage, ecpectedErrorMessage);
		soft.assertAll();
	}
	
	
	
	
	
	@Test(priority = 5)
	public void verifyLoginWithEmptyPasswordField() {
		testId = "TC_LOGIN_005";
		System.out.println("VerifyLogInFunction.verifyLoginWithEmptyPasswordField");
		homePage.goAndClickOnSingInButton();
		logInPage.clickOnLogInRegisterPageCloseButton();
	}
	
	
	
	
	
	@AfterClass
	public void clearPomObject() {
		homePage = null;
		logInPage = null;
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
