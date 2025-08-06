package websitePages;

import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class HomePage {
	
	private WebDriver driver;
	private Actions action;
	private WebDriverWait wait;
	@SuppressWarnings("rawtypes")
	private ArrayList arrayList;
	
	
	
	
	// Variable Declaration
	@FindBy (xpath = "//li[@id=\"sign-in\"]")
	WebElement  signInButton;
	
	@FindBy (xpath = "//span[@class=\"user_icn\"]")
	WebElement loginRegisterButton;
	
	@FindBy (xpath = "//input[@id=\"autocomplete\"]")
	WebElement Serachbox;
	
	@FindBy (xpath = "//a[text() = \'Search\']")
	WebElement SearchButton;
	
	@FindBy (xpath = "(//div//h2)[1]")
	WebElement firstSearchResut;
	
	@FindBy (xpath = "(//div//h2)[1]")
	WebElement secoundSearchResut;
	
	@FindBy (xpath = "(//div//h2)[1]")
	WebElement thirdSearchResut;
	
	@FindBy (xpath = "//ul[@id=\"hcategory_tree\"]//a")
	WebElement ProductCategogy;
	
	@FindBy (xpath = "//span[text () = 'NO RESULT FOUND !']")
	WebElement invalidSearchError;
	
	@FindBy (xpath = "(//div//li//a)[11]")
	WebElement cartButton;
	
	@FindBy (xpath = "(//div//button)[1]")
	WebElement popUpDontAllowButton;
	
	@FindBy (xpath = "(//div//button)[2]")
	WebElement popUpAllowButton;
	
	
	
	
	
	// Variable Initialization
	public HomePage (WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	
	
	
	
	// Variable Use
	// Method For click on element
	public void clickOnSingInButton() {
		signInButton.click();
	}
	
	public void clickOnLogInRegisterButton() {
		loginRegisterButton.click();
	}
	
	public void clickOnSearchButton() {
		SearchButton.click();
	}
	
	public void clickOnFirstSearchResult() {
		firstSearchResut.click();
	}

	public void clickOnSecoundSearchResult() {
		secoundSearchResut.click();
	}
	
	public void clickOnThirdSearchResult() {
		thirdSearchResut.click();
	}
	
	public void clickOnCartButton() {
		cartButton.click();
	}
	
	public void clickOnpopUpDontAllowButton() {
		popUpDontAllowButton.click();
	}
	
	public void clickOnpopUpAllowButton() {
		popUpAllowButton.click();
	}
	
	
	
	
	// Method for enter data to the field
	public String enterSearchKeywordInSearchBox(String keyword) {
		Serachbox.sendKeys(keyword);
		return keyword;
	}
	
	
	
	
	// Methods for get text from Element 
	public String getProductCategory() {
		String category = ProductCategogy.getText();
		return category;
	}
	
	public String getInvalidSearchErrorMessage() {
		String errorMessage = invalidSearchError.getText();
		return errorMessage;
	}

	

	
	// Method for Move to Element
	public void goAndClickOnSingInButton() {
		action = new Actions(driver);
		action.moveToElement(signInButton).perform();
		action.moveToElement(loginRegisterButton).click().build().perform();
	}
	
	
	
	
	// Method for clear Search Box
	public void clearSearchBox() {
		Serachbox.clear();
	}
	
	
	
	
	// Method for wait for web Element
	public void waitTillSingButtonVisible() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(signInButton));

	}
	
	
	
	
	// Method for return WebElement
	public WebElement signInButtonElement() {
		WebElement element = signInButton;
		return element;
	}
	
	
	
	
	//Method for switch between tabs
	public void switchToTab(int index) {
		arrayList = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window((String) arrayList.get(index));
	}
}

