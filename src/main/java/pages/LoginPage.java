package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import initialization.ConfigManager;
import utilities.LoggerUtil;

public class LoginPage extends BasePage {

	@FindBy(id = "user-name") private WebElement username;
	@FindBy(id = "password") private WebElement password;
	@FindBy(id = "login-button") private WebElement loginButton;

	public void navigateToLoginPage() {
		driver.get(ConfigManager.getBaseUrl());
		LoggerUtil.info("Navigated to website base url: " + ConfigManager.getBaseUrl());
	}

	public void login(String usernameKey, String passwordKey) {
		type(username, ConfigManager.getProperty(usernameKey), "Username");
		type(password, ConfigManager.getProperty(passwordKey), "Password");
		click(loginButton, "Login Button");
	}
}
