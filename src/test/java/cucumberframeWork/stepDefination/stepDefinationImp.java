package cucumberframeWork.stepDefination;

import java.io.IOException;

import org.testng.Assert;
import org.testng.AssertJUnit;

import NishiFramework.pageObjects.CartPage;
import NishiFramework.pageObjects.CheckOutPage;
import NishiFramework.pageObjects.ConfirmationPage;
import NishiFramework.pageObjects.LoginPage;
import NishiFramework.pageObjects.ProductCatalogue;
import NishiFramework.testComponent.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepDefinationImp extends BaseTest {

	public LoginPage loginPage;
	public ProductCatalogue productCat;
	public ConfirmationPage cnfmPage;

	@Given("I landed on Ecommerce website")
	public void i_landed_on_ecommerce_website() throws IOException {
		loginPage = launchApplication();
	}

	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_username_password(String userName, String Password) {
		productCat = login.loginActions(userName, Password);

	}

	@When("^I add product (.+) to cart$")
	public void add_Product_Cart(String productName) {
		productCat.addProductToCart(productName);
	}

	@When("^checkout (.+) and submit the order")
	public void checkout_and_submit_order(String productName) {
		CartPage cartPage = productCat.clickOnCart();

		Boolean match = cartPage.verifyproducts(productName);
		Assert.assertTrue(match);
		CheckOutPage checkPage = cartPage.clickCheckOut();

		checkPage.selectCountry("India");
		cnfmPage = checkPage.clickSubmit();

	}

	@Then("{string} message is displayed on confirmationPage")
	public void message_is_displayed_on_confirmation_page(String confirmMessage) {

		String message = cnfmPage.getConfirmationMessage();
		AssertJUnit.assertTrue(message.equalsIgnoreCase(confirmMessage));
		driver.close();
	}

	
	@Then("{string} message is displayed")
	public void message_is_displayed(String string) {

		AssertJUnit.assertEquals(string, login.getErrorMessage().trim());
		driver.close();

	}
}
