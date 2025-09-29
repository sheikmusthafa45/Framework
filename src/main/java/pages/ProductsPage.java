package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductsPage extends BasePage {

	@FindBy(xpath = "(//button[contains(text(), 'Add to cart')])[1]")
	private WebElement firstItemAddToCartButton;

	@FindBy(xpath = "//div[@id='shopping_cart_container']//span")
	private WebElement cartHighlighter;

	public void addFirstProductToCart() {
		click(firstItemAddToCartButton, "First Item Add To Cart Button");
	}

	public boolean verifyOneItemAddedToCart() {
		return "1".equals(getText(cartHighlighter, "Cart highlighter icon"));
	}
}
