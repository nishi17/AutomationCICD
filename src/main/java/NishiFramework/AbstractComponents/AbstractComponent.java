package NishiFramework.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import NishiFramework.pageObjects.CartPage;
import NishiFramework.pageObjects.MyOrderPage;

public class AbstractComponent {
	WebDriver driver;

	public AbstractComponent(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[@routerlink='/dashboard/cart']")
	WebElement btnMyCart;

	@FindBy(xpath = "//button[@routerlink='/dashboard/myorders']")
	WebElement btnMyOrder;

	public void waitForElementToAppear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));

	}

	public void waitForElementToVisible(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(element));

	}

	public CartPage clickOnCart() {
		btnMyCart.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}

	public MyOrderPage clickOnMyOrder() {
		btnMyOrder.click();
		MyOrderPage myOrderpage = new MyOrderPage(driver);
		return myOrderpage;
	}

}
