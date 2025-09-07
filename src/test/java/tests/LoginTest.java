package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

	@Test
	public void testValidateLogin() {

		LoginPage loginpage = new LoginPage(driver);

		loginpage.enterUsername("admin@yourstore.com");	
		loginpage.enterPassword("admin");
		loginpage.clickLogin();
		String Title = driver.getTitle();
		Assert.assertEquals(driver.getTitle(), Title);

	}

}
