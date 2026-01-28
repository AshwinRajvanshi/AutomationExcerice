package FrameWork;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class InitializeDriver {

	public WebDriver driver;

	@BeforeMethod
	public WebDriver InIt() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(ConfigReader.getUrl());
		return driver;

	}

	@AfterMethod
	public void CloseBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}
}
