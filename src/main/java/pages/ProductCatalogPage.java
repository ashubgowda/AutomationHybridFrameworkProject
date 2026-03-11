package pages;

import java.util.List;
import org.openqa.selenium.*;
import utils.WaitUtils;

public class ProductCatalogPage {

	WebDriver driver;
	WaitUtils wait;

	public ProductCatalogPage(WebDriver driver) {
		this.driver = driver;
		wait = new WaitUtils(driver);
	}

	By products = By.cssSelector(".mb-3");
	By cartBtn = By.cssSelector("button[routerlink*='cart']");
	By toast = By.cssSelector("#toast-container");
	By animating = By.cssSelector(".ng-animating");
	By addToCart = By.cssSelector(".card-body button:last-of-type"); 

	public void addProductToCart(String productName)  {

		wait.waitForVisibility(products);

		List<WebElement> productList = driver.findElements(products);

		WebElement prod = productList.stream()
				.filter(p -> p.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(productName)).findFirst()
				.orElse(null);
		wait.waitForClickable(By.cssSelector(".card-body button:last-of-type"));
	
		wait.waitForInvisibility(driver.findElement(toast));
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		wait.waitForInvisibility(driver.findElement(animating));
		wait.waitForInvisibility(driver.findElement(toast));
	}
	
	public void goToCart() {
		//wait.waitForInvisibility(driver.findElement(animating));
	 WebElement cart =	wait.waitForClickable(cartBtn);
		cart.click();
		
	}
}