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
import websitePages.Cart;
import websitePages.HomePage;
import websitePages.ProductPage;

public class VerifyCartFunction extends Base {
	
	WebDriver driver;
	HomePage homePage;
	ProductPage productPage;
	Cart cart;
	Utility utility;
	SoftAssert soft;
	String testId;
	
	
	
	@Parameters ("browser")
	@BeforeTest
	public void openWebBrowser(String browserName) {
		System.out.println("VerifyCartFunction.@BeforeTest");
		if(browserName.equals("Chrome"))
		{
			driver = openChromeBrowser();
		}
		if(browserName.equals("Edge"))
		{
			driver = openEdgeBrowser();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));		
	}
	
	
	
	
	@BeforeClass
	public void creatPomObjects() {
		System.out.println("VerifyCartFunction.@BeforeClass");
		homePage = new HomePage(driver);
		productPage = new ProductPage(driver);
		cart = new Cart(driver);
		utility = new Utility();
		soft = new SoftAssert();
	}
	
	
	
	
	@BeforeMethod
	public void launchWebApplication() {
		System.out.println("VerifyCartFunction.@BeforeMethod");
		driver.get("https://www.shopclues.com/");
	}
	

	
	
	@Test(priority = 1)
	public void verifyProductCanBeAddedToTheCart() throws Exception {
		testId = "TC_Crt_001";
		System.out.println("VerifyCartFunction.verifyProductCanBeAddedToTheCart");
		try
		{
			homePage.clickOnpopUpDontAllowButton();
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		homePage.enterSearchKeywordInSearchBox(Utility.getDataFromExcelSheet("CartFunction", 5, 5));
		homePage.clickOnSearchButton();
		homePage.clickOnFirstSearchResult();
		homePage.switchToTab(1);
		
		String actualProductName = productPage.getProductName();
		System.out.println(actualProductName);
		productPage.clickOnAddToCartButton();
		homePage.clickOnCartButton();
		Thread.sleep(300);
		String expectedProductName = cart.getFirstProductName();
		System.out.println(expectedProductName);
		cart.clickOnFirstProductRemoveButton();
		cart.clickOnRemoveMoveToListPopUpRemoveButtonButton();
		driver.close();
		homePage.switchToTab(0);
		
		soft.assertEquals(actualProductName, expectedProductName);
		soft.assertAll();	
		
	}
	
	
	
	
	@Test(priority = 2)
	public void verifyTheCartUpdatesCorrectlyWhenSameProductIsAddedMultipleTimes() throws Exception {
		testId = "TC_Crt_002";
		System.out.println("VerifyCartFunction.verifyTheCartUpdatesCorrectlyWhenSameProductIsAddedMultipleTimes");
		homePage.enterSearchKeywordInSearchBox(Utility.getDataFromExcelSheet("CartFunction", 12, 5));
		homePage.clickOnSearchButton();
		homePage.clickOnFirstSearchResult();
		homePage.switchToTab(1);
		
		String productName = productPage.getProductName();
		System.out.println(productName);
		
		productPage.clickOnAddToCartButton();
		Thread.sleep(300);
		driver.close();
		homePage.switchToTab(0);
		homePage.clickOnFirstSearchResult();
		homePage.switchToTab(1);
		
		String productName1 = productPage.getProductName();
		System.out.println(productName1);
		
		productPage.clickOnAddToCartButton();
		Thread.sleep(300);
		homePage.clickOnCartButton();
		
		String actualCartItemQuantity = cart.getCartItemQuantity();
		System.out.println(actualCartItemQuantity);
		String expectedCartItenQuantity = Utility.getDataFromExcelSheet("CartFunction", 16, 6);
		System.out.println(expectedCartItenQuantity);
		
		String actualProductQuantity = cart.getFirstProductQuantity();
		System.out.println(actualProductQuantity);
		String expectedProductQuantity = Utility.getDataFromExcelSheet("CartFunction", 17, 6);
		System.out.println(expectedProductQuantity);
		
		cart.clickOnFirstProductRemoveButton();
		cart.clickOnRemoveMoveToListPopUpRemoveButtonButton();
		
		Thread.sleep(200);
		driver.close();
		homePage.switchToTab(0);
		
		soft.assertEquals(productName, productName1);
		soft.assertEquals(actualCartItemQuantity, expectedCartItenQuantity);
		soft.assertEquals(actualProductQuantity, expectedProductQuantity);
		
		soft.assertAll();
		
	}
	
	
	
	
	@Test(priority = 3)
	public void verifyTheUserCanUpdateTheProductQuantityInTheCart() throws Exception {
		testId = "TC_Crt_003";
		System.out.println("VerifyCartFunction.verifyTheUserCanUpdateTheProductQuantityInTheCart");
		homePage.enterSearchKeywordInSearchBox(Utility.getDataFromExcelSheet("CartFunction", 21, 5));
		homePage.clickOnSearchButton();
		homePage.clickOnFirstSearchResult();
		homePage.switchToTab(1);
		productPage.clickOnAddToCartButton();
		Thread.sleep(400);
		homePage.clickOnCartButton();
		Thread.sleep(400);
		
		String actualQuantity = cart.getFirstProductQuantity();
		System.out.println(actualQuantity);
		String expectedQuantity = Utility.getDataFromExcelSheet("CartFunction", 23, 6);
		System.out.println(expectedQuantity);
		
		Thread.sleep(300);
		cart.clickOnFirstProductQuantityIncreaseButton();
		Thread.sleep(500);
		
		String actualQuantityAfterIncreased = cart.getFirstProductQuantity();
		System.out.println(actualQuantityAfterIncreased);
		String expectedQuantityAfterIncreased = Utility.getDataFromExcelSheet("CartFunction", 24, 6);
		System.out.println(expectedQuantityAfterIncreased);
		
		cart.clickOnFirstProductRemoveButton();
		cart.clickOnRemoveMoveToListPopUpRemoveButtonButton();
		
		Thread.sleep(300);
		driver.close();
		homePage.switchToTab(0);
		
		soft.assertEquals(actualQuantity, expectedQuantity);
		soft.assertEquals(actualQuantityAfterIncreased, expectedQuantityAfterIncreased);
		
		if(actualQuantityAfterIncreased == "2")
		{
			soft.assertFalse(false);
			if(actualQuantity != "1")
			{
				soft.assertFalse(true);
			}
		}
		
		soft.assertAll();
	}
	
	
	
	
	@Test(priority = 4)
	public void verifyTheUserCanRemoveProductFromTheCart() throws Exception {
		testId = "TC_Crt_004";
		System.out.println("VerifyCartFunction.verifyTheUserCanRemoveProductFromTheCart");
		homePage.enterSearchKeywordInSearchBox(Utility.getDataFromExcelSheet("CartFunction", 29, 5));
		homePage.clickOnSearchButton();
		homePage.clickOnFirstSearchResult();
		homePage.switchToTab(1);
		Thread.sleep(300);
		
		productPage.clickOnAddToCartButton();
		Thread.sleep(300);
		homePage.clickOnCartButton();
		
		cart.clickOnFirstProductRemoveButton();
		cart.clickOnRemoveMoveToListPopUpRemoveButtonButton();
		
		String actualMessage = cart.getEmptyCartMessage();
		System.out.println(actualMessage);
		String expectedMessage = Utility.getDataFromExcelSheet("CartFunction", 31, 6);
		System.out.println(expectedMessage);
		
		Thread.sleep(300);
		driver.close();
		homePage.switchToTab(0);
		
		soft.assertEquals(actualMessage, expectedMessage);
		
		soft.assertAll();
	}
	
	
	
	
	@Test(priority = 5)
	public void verifyCartDisplaysTheCorrectTotalPrice() throws Exception {
		testId = "TC_Crt_005";
		System.out.println("VerifyCartFunction.verifyCartDisplaysTheCorrectTotalPrice");
		homePage.enterSearchKeywordInSearchBox(Utility.getDataFromExcelSheet("CartFunction", 36, 5));
		homePage.clickOnSearchButton();
		homePage.clickOnFirstSearchResult();
		homePage.switchToTab(1);
		Thread.sleep(400);
		productPage.clickOnAddToCartButton();
		
		driver.close();
		Thread.sleep(300);
		homePage.switchToTab(0);
		homePage.clearSearchBox();
		homePage.enterSearchKeywordInSearchBox(Utility.getDataFromExcelSheet("CartFunction", 39, 5));
		homePage.clickOnSearchButton();
		Thread.sleep(300);
		homePage.clickOnFirstSearchResult();
		homePage.switchToTab(1);
		Thread.sleep(400);
		productPage.clickOnAddToCartButton();
		Thread.sleep(900);
		homePage.clickOnCartButton();
		String firstProductPrize = cart.getFirstProductTotalQuantityPrice()
				                       .replace("₹", "").replace(",", "");
		System.out.println(firstProductPrize);
//		String prize = firstProductPrize = firstProductPrize.replace("₹", "").replace(",", "");
		Double numericPrize = Double.valueOf(firstProductPrize);
		
		String secoundProductPrize = cart.getSecoundProductTotalQuantityPrice()
		                                 .replace("₹", "").replace(",", "");
		System.out.println(secoundProductPrize);
		Double numericPrize1 = Double.valueOf(secoundProductPrize);
		
		String cartGrandTotal = cart.getCartGrandTotalPrice()
				                    .replace("₹", "").replace(",", "");
		System.out.println(cartGrandTotal);
		Double expectedGrandTotal = Double.valueOf(cartGrandTotal);
		
		Double actualGrandTotal = numericPrize + numericPrize1;
		cart.clickOnSecoundProductRemoveButton();
		cart.clickOnRemoveMoveToListPopUpRemoveButtonButton();
		Thread.sleep(500);
		cart.clickOnFirstProductRemoveButton();
		cart.clickOnRemoveMoveToListPopUpRemoveButtonButton();
		
		soft.assertEquals(actualGrandTotal, expectedGrandTotal);
		soft.assertAll();		
	}
	
	
	
	
	@AfterClass
	public void clearPomObject() {
		homePage = null;
		productPage = null;
		cart = null;
		utility = null;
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
