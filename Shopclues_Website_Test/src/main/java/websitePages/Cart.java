package websitePages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart {
	
	
	// Variable Use
	@FindBy (xpath = "//div[@class=\"title-sec\"]")
	WebElement cartItemQuantity;
	
	@FindBy (xpath = "(//div//h5)//a")
	WebElement firstProductName;
	
	@FindBy (xpath = "(//span//input)[1]")
	WebElement firstProductQuantity;
	
	@FindBy (xpath = "(//a[text() = 'Remove'])[2]")
	WebElement firstProductRemoveButton;
	
	@FindBy (xpath = "(//a[text() = 'Remove'])[3]")
	WebElement secoundProductRemoveButton;
	
	@FindBy (xpath = "//a[@class=\"plus\"][1]")
	WebElement firstProductQuantityIncreaseButton;
	
	@FindBy (xpath = "//a[@class=\"plus\"][2]")
	WebElement secoundProductQuantityIncreaseButton;
	
	@FindBy (xpath = "(//div[@class=\"p_price\"][1]//span)[1]")
	WebElement firstProductTotalQuantityPrice;
	
	@FindBy (xpath = "(//div[@class=\"p_price\"][1]//span)[3]")
	WebElement secoundProductTotalQuantityPrice;
	
	@FindBy (xpath = "(//div[@id=\"gt-cart-price\"]//span)[1]")
	WebElement cartGrandTotalPrice;
	
	@FindBy (xpath = "//a[text() = 'Remove']")
	WebElement removeMoveToListPopUpRemoveButton;
	
	@FindBy (xpath = "//div[@class=\"empty_cart g_line_bottom\"]")
	WebElement emptyCartMessage;
	
	
	
	@SuppressWarnings("unused")
	private WebDriver driver;
	
	
	
	// Variable Initialization
	public Cart(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	
	
	
	
	// Variable Use
	// Methods for click on Element
	public void clickOnFirstProductRemoveButton() {
		firstProductRemoveButton.click();
	}
	
	public void clickOnSecoundProductRemoveButton() {
		secoundProductRemoveButton.click();
	}
	
	public void clickOnFirstProductQuantityIncreaseButton() {
		firstProductQuantityIncreaseButton.click();
	}
	
	public void clickOnSecoundProductQuantityIncreaseButton() {
		secoundProductQuantityIncreaseButton.click();
	}
	
	public void clickOnRemoveMoveToListPopUpRemoveButtonButton() {
		removeMoveToListPopUpRemoveButton.click();
	}
	
	
	
	//Methods for get Data from Element
	public String getCartItemQuantity() {
		String quantity = cartItemQuantity.getText();
		return quantity;
	}
	
	public String getFirstProductName() {
		String name = firstProductName.getText();
		return name;
	}
	
	@SuppressWarnings("deprecation")
	public String getFirstProductQuantity() {
		String quantity = firstProductQuantity.getAttribute("value");
		return quantity;
	}
	
	public String getFirstProductTotalQuantityPrice() {
		String price = firstProductTotalQuantityPrice.getText();
		return price;
	}
	
	public String getSecoundProductTotalQuantityPrice() {
		String price = secoundProductTotalQuantityPrice.getText();
		return price;
	}
	
    public String getCartGrandTotalPrice() {
    	String totalPrice = cartGrandTotalPrice.getText();
    	return totalPrice;
    }
    
    public String getEmptyCartMessage() {
    	String message = emptyCartMessage.getText();
    	return message;
    }

	
	

}
