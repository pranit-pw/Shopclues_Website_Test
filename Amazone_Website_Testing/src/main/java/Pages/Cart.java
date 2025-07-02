package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart {
	
	@FindBy (xpath = "(//div//h4//span)[3]")
	WebElement firstProductOnCart;
	
	@FindBy (xpath = "(//span)[189]")
	WebElement firstProductPrize;
	
	@FindBy (xpath = "//span[@data-a-selector=\"value\"]")
	WebElement quntity;
	
	@FindBy (xpath = "//span[@class=\"a-dropdown-prompt\"]")
	WebElement ProductQuantity;
	
	@FindBy (xpath = "//input[@data-feature-id=\"item-delete-button\"]")
	WebElement deleteButton;
	
	@SuppressWarnings("unused")
	private WebDriver driver;
	
	//Variable Initialization
	public Cart(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	
	
	//Variable Use
	public void clickOnDeleteButton() {
		deleteButton.click();
	}
	
	public String getTextFromFirstProductOnCart() {
		String Text = firstProductOnCart.getText();
		return Text;	
	}
	
	public String getProductQuantityOnCart() {
		String Text = ProductQuantity.getText();
		return Text;	
	}
	
	public String getFirstProductPrize() {
		String Text = firstProductPrize.getText();
		return Text;
	}
	
	public String getProductQuntity() {
		String Text = quntity.getText();
		return Text;
	}


}
