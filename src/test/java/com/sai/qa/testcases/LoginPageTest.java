package com.sai.qa.testcases;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;
import com.sai.qa.base.TestBase;
import com.sai.qa.pages.HomePage;
import com.sai.qa.pages.LoginPage;

public class LoginPageTest extends TestBase {
	
	LoginPage loginPage;
	HomePage homepage;

	public LoginPageTest() {
		super();
	}
	
	@BeforeMethod
	public void setup() {
		
		intialization();
		loginPage = new LoginPage();
	}
	
	@AfterMethod
	public void closeBrowser() {
		driver.quit();
	}
	
	@Test(priority = 0)
	public void loginPageTitlePageTest() {
		String Title = loginPage.validateLoginPage();
		Assert.assertEquals(Title, "STORE");
	}
	
	@Test(priority = 1)
	public void webLogoDisplayedTest() {
		boolean flag = loginPage.validateWebImg();
		Assert.assertTrue(flag);
	}
	
	@Test(priority = 2)
	public void loginTest() {
		homepage = loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
		
	}
	
	
}
