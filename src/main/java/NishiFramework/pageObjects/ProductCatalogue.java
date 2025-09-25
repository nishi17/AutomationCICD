package NishiFramework.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import NishiFramework.AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent{

	
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath ="//div[contains(@class,'mb-3')]")
	List<WebElement> productList;
	
	
	
	By productBy = By.xpath("//div[contains(@class,'mb-3')]");
	By btnAddToCart= By.xpath(".//div[@class='card-body']/button[2]");
	By toastMessage=By.id("toast-container");
	
	public List<WebElement> getProductList() {
		
		waitForElementToAppear(productBy);
		
		return productList;
	}
	
	public WebElement getProdyctByName(String productName) {
		
		WebElement prod = productList.stream()
				.filter(product -> product.findElement(By.xpath(".//b")).getText().equals(productName)).findFirst()
				.orElse(null);
		
		return prod;
	}
	
	public void addProductToCart(String productName) {
		
		getProdyctByName(productName).findElement(btnAddToCart).click();
		waitForElementToAppear(toastMessage);
		
	}
	
	
	
}
