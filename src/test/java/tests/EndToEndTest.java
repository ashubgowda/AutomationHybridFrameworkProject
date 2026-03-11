package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.*;

public class EndToEndTest extends BaseTest {

	@Test
	public void submitOrderTest() {

		String productName = "ZARA COAT 3";

		LoginPage login = new LoginPage(driver);
		login.login("ashubgowda06@gmail.com", "Root@1234#");

		ProductCatalogPage catalog = new ProductCatalogPage(driver);
		catalog.addProductToCart(productName);
		catalog.goToCart();

		CartPage cart = new CartPage(driver);
		boolean match = cart.isProductPresent(productName);
		Assert.assertTrue(match, "Product not found in cart");

		cart.checkout();

		CheckoutPage checkout = new CheckoutPage(driver);
		checkout.selectCountry("India");

		String msg = checkout.placeOrder();
		Assert.assertEquals(msg, "THANKYOU FOR THE ORDER.");
	}
}