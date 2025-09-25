package NishiFramework.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import NishiFramework.AbstractComponents.AbstractComponent;

public class LoginPage extends AbstractComponent {

	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement userPassword;
	
	@FindBy(id="login")
	WebElement btnLogin;
	
	@FindBy(id="toast-container")
	WebElement errorMessage;
	
	
	
	public ProductCatalogue loginActions(String email, String password) {
		
		userEmail.sendKeys(email);
		userPassword.sendKeys(password);
		btnLogin.click();
		
		ProductCatalogue productCat = new ProductCatalogue(driver);
		
		return productCat;
		
	}
	
	public String getErrorMessage() {
		waitForElementToVisible(errorMessage);
		return errorMessage.getText();
	}
	
	

	public void openWebsite() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	
}
