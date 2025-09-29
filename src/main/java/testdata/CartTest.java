//package testdata;
//
//import org.testng.Assert;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Test;
//import initialization.DriverManager;
//import pages.LoginPage;
//import pages.ProductsPage;
//import pages.CartPage;
//import utilities.LoggerUtil;
//
//public class CartTest {
//	private LoginPage loginPage;
//	private ProductsPage productsPage;
//	private CartPage cartPage;
//
//	@BeforeMethod
//	public void setUp() {
//		LoggerUtil.info("Starting Cart Test...");
//		DriverManager.getDriver().manage().window().maximize();
//		DriverManager.getDriver().manage().deleteAllCookies();
//
//		loginPage = new LoginPage();
//		productsPage = new ProductsPage();
//		cartPage = new CartPage();
//
//		loginPage.navigateToLoginPage();
//		loginPage.login("valid.username", "valid.password");
//	}
//
//	@AfterMethod
//	public void tearDown() {
//		DriverManager.quitDriver();
//		LoggerUtil.info("Cart Test Finished.");
//	}
//
//	private void addItemAndOpenCart() {
//		productsPage.addFirstProductToCart();
//		cartPage.clickCartIcon();
//	}
//
//	@Test(priority = 1, description = "Verify clicking cart icon opens the cart")
//	public void testClickCartIcon() {
//		addItemAndOpenCart();
//		Assert.assertTrue(cartPage.getCartItemCount() > 0, "Cart should contain at least one item after adding.");
//	}
//
//	@Test(priority = 2, description = "Verify cart item count increases after adding products")
//	public void testCartItemCount() {
//		addItemAndOpenCart();
//		Assert.assertEquals(cartPage.getCartItemCount(), 1, "Expected cart to have 1 item.");
//	}
//
//	@Test(priority = 3, description = "Verify checkout button works")
//	public void testCheckoutButton() {
//		addItemAndOpenCart();
//		cartPage.clickCheckout();
//		String currentUrl = DriverManager.getDriver().getCurrentUrl();
//		Assert.assertTrue(currentUrl.contains("checkout"), "Expected to land on checkout page.");
//	}
//
//	@Test(priority = 4, description = "Verify continue shopping button works")
//	public void testContinueShoppingButton() {
//		addItemAndOpenCart();
//		cartPage.clickContinueShopping();
//		String currentUrl = DriverManager.getDriver().getCurrentUrl();
//		Assert.assertTrue(currentUrl.contains("inventory"), "Expected to return to Products page.");
//	}
//}

package testdata;

import org.testng.Assert;
import org.testng.annotations.Test;

import initialization.DriverManager;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CartTest extends BaseTest {

	private LoginPage loginPage;
	private ProductsPage productsPage;
	private CartPage cartPage;

	private void loginAndAddToCart() {
		loginPage = new LoginPage();
		productsPage = new ProductsPage();
		cartPage = new CartPage();

		loginPage.navigateToLoginPage();
		loginPage.login("valid.username", "valid.password");

		test.log(com.aventstack.extentreports.Status.INFO, "Logged in successfully.");

		productsPage.addFirstProductToCart();
		test.log(com.aventstack.extentreports.Status.INFO, "Added first product to cart.");

		cartPage.clickCartIcon();
		test.log(com.aventstack.extentreports.Status.INFO, "Opened cart.");
	}

	@Test(priority = 1, description = "Verify clicking cart icon opens the cart")
	public void testClickCartIcon() {
		loginAndAddToCart();
		Assert.assertTrue(cartPage.getCartItemCount() > 0, "Cart should contain at least one item after adding.");
	}

	@Test(priority = 2, description = "Verify cart item count increases after adding products")
	public void testCartItemCount() {
		loginAndAddToCart();
		Assert.assertEquals(cartPage.getCartItemCount(), 1, "Expected cart to have 1 item.");
	}

	@Test(priority = 3, description = "Verify checkout button works")
	public void testCheckoutButton() {
		loginAndAddToCart();
		cartPage.clickCheckout();

		String currentUrl = DriverManager.getDriver().getCurrentUrl();
		test.log(com.aventstack.extentreports.Status.INFO, "Checkout URL: " + currentUrl);

		Assert.assertTrue(currentUrl.contains("checkout"), "Expected to land on checkout page.");
	}

	@Test(priority = 4, description = "Verify continue shopping button works")
	public void testContinueShoppingButton() {
		loginAndAddToCart();
		cartPage.clickContinueShopping();

		String currentUrl = DriverManager.getDriver().getCurrentUrl();
		test.log(com.aventstack.extentreports.Status.INFO, "Returned to: " + currentUrl);

		Assert.assertTrue(currentUrl.contains("inventory"), "Expected to return to Products page.");
	}
}
