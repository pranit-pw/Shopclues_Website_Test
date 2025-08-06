package websitePages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	
	// Variable Declaration
	
	@FindBy (xpath = "//button[@id=\"add_cart\"]")
	WebElement addToCartButton;
	
	@FindBy (xpath = "(//div//h1)")
	WebElement productName;
	
	@FindBy (xpath = "//span[@class=\"f_price\"]")
	WebElement productPrice;
	
	@FindBy (xpath = "(//span[@itemprop=\"name\"])[2]")
	WebElement productCategory;
	
	@FindBy (xpath = "//button[@id=\"buy\"]")
	WebElement buyNowButton;
	
	
	
	@SuppressWarnings("unused")
	private WebDriver driver;
	
	
	// Variable Initialization
	public ProductPage (WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	
	
	
	
	// Variable Use
	// Methods for click on Elements
	public void clickOnAddToCartButton() {
		addToCartButton.click();
	}
	
	public void clickOnBuyNowButton() {
		buyNowButton.click();
	}
	
	
	
	// Methods for get text from Element 
	public String getProductName() {
		String name = productName.getText();
		return name;
	}
	
	public String getProductPrice() {
		String price = productPrice.getText();
		return price;
	}
	
	public String getProductCategory() {
		String category = productCategory.getText();
		return category;
	}
	
	
}
