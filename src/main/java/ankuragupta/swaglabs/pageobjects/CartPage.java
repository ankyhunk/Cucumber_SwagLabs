package ankuragupta.swaglabs.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ankuragupta.swaglabs.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent{
	WebDriver driver;
	
	@FindBy(css=".cart_item .inventory_item_name")
	List<WebElement> cartProd;
	
	@FindBy(id="checkout")
	WebElement checkOut;
	
	public CartPage (WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public Boolean verifyProductDisplay(String product) {
		Boolean match = cartProd.stream().anyMatch(products -> products.getText().equalsIgnoreCase(product));
		return match;
	}

	public CheckoutPage goToCheckout() {
		checkOut.click();
		return new CheckoutPage(driver);
	}
}
