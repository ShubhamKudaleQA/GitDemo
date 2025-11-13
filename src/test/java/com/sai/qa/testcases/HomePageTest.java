package com.sai.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.sai.qa.base.TestBase;
import com.sai.qa.pages.AboutUsPage;
import com.sai.qa.pages.ContactPage;
import com.sai.qa.pages.HomePage;
import com.sai.qa.pages.LoginPage;

public class HomePageTest extends TestBase {
	
	LoginPage loginPage;
	HomePage homePage;
	ContactPage contactPage;
	AboutUsPage aboutUsPage;
	
	public HomePageTest() {
		super();
	}
	
	@BeforeMethod
	public void setup() {
		
		intialization();
		loginPage = new LoginPage();
		homePage = new HomePage();
		contactPage = new ContactPage();
		aboutUsPage = new AboutUsPage();
		homePage =loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
		
	}
	
	@AfterMethod
	public void closeBrowser() {
		driver.quit();
	}
	
	@Test (priority = 0)
	public void verifyTitleTest() {
		String homePageTitle = homePage.verifyHomepageTitle();
		Assert.assertEquals(homePageTitle, "STORE","Home Page Title is not matched");
	}
	
	@Test (priority = 1)
	public void verifyUserNameLabelTest() {
		boolean flag = homePage.verifyUserNameLabel();
		Assert.assertTrue(flag);
	}
	
	@Test (priority = 2)
	public void verifyContactLinkTest() throws Exception{
	contactPage = homePage.ContactLink();
	}
	
	@Test (priority = 3)
	public void verifyAboutUsLinkTest() throws Exception{
		aboutUsPage = homePage.AboutUsLink();
		}
	
	// 51 min done
	
	

}
