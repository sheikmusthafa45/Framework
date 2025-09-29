package pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends BasePage {
    @FindBy(xpath = "//div[@class='shopping_cart_container']")
    private WebElement cartIcon;
   
    @FindBy(xpath = "//div[@class='cart_item']")
    private List<WebElement> cartItems;
   
    @FindBy(xpath = "//button[@id='checkout']")
    private WebElement checkoutButton;
   
    @FindBy(xpath = "//button[@id='continue-shopping']")
    private WebElement continueShoppingButton;
   
    public CartPage() {
        super();
        PageFactory.initElements(driver, this);
    }
   
    public void clickCartIcon() {
        click(cartIcon, "Cart Icon");
    }
   
    public int getCartItemCount() {
        return cartItems.size();
    }
   
    public void clickCheckout() {
        click(checkoutButton, "Checkout Button");
    }
   
    public void clickContinueShopping() {
        click(continueShoppingButton, "Continue Shopping Button");
    }
}
	

