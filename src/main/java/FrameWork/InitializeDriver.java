package FrameWork;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class InitializeDriver {


	public WebDriver driver;

	@Test
	public WebDriver InIt() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(ConfigReader.getUrl());
		return driver;

	}
}
