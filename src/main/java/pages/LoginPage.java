package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class LoginPage {

	WebDriver driver;
	WaitUtils wait;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		wait = new WaitUtils(driver);
	}

	By email = By.id("userEmail");
	By password = By.id("userPassword");
	By loginBtn = By.id("login");

	public void login(String user, String pass) {
		wait.waitForVisibility(email).sendKeys(user);
		driver.findElement(password).sendKeys(pass);
		driver.findElement(loginBtn).click();
	}
}