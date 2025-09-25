package NishiFramework.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import NishiFramework.AbstractComponents.AbstractComponent;

public class CheckOutPage extends AbstractComponent {
	
	WebDriver driver;

	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement selectCountry;
	
	@FindBy(xpath="//button[contains(@class,'ta-item')][2]")
	WebElement selectOurSearchedCountry;
	
	@FindBy(xpath="//a[contains(@class,'action__submit')]")
	WebElement btnSubmit;
	
	By countryDropdown = By.xpath("//section[contains(@class,'ta-results')]");
	
	
	public void selectCountry(String countryName) {
		
		Actions a = new Actions(driver);
		a.sendKeys(selectCountry, countryName).build().perform();
		
		waitForElementToAppear(countryDropdown);

		selectOurSearchedCountry.click();
		
	}
	
	public ConfirmationPage clickSubmit() {
		btnSubmit.click();
		ConfirmationPage cnfmPage = new ConfirmationPage(driver);
		
		return cnfmPage;
	}

}
