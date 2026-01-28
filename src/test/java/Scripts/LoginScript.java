package Scripts;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import FrameWork.AssertUtil;
import FrameWork.ConfigReader;
import FrameWork.InitializeDriver;
import Pages.LoginPage;

public class LoginScript extends InitializeDriver {
	LoginPage loginpage;

	@Test
	public void VerifyOpenPage() {
		driver.get(ConfigReader.getUrl());

		loginpage.login("Test123", "Test1321");
		AssertUtil.assertTrue(loginpage.isHomeDisplayed(), "Home page is NOT displayed after login");
	}

	@Test
	public void VerifyPageTitle() {
		driver.get(ConfigReader.getUrl() + "login");
		String actualTitle = loginpage.LoginPagegetTile();
		String expectedTitle = "Automation Exercise - Signup / Login";
		AssertUtil.assertEquals(actualTitle, expectedTitle, "Home page title does not match");

	}
}
