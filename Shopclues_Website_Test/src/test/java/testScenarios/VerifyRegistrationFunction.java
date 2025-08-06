package testScenarios;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import browsersSetup.Base;
import utils.Utility;
import websitePages.HomePage;
import websitePages.LogInPage;
import websitePages.RegistrationPage;

public class VerifyRegistrationFunction extends Base {
	
	WebDriver driver;
	HomePage homePage;
	LogInPage logInPage;
	RegistrationPage registrationPage;
	String testId;
	SoftAssert soft;
	
	
	@Parameters ("browser")
	@BeforeTest
	public void openWebBeowser(String browserName) {
		System.out.println("VerifyRegistrationFunction.@BeforeTest");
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
		System.out.println("VerifyRegistrationFunction.@BeforeClass");
		homePage = new HomePage(driver);
		logInPage = new LogInPage(driver);
		registrationPage = new RegistrationPage(driver);
		soft = new SoftAssert();
	}
	
	
	
	
	
	@BeforeMethod
	public void launchWebApplication() {
		System.out.println("VerifyRegistrationFunction.@BeforeMethod");
		driver.get("https://www.shopclues.com/");
	}
	
	
	
	
	
	@Test(priority = 1)
	public void verifySuccessfulUserRegistrationWithValidDetails() throws Exception{
		testId = "TC_Reg_001";
		System.out.println("VerifyRegistrationFunction.verifySuccessfulUserRegistrationWithValidDetails");
		try
		{
			homePage.clickOnpopUpDontAllowButton();
		}
		catch(Exception e)
		{
			System.out.println("Pop Up Not Appear" + e);
		}
		homePage.goAndClickOnSingInButton();
		logInPage.clickOnRegisterTab();
		registrationPage.enterValidEmail();
		registrationPage.enterValidMobileNumber();
		registrationPage.clickOnRegisterWithPasswordCheckbox();
		registrationPage.enterValidPassword();
		logInPage.clickOnLogInRegisterPageCloseButton();
		
	}
	
	
	
	
	
	@Test(priority = 2)
	public void verifyUserCannotRegisterWithAnAlreadyUsedEmailAddress() throws Exception {
		testId = "TC_Reg_002";
		System.out.println("VerifyRegistrationFunction.verifyUserCannotRegisterWithAnAlreadyUsedEmailAddress");
		homePage.goAndClickOnSingInButton();
		logInPage.clickOnRegisterTab();
		registrationPage.enaterAlredyRegisterEmail();
		registrationPage.enterValidMobileNumber();
		registrationPage.clickOnRegisterButton();
		
		String actualErrorMessage = registrationPage.getErrorMessageOfAlreadyRegisterEmail();
		System.out.println(actualErrorMessage);
		String expectedErrorMessage = Utility.getDataFromExcelSheet("RegistrationFunction", 14, 6);
		System.out.println(expectedErrorMessage);
		
		soft.assertEquals(actualErrorMessage, expectedErrorMessage);
		soft.assertAll();
		
	}
	
	
	
	
	
	@Test(priority = 3)
	public void verifyErrorMessagesForIncompleteOrInvalidRegistrationDetails() throws Exception {
		testId = "TC_Reg_003";
		System.out.println("VerifyRegistrationFunction.verifyErrorMessagesForIncompleteOrInvalidRegistrationDetails");
		homePage.goAndClickOnSingInButton();
		logInPage.clickOnRegisterTab();
		registrationPage.enterInvalidEmail();
		registrationPage.enterInvalidMobileNumber();
		registrationPage.clickOnRegisterButton();
		
		String actualInvalidUserErrorMessage = registrationPage.getErrorMessageOfInvalidUser();
		System.out.println(actualInvalidUserErrorMessage);
		String expectedInvalidUserErrorMessage = Utility.getDataFromExcelSheet("RegistrationFunction", 17, 6);
		System.out.println(expectedInvalidUserErrorMessage);
		
		String actualInvalidMobileErrorMessage = registrationPage.getErrorMessageOfInvalidMobileNumber();
		System.out.println(actualInvalidMobileErrorMessage);
		String expectedInvalidMobileErrorMessage = Utility.getDataFromExcelSheet("RegistrationFunction", 20, 6);
		System.out.println(expectedInvalidMobileErrorMessage);
		
		registrationPage.clickOnRegisterWithPasswordCheckbox();
		registrationPage.enterInalidPassword();
		registrationPage.clickOnRegisterButton();
		
		String actualInvalidPasswordErrorMessage = registrationPage.getErrorMessageOfInvalidPassword();
		System.out.println(actualInvalidPasswordErrorMessage);
		String expectedInvalidPasswordErrorMessage = Utility.getDataFromExcelSheet("RegistrationFunction", 23, 6);
		System.out.println(expectedInvalidPasswordErrorMessage);
		
		soft.assertEquals(actualInvalidUserErrorMessage, expectedInvalidUserErrorMessage);
		soft.assertEquals(actualInvalidMobileErrorMessage, expectedInvalidMobileErrorMessage);
		soft.assertEquals(actualInvalidPasswordErrorMessage, expectedInvalidPasswordErrorMessage);
		
		soft.assertAll();
	}

	
	
	
	
	@AfterClass
	public void clearPomObject() {
		logInPage = null;
		homePage = null;
		registrationPage = null;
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
