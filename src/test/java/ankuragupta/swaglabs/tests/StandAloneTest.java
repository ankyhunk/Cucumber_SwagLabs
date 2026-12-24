package ankuragupta.swaglabs.tests;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String productName = "Sauce Labs Fleece Jacket";
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("profile.password_manager_leak_detection", false);
		options.setExperimentalOption("prefs", prefs);
		WebDriver driver=new ChromeDriver(options);
		try {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_item")));
		List<WebElement>products=driver.findElements(By.className("inventory_item"));
		System.out.println(products);
		WebElement prod=products.stream().filter(product->
		product.findElement(By.cssSelector(".inventory_item_name ")).getText().equals(productName)).findFirst().orElse(null);
		prod.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket")).click();
		driver.findElement(By.className("shopping_cart_link")).click();
		List<WebElement> cartprod=driver.findElements(By.className("inventory_item_name"));
		Boolean cartmatch =	cartprod.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(cartmatch);
		driver.findElement(By.id("checkout")).click();
		driver.findElement(By.id("first-name")).sendKeys("ABC");
		driver.findElement(By.id("last-name")).sendKeys("XYZ");
		driver.findElement(By.id("postal-code")).sendKeys("123");
		driver.findElement(By.id("continue")).click();
		List<WebElement> checkprod=driver.findElements(By.className("inventory_item_name"));
		Boolean checkmatch =checkprod.stream().anyMatch(checkProduct-> checkProduct.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(checkmatch);
		driver.findElement(By.id("finish")).click();
		String confirm=driver.findElement(By.cssSelector("h2.complete-header")).getText();
		Assert.assertEquals(confirm, "Thank you for your order!");
		} finally {
			driver.quit();
		}
	}
}
