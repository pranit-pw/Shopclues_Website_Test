package Pages;

import java.util.ArrayList;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	@FindBy (xpath = "//input[@id=\"twotabsearchtextbox\"]")
	private WebElement globalSerchBox;
	
	@FindBy (xpath = "(//div//h2)[2]//span")
	private WebElement firstSearchResult;
	
	@FindBy (xpath = "(//div//h2)[3]//span")
	private WebElement secounSearchResult;
	
	@FindBy (xpath = "(//div//h2)[4]//span")
	private WebElement thirdSearchResullt;
	
	@FindBy (xpath = "//input[@id=\"nav-search-submit-button\"]")
	private WebElement searchButton;
	
//	@FindBy (xpath = "((//div//a)[146]//span)[5]")
//	private WebElement priceOnHomePage;
	
	@FindBy (xpath = "(//span[@class=\"a-price-whole\"])[5]")
	private WebElement price;
	
	@FindBy (xpath = "(//span[@class=\"a-price-whole\"])[1]")
	WebElement ProductPrizeOnHomePage;
	
//	@FindBy (xpath = "//button[@id=\"a-autoid-1-announce\"]")
//	private WebElement addToCartButtonOnHomePage;
	
	@FindBy (xpath = "(//input[@id=\"add-to-cart-button\"])[2]")
	private WebElement addToCartButton;
	
	@FindBy (xpath = "//a[@id=\"attach-close_sideSheet-link\"]")
	private WebElement closeCartPopUp;
	
	@FindBy (xpath = "//div[@id=\"nav-cart-text-container\"]")
	private WebElement CartButton;
	
	@FindBy (xpath = "//a[@id=\"nav-link-accountList\"]")
	private WebElement accountAndList;
	
	@FindBy (xpath = "//a[@id=\"nav-item-signout\"]")
	private WebElement signOutButton;
	
	private WebDriver driver;
	private Actions action;
	@SuppressWarnings("rawtypes")
	private ArrayList arrayList;
	
	//Variable Initialization
	public HomePage (WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	    action = new Actions(driver);
	}
	
	
	//Variable Use
	public void clickOnSearchButoon() {
		searchButton.click();
	}
	
	public void clickOnFirstSerachResult() {
		firstSearchResult.click();
	}
	
	public void clickOnSecoundSerachResult() {
		secounSearchResult.click();
	}
	
	public void clickOnThirdSearchResult() {
		thirdSearchResullt.click();
	}
	
	public void clickOnAddToCartButton() {
		addToCartButton.click();
	}
	
	public void clickOnClosedCartPopUP() {
		closeCartPopUp.click();
	}
	
	public void clickOnCartButoon() {
		CartButton.click();
	}
	
	public void clickOnAccountAndListButoon() {
		accountAndList.click();
	}
	
	public void clickOnSignOutButoon() {
		signOutButton.click();
	}
	
	public void sendSerachKeywords(String keyword) {
		globalSerchBox.sendKeys(keyword);
	}
	
	public String getTextFromFirstSearchResult() {
		String Text = firstSearchResult.getText();
		return Text;
	}
	
	public String getTextFromSecoundSearchResult() {
		String Text = secounSearchResult.getText();
		return Text;
	}
	
	public String getTextFromThirdSearchResult() {
		String Text = thirdSearchResullt.getText();
		return Text;
	}
	
	public String getProductPrize() {
		String ProductPrize = price.getText();
		return ProductPrize;
	}
	
	public void goToAccountAndListOption() {
		action.moveToElement(accountAndList).perform();
	}
	
	public void switchToTabs(int index) {
		arrayList = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window((String) arrayList.get(index));
	}
	
	public void scrollDownToView() {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", addToCartButton);
	}
	
	public void scrollWindow(String pixels) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript(pixels);
	}


}
