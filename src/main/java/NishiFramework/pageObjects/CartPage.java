package NishiFramework.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import NishiFramework.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//div[@class='cartSection']/h3")
	List<WebElement> cartProductList;

	@FindBy(xpath = "//button[text()='Checkout']")
	WebElement btnCheckout;


	public boolean verifyproducts(String productName) {

		Boolean isAdded = cartProductList.stream()
				.anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
		return isAdded;
	}
	
	public  CheckOutPage clickCheckOut() {
		btnCheckout.click();
		CheckOutPage checkPage = new CheckOutPage(driver);
		return checkPage;
	}

}
