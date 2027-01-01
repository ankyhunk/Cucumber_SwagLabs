package ankuragupta.swaglabs.stepDefinitions;

import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;

import TestComponents.BaseTest;
import ankuragupta.swaglabs.pageobjects.CartPage;
import ankuragupta.swaglabs.pageobjects.CheckoutPage;
import ankuragupta.swaglabs.pageobjects.ConfirmationPage;
import ankuragupta.swaglabs.pageobjects.OrderPage;
import ankuragupta.swaglabs.pageobjects.ProductCatalogue;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImpl extends BaseTest {
	public ProductCatalogue productCatalogue;
	public CartPage cartPage;
	public CheckoutPage checkoutPage;
	public ConfirmationPage confirmationPage;
	public OrderPage orderPage;

	@Given("I landed on Ecommerce Page")
	public void i_landed_on_ecommerce_page() throws IOException {
		// starts the browser and opens the site (see BaseTest)
		launchApplication();
	}

	@Given("Logged in")
	public void logged_in() {
		productCatalogue = landingPage.loginApplication(dotenv.get("SAUCE_USERNAME"), dotenv.get("SAUCE_PASSWORD"));
	}
	
	@Given("Logged in as {word}")
	public void logged_in_as(String username) {
		productCatalogue = landingPage.loginApplication(username, dotenv.get("SAUCE_PASSWORD"));
	}

	@When("^I add product (.+) to Cart$")
	public void i_add_product_to_cart(String productName) {
		productCatalogue.addProductToCart(productCatalogue.getProductList(), productName);
	}

	@When("^Checkout (.+) and submit the order$")
	public void checkout_and_submit_the_order(String productName) {
		cartPage = productCatalogue.goToCart();
		Assert.assertTrue(cartPage.verifyProductDisplay(productName), productName + " not in cart");
		checkoutPage = cartPage.goToCheckout();
		checkoutPage.fillDetails();
		confirmationPage = checkoutPage.checkOrder();
		Assert.assertTrue(confirmationPage.verifyOrderDisplay(productName), productName + " not in order");
		orderPage = confirmationPage.submitOrder();
	}

	@Then("{string} message is displayed on OrderPage")
	public void message_is_displayed_on_order_page(String expectedMessage) {
		String confirmMessage = orderPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(expectedMessage));
	}
	
	@Then("{string} message is displayed")
	public void message_is_displayed(String expectedMessage) {
		String actualMessage = landingPage.getErrorMessage();
		Assert.assertTrue(actualMessage.contains(expectedMessage));
	}

	@After
	public void closeBrowser(Scenario scenario) {
		if (scenario.isFailed()) {
			byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
			scenario.attach(screenshot, "image/png", scenario.getName());
		}
		driver.quit();
	}
}
