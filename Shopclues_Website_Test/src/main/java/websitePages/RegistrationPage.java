package websitePages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.Utility;

public class RegistrationPage {
	
	@SuppressWarnings("unused")
	private WebDriver driver;

	
	
		
	// Variable Declaration
	@FindBy (xpath = "//input[@name=\"email\"]")
	WebElement userField;
	
	@FindBy (xpath = "//input[@name=\"phone\"]")
	WebElement mobileNumberField;
	
	@FindBy (xpath = "//input[@id=\"register_with_password\"]")
	WebElement registerWithPasswordCheckbox;
	
	@FindBy (xpath = "//input[@name=\"password\"]")
	WebElement passwordField;
	
	@FindBy (xpath = "//a[@id=\"register_button\"]")
	WebElement registerButton;
	
	@FindBy (xpath = "//span[text() = 'Invalid email id.']")
	WebElement errorMessageOfInvalidUser;
	
	@FindBy (xpath = "//span[text() = 'Invalid mobile number.']")
	WebElement errorMessageOfInvalidMobileNumber;
	
	@FindBy (xpath = "//span[text() = 'Password must be 6 characters or more.']")
	WebElement errorMessageOfInvalidPassword;
	
	@FindBy (xpath = "//span[text() = 'Please enter your email id.']")
	WebElement errorMessageOfEmptyUser;
	
	@FindBy (xpath = "//span[text() = 'Please enter your mobile number.']")
	WebElement errorMessageOfEmptyMobileNumber;
	
	@FindBy (xpath = "//span[text() = 'Please enter your password.']")
	WebElement errorMessageOfEmptyPassword;
	
	@FindBy (xpath = "//span[text() = 'Account already exists with this email. Please login.']")
	WebElement errorMessageOfAlreadyRegisterEmail;
	
	@FindBy (xpath = "//span[text() = 'Account already exists with this mobile number. Please login.']")
	WebElement errorMessageOfAlreadyRegisterNumber;
	
	
	
	
	// Variable Declaration
	public RegistrationPage (WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	
	
	
	
	// Variable Use
	// Method For click on element
	public void clickOnRegisterWithPasswordCheckbox() {
		registerWithPasswordCheckbox.click();
	}
	
	public void clickOnRegisterButton() {
		registerButton.click();
	}
	
	
	
	
	// Methods For get text from Element
	public String getErrorMessageOfInvalidUser() {
		String errorMessage = errorMessageOfInvalidUser.getText();
		return errorMessage;
	}
	
	public String getErrorMessageOfInvalidMobileNumber() {
		String errorMessage = errorMessageOfInvalidMobileNumber.getText();
		return errorMessage;
	}
	
	public String getErrorMessageOfInvalidPassword() {
		String errorMessage = errorMessageOfInvalidPassword.getText();
		return errorMessage;
	}
	
	public String getErrorMessageOfEmptyUser() {
		String errorMessage = errorMessageOfEmptyUser.getText();
		return errorMessage;
	}
	
	public String getErrorMessageOfEmptyMobileNumber() {
		String errorMessage = errorMessageOfEmptyMobileNumber.getText();
		return errorMessage;
	}
	
	public String getErrorMessageOfEmptyPassword() {
		String errorMessage = errorMessageOfEmptyPassword.getText();
		return errorMessage;
	}
	
	public String getErrorMessageOfAlreadyRegisterEmail() {
		String errorMessage = errorMessageOfAlreadyRegisterEmail.getText();
		return errorMessage;
	}
	
	public String getErrorMessageOfAlreadyRegisterNumber() {
		String errorMessage = errorMessageOfAlreadyRegisterNumber.getText();
		return errorMessage;
	}
	
	
	
	
	// Methods for enter already register Email
	public void enaterAlredyRegisterEmail() throws Exception{
		userField.sendKeys(Utility.getDataFromExcelSheet("RegistrationFunction", 12, 5));
	}
	
	
	
	
	// Methods for enter valid Data in the fields
	public void enterValidEmail() throws Exception {
		userField.sendKeys(Utility.getDataFromExcelSheet("RegistrationFunction", 3, 5));
	}
	
	public void enterValidMobileNumber() throws Exception {
		mobileNumberField.sendKeys(Utility.getDataFromExcelSheet("RegistrationFunction", 6, 5));
	}
	
	public void enterValidPassword() throws Exception {
		passwordField.sendKeys(Utility.getDataFromExcelSheet("RegistrationFunction", 8, 5));
	}
	
	
	
	
	// Methods for enter Invalid Data in the fields
	public void enterInvalidEmail() throws Exception {
		userField.sendKeys(Utility.getDataFromExcelSheet("RegistrationFunction", 17, 5));
	}
	
	public void enterInvalidMobileNumber() throws Exception {
		mobileNumberField.sendKeys(Utility.getDataFromExcelSheet("RegistrationFunction", 19, 5));
	}
	
	public void enterInalidPassword() throws Exception {
		passwordField.sendKeys(Utility.getDataFromExcelSheet("RegistrationFunction", 21, 5));
	}
	
	
	
	
}
