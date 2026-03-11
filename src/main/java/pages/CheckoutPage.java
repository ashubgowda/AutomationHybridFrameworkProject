package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.JavascriptExecutor;
import utils.WaitUtils;

public class CheckoutPage {

    WebDriver driver;
    WaitUtils wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    By countryInput = By.cssSelector("input[placeholder='Select Country']");
    By countryResults = By.cssSelector(".ta-results");
    By placeOrder = By.cssSelector(".action__submit");
    By successMsg = By.cssSelector(".hero-primary");

    public void selectCountry(String countryName) {

        driver.findElement(countryInput).sendKeys("indi");
        wait.waitForVisibility(countryResults);

        WebElement country = driver.findElements(By.cssSelector(".ta-item"))
                .stream()
                .filter(e -> e.getText().equalsIgnoreCase(countryName))
                .findFirst().orElse(null);

        country.click();
    }

    public String placeOrder()  {
    	//Thread.sleep(2000);
        WebElement btn = wait.waitForVisibility(placeOrder);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", btn);
        btn = wait.waitForClickable(placeOrder);
        btn.click();
        
        return driver.findElement(successMsg).getText();
    }
}