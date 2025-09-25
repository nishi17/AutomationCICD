package NishiFramework.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import NishiFramework.AbstractComponents.AbstractComponent;

public class MyOrderPage extends AbstractComponent{
	WebDriver driver;

	public MyOrderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//tbody/tr/td[2]")
	List<WebElement> myOrderNameList;
	
	public Boolean verifyOrderDisplay(String productName) {
		
		Boolean isAdded = myOrderNameList.stream()
				.anyMatch(myProduct -> myProduct.getText().equalsIgnoreCase(productName));
		return isAdded;
		
	}
	

}
