package NishiFramework.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import NishiFramework.pageObjects.CartPage;
import NishiFramework.pageObjects.CheckOutPage;
import NishiFramework.pageObjects.ConfirmationPage;
import NishiFramework.pageObjects.MyOrderPage;
import NishiFramework.pageObjects.ProductCatalogue;
import NishiFramework.testComponent.BaseTest;

public class SubmitOrdertest extends BaseTest {

	String productName;

	@Test(dataProvider = "getData", groups = "purchase")
	public void submitOrderTest(HashMap<String, String> input) throws InterruptedException, IOException {
		this.productName = "" + input.get("product");

		ProductCatalogue productCat = login.loginActions(input.get("email"), input.get("password"));

		productCat.addProductToCart(productName);
		CartPage cartPage = productCat.clickOnCart();

		Boolean match = cartPage.verifyproducts(productName);
		Assert.assertTrue(match);
		CheckOutPage checkPage = cartPage.clickCheckOut();

		checkPage.selectCountry("India");
		ConfirmationPage cnfmPage = checkPage.clickSubmit();

		String message = cnfmPage.getConfirmationMessage();
		AssertJUnit.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));

	}

	// verify order you placed display in orderPage
	@Test(dependsOnMethods = { "submitOrderTest" })
	public void OrderHisoryTest() {
		ProductCatalogue productCat = login.loginActions("test175@gmail.com", "Test@123");
		MyOrderPage myOrderPage = productCat.clickOnMyOrder();
		Assert.assertTrue(myOrderPage.verifyOrderDisplay(productName));

	}

	@DataProvider
	public Object[][] getData() throws IOException {
		String filePath = System.getProperty("user.dir")
				+ "//src//test//java//NishiFramework//data//PurchaseOrder.json";

		List<HashMap<String, String>> data = getJsonDataToMap(filePath);

		return new Object[][] { { data.get(0) }, { data.get(1) } };
	}

//	@DataProvider
//	public Object[][] getData(){
//		
//		return new Object[][] {{"test175@gmail.com","Test@123","ADIDAS ORIGINAL"},{"test175@gmail.com","Test@123","ZARA COAT 3"}};
//	}

//	@DataProvider
//	public Object[][] getData() {
//		HashMap<String, String> map = new HashMap<String, String>();
//		map.put("email", "test175@gmail.com");
//		map.put("password", "Test@123");
//		map.put("product", "ADIDAS ORIGINAL");
//
//		HashMap<String, String> map1 = new HashMap<String, String>();
//		map1.put("email", "test175@gmail.com");
//		map1.put("password", "Test@123");
//		map1.put("product", "ZARA COAT 3");
//
//		return new Object[][] { { map }, { map1 } };
//	}

}
