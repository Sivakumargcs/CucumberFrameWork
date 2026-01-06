package com.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SelectHotelPage {
	
	WebDriver driver;
	public SelectHotelPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getSelectbutton() {
		return selectbutton;
	}

	public WebElement getContinuebutton() {
		return continuebutton;
	}

	
	@FindBy(id="radiobutton_0")
	WebElement selectbutton;
	
	@FindBy(id="continue")
	WebElement continuebutton;
	


}
