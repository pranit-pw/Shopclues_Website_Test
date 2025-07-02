package Test_Classes;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.asserts.SoftAssert;
import org.openqa.selenium.WebDriver;
import java.util.concurrent.TimeUnit;

import Browser_Setup.Base;
import Pages.Cart;
import Pages.HomePage;
import Pages.LogInPage;
import Utils.Utility;

public class VerifyAddToCartFunction extends Base {
	
	WebDriver driver;
	LogInPage logInPage;
	HomePage homePage;
	Cart cart;
	Utility utility;
	SoftAssert soft;
	
	
	@SuppressWarnings("deprecation")
	@Parameters ("browser")
	@BeforeTest
	public void openBrowser(String browserName) {
		System.out.println("verifyAddToCartFunction.BeforeTest");
		if(browserName.equals("Chrome"))
		{
			driver = openChromeBrowser();
		}
		
		if(browserName.equals("Edge"))
		{
			driver = openEdgeBrowser();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(25, TimeUnit.SECONDS);
	}
	
	
	
	@BeforeClass
	public void createPomObject() {
		System.out.println("verifyAddToCartFunction.BeforeClass");
		logInPage = new LogInPage(driver);
		homePage = new HomePage(driver);
		cart = new Cart(driver);
		soft = new SoftAssert();
	}
	
	
	@BeforeMethod
	public void launchWebApplication() throws Exception  {
		System.out.println("verifyAddToCartFunction.BeforeMethod");
		driver.get("https://www.amazon.in/");
		Thread.sleep(10000);
	}
	
	
	
	@Test (priority = 1)
	public void verifyLogInFunction() throws Exception {
		System.out.println("verifyAddToCartFunction.Test01");
		logInPage.clickOnSignInButton();
		String actualText = logInPage.getTextEmailOrMobilePhoneNumber();
		System.out.println(actualText);
		String expectedText = Utility.getDataFromExcelFile("LogInPageTestData", 1, 0);
		System.out.println(expectedText);
		
		logInPage.enterEmailOrMobilePhoneNumber(Utility.getDataFromExcelFile("LogInCredential", 1, 0));
		logInPage.clickOnCountinueButton();
		String actualUser = logInPage.getTextUser();
		System.out.println(actualUser);
		String expectedUser = Utility.getDataFromExcelFile("LogInCredential", 1, 0);
		System.out.println(expectedUser);
		
		logInPage.enterPassword(Utility.getDataFromExcelFile("LogInCredential", 1, 1));
		String actualText1 = logInPage.getTextPassword();
		System.out.println(actualText1);
		String expectedText1 = Utility.getDataFromExcelFile("LogInPageTestData", 2, 0);
		System.out.println(expectedText1);
		logInPage.clickOnSignInSubmitButton();
		
		AssertJUnit.assertEquals(actualText, expectedText);
		AssertJUnit.assertEquals(actualUser, expectedUser);
		AssertJUnit.assertEquals(actualText1, expectedText1);
		
		soft.assertAll();
	}
	
	
	
	@Test  (priority = 2)
	public void verifyAddToCartFunction() throws Exception {
		System.out.println("verifyAddToCartFunction.Test02");
		homePage.sendSerachKeywords(Utility.getDataFromExcelFile("ProductTestData", 1, 0));
		homePage.clickOnSearchButoon();
		homePage.scrollWindow("window.scrollBy(0, 400)");
		String actualResult = homePage.getTextFromFirstSearchResult();
		System.out.println(actualResult);
		String expectedResult = Utility.getDataFromExcelFile("ProductTestData", 1, 1);
		System.out.println(expectedResult);
		
		homePage.clickOnFirstSerachResult();
		Thread.sleep(1000);
		homePage.switchToTabs(1);
		String actualProductPrize = homePage.getProductPrize();
		System.out.println(actualProductPrize);
		String expectedProductPrize = Utility.getDataFromExcelFile("ProductTestData", 1, 3);
		System.out.println(expectedProductPrize);
		
		homePage.scrollWindow("window.scrollBy(0, 550)");
		Thread.sleep(3000);
		homePage.clickOnAddToCartButton();
		try
		{
			homePage.clickOnClosedCartPopUP();
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		homePage.scrollWindow("window.scrollBy(0, -50)");
		Thread.sleep(1000);
		homePage.clickOnCartButoon();
		
		String actualProductNameInCart = cart.getTextFromFirstProductOnCart();
		System.out.println(actualProductNameInCart);
		String expectedProductNameInCart = Utility.getDataFromExcelFile("ProductTestData", 1, 2);
		System.out.println(expectedProductNameInCart);
		
		String actualProductPrizeInCart = cart.getFirstProductPrize();
		System.out.println(actualProductPrizeInCart);
		String expectedProductPrizeInCart = Utility.getDataFromExcelFile("ProductTestData", 1, 4);
		System.out.println(expectedProductPrizeInCart);
		
		String actualProductQuantityInCart = cart.getProductQuantityOnCart();
		System.out.println(actualProductQuantityInCart);
		String expectedProductQuantityInCart = Utility.getDataFromExcelFile("ProductTestData", 1, 5);
		System.out.println(expectedProductQuantityInCart);
		cart.clickOnDeleteButton();
		driver.close();
		homePage.switchToTabs(0);
		
		AssertJUnit.assertEquals(actualResult, expectedResult);
		AssertJUnit.assertEquals(actualProductPrize, expectedProductPrize);
		AssertJUnit.assertEquals(actualProductNameInCart, expectedProductNameInCart);
		AssertJUnit.assertEquals(actualProductPrizeInCart, expectedProductPrizeInCart);
		AssertJUnit.assertEquals(actualProductQuantityInCart, expectedProductQuantityInCart);
		
		soft.assertAll();
		
	}
	
	
	
	
	@Test  (priority = 3)
	public void verifyAddToCartFunction2() throws Exception {
		System.out.println("verifyAddToCartFunction2.Test03");
		homePage.sendSerachKeywords(Utility.getDataFromExcelFile("ProductTestData", 2, 0));
		homePage.clickOnSearchButoon();
		homePage.scrollWindow("window.scrollBy(0 ,350)");
		
		String actualSearchResult = homePage.getTextFromFirstSearchResult();
		System.out.println(actualSearchResult);
		String expectedSearchResult = Utility.getDataFromExcelFile("ProductTestData", 2, 1);
		System.out.println(expectedSearchResult);
		
		String actualProductPrize = homePage.getProductPrize();
		System.out.println(actualProductPrize);
		String expectedProductPrize = Utility.getDataFromExcelFile("ProductTestData", 2, 3);
		System.out.println(expectedProductPrize);
		homePage.clickOnFirstSerachResult();
		Thread.sleep(1000);
		homePage.switchToTabs(1);
				
		homePage.scrollWindow("window.scrollBy(0 , 400)");
		Thread.sleep(2000);
		homePage.clickOnAddToCartButton();
		try
		{
			homePage.clickOnClosedCartPopUP();
		}
		catch(Exception e)
		{
			System.out.println("e");
		}		
		Thread.sleep(1000);
		homePage.scrollWindow("window.scrollBy(0 , -50)");
		homePage.clickOnCartButoon();
		
		String actualProductNameInCart = cart.getTextFromFirstProductOnCart();
		System.out.println(actualProductNameInCart);
		String expectedProductNameInCart = Utility.getDataFromExcelFile("ProductTestData", 2, 2);
		System.out.println(expectedProductNameInCart);
		
		String actualProductPrizeInCart = cart.getFirstProductPrize();
		System.out.println(actualProductPrizeInCart);
		String expectedProductPrizeInCart = Utility.getDataFromExcelFile("ProductTestData", 2, 4);
		System.out.println(expectedProductPrizeInCart);
		
		String actualProductQuantityInCart = cart.getProductQuantityOnCart();
		System.out.println(actualProductQuantityInCart);
		String expectedProductQuantityInCart = Utility.getDataFromExcelFile("ProductTestData", 2, 5);
		System.out.println(expectedProductQuantityInCart);
		
		soft.assertEquals(actualSearchResult, expectedSearchResult);
		soft.assertEquals(actualProductPrize, expectedProductPrize);
		soft.assertEquals(actualProductNameInCart, expectedProductNameInCart);
		soft.assertEquals(actualProductPrizeInCart, expectedProductPrizeInCart);
		soft.assertEquals(actualProductQuantityInCart, expectedProductQuantityInCart);
		
		soft.assertAll();
		driver.close();
		homePage.switchToTabs(0);
		
	}
	
	
	
	@AfterClass
	public void closeTheBrowser() {
		System.out.println("verifyAddToCartFunction.AfterClass");
		logInPage = null;
		homePage = null;
		cart = null;
		soft = null;
		utility = null;
	}
	
	
	@AfterTest
	public void signOutFromApplication() {
		System.out.println("verifyAddToCartFunction.AfterTest");
		driver.quit();
		driver = null;
		System.gc();
	}


}
