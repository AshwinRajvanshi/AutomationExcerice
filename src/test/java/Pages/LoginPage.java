package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//*[normalize-space(text())='Home']")
	WebElement Home;

	@FindBy(xpath = "(//input[@name=\"email\"])[1]")
	WebElement EmailAddress;
	@FindBy(xpath = "(//input[@name=\"password\"])[1]")
	WebElement Password;
	
	String ExpectedURL="https://automationexercise.com/login";

	public void login(String E, String p) {
		EmailAddress.sendKeys("1Test123");
		Password.sendKeys("Hello");

	}

	public boolean isHomeDisplayed() {
		return Home.isDisplayed();
	}

	public String LoginPagegetTile() {
			return driver.getTitle();
	}
}
