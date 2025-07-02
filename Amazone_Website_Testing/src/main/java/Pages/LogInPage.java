package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogInPage {
	
	@FindBy (xpath = "//a[@id=\"nav-link-accountList\"]")
	private WebElement signinbutton;
	
	@FindBy (xpath = "//label[@class=\"a-form-label\"]")
	private WebElement emailOrMobilePhoneNumberText;

	@FindBy (xpath = "//input[@id=\"ap_email\"]")
	private WebElement emailOrMobilePhoneNumber;

	@FindBy (xpath = "//input[@id=\"continue\"]")
	private WebElement countinueButton;
	
	@FindBy (xpath = "//label[@class=\"a-form-label\"]")
	private WebElement passwordText;
	
	@FindBy (xpath = "//input[@id=\"ap_password\"]")
	private WebElement password;
	
	@FindBy (xpath = "//input[@id=\"signInSubmit\"]")
	private WebElement signInSubmitButton;
	
	@FindBy (xpath = "//span[@id=\"auth-email-claim\"]")
	private WebElement user;
	
	@FindBy (xpath = "//span[@class=\"a-button-text\"]")
	private WebElement signInText;
	
	@FindBy (xpath = "//a[@id=\"auth-fpp-link-bottom\"]")
	private WebElement forgotPasswordLink;
	
	@FindBy (xpath = "//a[@id=\"ap_change_login_claim\"]")
	private WebElement userChangeLink;

	@SuppressWarnings("unused")
	private WebDriver driver;
	
	
	//Variable Initialization
	public LogInPage (WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	
	
	//Variable Use
	public void clickOnSignInButton() {
		signinbutton.click();
	}
	
	public void clickOnCountinueButton() {
		countinueButton.click();
	}
	
	public void clickOnSignInSubmitButton() {
		signInSubmitButton.click();
	}
	
	public void clickOnForgotPasswordLink() {
		forgotPasswordLink.click();
	}
	
	public void clickOnChangeUserLink() {
		userChangeLink.click();
	}
	
	public void enterEmailOrMobilePhoneNumber(String email) {
		emailOrMobilePhoneNumber.sendKeys(email);
	}
	
	public void enterPassword(String pass) {
		password.sendKeys(pass);
	}
	
	public String getTextEmailOrMobilePhoneNumber() {
		String Text = emailOrMobilePhoneNumberText.getText();
		return Text;
	}
	
	public String getTextPassword() {
		String Text = passwordText.getText();
		return Text;
	}
	
	public String getTextUser() {
		String Text = user.getText();
		return Text;
	}


}
