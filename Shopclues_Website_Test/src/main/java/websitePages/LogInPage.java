package websitePages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.Utility;

public class LogInPage {
	
	@SuppressWarnings("unused")
	private WebDriver driver;
	
	
	
	
	// Variable Declaration
	@FindBy (xpath = "//input[@id=\"main_user_login\"]")
	WebElement userField;
	
	@FindBy (xpath = "//label[text () = 'Enter your mobile number or email id']")
	WebElement userText;
	
	@FindBy (xpath = "//a[text() = 'Login via OTP']")
	WebElement loginViaOtpButton;
	
	@FindBy (xpath = "//a[@id=\"reg_tab\"]")
	WebElement registerTab;
	
	@FindBy (xpath = "//a[@id=\"a_close_id\"]")
	WebElement logInRegisterPageCloseButton;
	
	@FindBy (xpath = "//div[@class=\"error_text\"]")
	WebElement errorMessageOfInvalidUserOnLogInTab;
	
	@FindBy (xpath = "//div[@class=\"error_text\"]")
	WebElement errorMessageOfEmptyUserLogInTab;
	
	
	

	// Variable Initialization
	public LogInPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	
	
	
	
	// Variable Use
	// Methods for click Action
	public void clickOnLogInViaOTPButton() {
		loginViaOtpButton.click();
	}
	
	public void clickOnRegisterTab() {
		registerTab.click();
	}
	
	public void clickOnLogInRegisterPageCloseButton() {
		logInRegisterPageCloseButton.click();
	}
	
	
	
	
	// Methods for get Text from element
	public String getUserFieldText() {
		String Text = userText.getText();
		return Text;
	}
	
	public String getErrorMessageOfInvalidUser() {
		String errorMessage = errorMessageOfInvalidUserOnLogInTab.getText();
		return errorMessage;
	}
	
	public String getErrorMessageOfEmptyUser() {
		String errorMessage = errorMessageOfEmptyUserLogInTab.getText();
		return errorMessage;
	}
	
	
	
	
	// Methods for enter valid Data to filed
	public void enterValidEmail() throws Exception {
		userField.sendKeys(Utility.getDataFromExcelSheet("LoginFunction", 4, 5));
	}
		
	
	
	
	// Methods to enter invalid Data to filed
	public void enterInalidEmail() throws Exception {
		userField.sendKeys(Utility.getDataFromExcelSheet("LoginFunction", 10, 5));
	}
	
}
