package com.sai.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.sai.qa.base.TestBase;
import com.sai.qa.util.TestUtil;

public class HomePage extends TestBase {
	
	
	public HomePage() {
		PageFactory.initElements(driver, this);
	}

	// Page Factory or Object repository

	@FindBy(xpath = "//a[contains(text(),'Welcome SaiTest')]")
	WebElement UserNameLabel;

	@FindBy(xpath = "//a[contains(text(),'Contact')]")
	WebElement contactLink;

	@FindBy(xpath = "//a[contains(text(),'About us')]")
	WebElement aboutUs;

	// methods

	public String verifyHomepageTitle() {
		return driver.getTitle();
	}

	public boolean verifyUserNameLabel() {
		return UserNameLabel.isDisplayed();
	}

	public ContactPage ContactLink() throws Exception {
		Thread.sleep(2000);
		contactLink.click();
		return new ContactPage();
	}

	public AboutUsPage AboutUsLink() throws InterruptedException {
		Thread.sleep(2000);
		aboutUs.click();
		return new AboutUsPage();
	}

}
