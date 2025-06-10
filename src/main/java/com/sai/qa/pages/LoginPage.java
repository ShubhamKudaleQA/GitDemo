package com.sai.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.sai.qa.base.TestBase;

public class LoginPage extends TestBase{
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	
	// PageFactory or Object Repository

	@FindBy(xpath="//a[contains(text(),'Log in')]")
	WebElement loginLink;
	
	@FindBy(id="loginusername")
	WebElement username;
	
	@FindBy(id="loginpassword")
	WebElement password;
	
	@FindBy(xpath="//button[contains(text(),'Log in')]")
	WebElement loginButton;
	
	@FindBy(xpath = "//img[@src='bm.png']")
	WebElement WebLogo;
	
		
	public String validateLoginPage() {
		return driver.getTitle();
	}
	
	public boolean validateWebImg() {
		return WebLogo.isDisplayed();
	}
	
	public HomePage login(String un,String pass) {
		loginLink.click();
		username.sendKeys(un);
		password.sendKeys(pass);
		loginButton.click();
		return new HomePage();
	}

}
