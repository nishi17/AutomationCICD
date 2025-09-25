package NishiFramework.tests;

import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import NishiFramework.pageObjects.CartPage;
import NishiFramework.pageObjects.ProductCatalogue;
import NishiFramework.testComponent.BaseTest;
import NishiFramework.testComponent.Retry;

public class ErrorValidationTest extends BaseTest{
	
	@Test(groups = {"ErrorHandling"})
	public void loginError() {
	
	login.loginActions("test175@gmail.com", "Test@1238");
	AssertJUnit.assertEquals("Incorrect email or password.", login.getErrorMessage().trim());
	
	
	}
	
	@Test(retryAnalyzer = Retry.class)
	public void productVerifyError() {
	
		ProductCatalogue productCat = login.loginActions("test175@gmail.com", "Test@123");

		String productName = "ADIDAS ORIGINAL";

		productCat.addProductToCart(productName);
		CartPage cartPage = productCat.clickOnCart();

		Boolean match = cartPage.verifyproducts("DIDAS ORIGINAL");
		Assert.assertFalse(match);
	
	
	}

}
