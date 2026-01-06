package com.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BookingConfirmationPage {
	
	WebDriver driver;
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getLogoutbutton() {
		return Logoutbutton;
	}

	public BookingConfirmationPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
	}

	@FindBy(id="logout")
	WebElement Logoutbutton;
		
	
}

