package pages;

import java.util.List;
import org.openqa.selenium.*;
//import org.testng.Assert;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By cartProducts = By.cssSelector(".cartSection h3");
    By checkoutBtn = By.xpath("//button[contains(text(),'Checkout')]");


    public boolean isProductPresent(String productName) {
        List<WebElement> products = driver.findElements(cartProducts);
        return products.stream()
                .anyMatch(p -> p.getText().equalsIgnoreCase(productName));
    }
    public void checkout() {
        driver.findElement(checkoutBtn).click();
    }
}