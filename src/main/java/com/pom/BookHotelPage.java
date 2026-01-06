package com.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BookHotelPage {
	
	WebDriver driver;
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getFirstname() {
		return Firstname;
	}

	public WebElement getLastname() {
		return Lastname;
	}

	public WebElement getAddress() {
		return address;
	}

	public WebElement getCreditcard() {
		return Creditcard;
	}

	public WebElement getCCtype() {
		return CCtype;
	}

	public WebElement getExpmonth() {
		return expmonth;
	}

	public WebElement getExpyear() {
		return expyear;
	}

	public WebElement getCvv() {
		return cvv;
	}

	public WebElement getBookbutton() {
		return bookbutton;
	}

	public BookHotelPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);	
	}
		
	@FindBy(id="first_name")
	WebElement Firstname;
	
	@FindBy(id="last_name")
	WebElement Lastname;
	
	@FindBy(id="address")
	WebElement address;
	
	@FindBy(id="cc_num")
	WebElement Creditcard;
	
	@FindBy(id="cc_type")
	WebElement CCtype;
	
	@FindBy(id="cc_exp_month")
	WebElement expmonth;

	@FindBy(id="cc_exp_year")
	WebElement expyear;

	@FindBy(id="cc_cvv")
	WebElement cvv;
	
	@FindBy(id="book_now")
	WebElement bookbutton;
}

