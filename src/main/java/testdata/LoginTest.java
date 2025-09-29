//package testdata;
//
//import org.testng.Assert;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Test;
//import initialization.DriverManager;
//import pages.LoginPage;
//import utilities.LoggerUtil;
//
//public class LoginTest {
//
//	private LoginPage loginPage;
//
//	@BeforeMethod
//	public void initialSetup() {
//		LoggerUtil.info("Setting up test...");
//		DriverManager.getDriver().manage().window().maximize();
//		DriverManager.getDriver().manage().deleteAllCookies();
//		loginPage = new LoginPage();
//	}
//
//	@AfterMethod
//	public void tearDown() {
//		DriverManager.quitDriver();
//		LoggerUtil.info("Finishing test.");
//	}
//
//	@Test(priority = 1, description = "Verify login with valid username and valid password")
//	public void testValidLogin() {
//		loginPage.navigateToLoginPage();
//		loginPage.login("valid.username", "valid.password");
//		String currentUrl = DriverManager.getDriver().getCurrentUrl();
//		Assert.assertTrue(currentUrl.contains("inventory"), "Expected to land on Products page after valid login.");
//	}
//
//	@Test(priority = 2, description = "Verify login with invalid username and invalid password")
//	public void testInvalidLogin() {
//		loginPage.navigateToLoginPage();
//		loginPage.login("invalid.username", "invalid.password");
//		String currentUrl = DriverManager.getDriver().getCurrentUrl();
//		Assert.assertTrue(currentUrl.contains("login"), "Expected to remain on login page with invalid credentials.");
//	}
//
//	@Test(priority = 3, description = "Verify login with valid username and invalid password")
//	public void testValidUserInvalidPassword() {
//		loginPage.navigateToLoginPage();
//		loginPage.login("valid.username", "invalid.password");
//		String currentUrl = DriverManager.getDriver().getCurrentUrl();
//		Assert.assertTrue(currentUrl.contains("login"), "Expected to remain on login page with wrong password.");
//	}
//
//	@Test(priority = 4, description = "Verify login with invalid username and valid password")
//	public void testInvalidUserValidPassword() {
//		loginPage.navigateToLoginPage();
//		loginPage.login("invalid.username", "valid.password");
//		String currentUrl = DriverManager.getDriver().getCurrentUrl();
//		Assert.assertTrue(currentUrl.contains("login"), "Expected to remain on login page with wrong username.");
//	}
//}
package testdata;

import org.testng.Assert;
import org.testng.annotations.Test;
import initialization.DriverManager;
import pages.LoginPage;

public class LoginTest extends BaseTest {

	private LoginPage loginPage;

	@Test(priority = 1, description = "Verify login with valid username and valid password")
	public void testValidLogin() {
		loginPage = new LoginPage();
		loginPage.navigateToLoginPage();
		loginPage.login("valid.username", "valid.password");

		String currentUrl = DriverManager.getDriver().getCurrentUrl();
		test.log(com.aventstack.extentreports.Status.INFO, "Current URL: " + currentUrl);

		Assert.assertTrue(currentUrl.contains("inventory"), "Expected to land on Products page.");
	}

	@Test(priority = 2, description = "Verify login with invalid username and invalid password")
	public void testInvalidLogin() {
		loginPage = new LoginPage();
		loginPage.navigateToLoginPage();
		loginPage.login("invalid.username", "invalid.password");

		String currentUrl = DriverManager.getDriver().getCurrentUrl();
		test.log(com.aventstack.extentreports.Status.INFO, "Current URL: " + currentUrl);

		Assert.assertTrue(currentUrl.contains("login"), "Expected to remain on login page with invalid credentials.");
	}

	@Test(priority = 3, description = "Verify login with valid username and invalid password")
	public void testValidUserInvalidPassword() {
		loginPage = new LoginPage();
		loginPage.navigateToLoginPage();
		loginPage.login("valid.username", "invalid.password");

		String currentUrl = DriverManager.getDriver().getCurrentUrl();
		test.log(com.aventstack.extentreports.Status.INFO, "Current URL: " + currentUrl);

		Assert.assertTrue(currentUrl.contains("login"), "Expected to remain on login page with wrong password.");
	}

	@Test(priority = 4, description = "Verify login with invalid username and valid password")
	public void testInvalidUserValidPassword() {
		loginPage = new LoginPage();
		loginPage.navigateToLoginPage();
		loginPage.login("invalid.username", "valid.password");

		String currentUrl = DriverManager.getDriver().getCurrentUrl();
		test.log(com.aventstack.extentreports.Status.INFO, "Current URL: " + currentUrl);

		Assert.assertTrue(currentUrl.contains("login"), "Expected to remain on login page with wrong username.");
	}
}

