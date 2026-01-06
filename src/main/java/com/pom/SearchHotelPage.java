package com.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchHotelPage {
	
	WebDriver driver;
	public SearchHotelPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getLocation() {
		return location;
	}

	public WebElement getHotels() {
		return hotels;
	}
	
	
	public WebElement getRoomtype() {
		return Roomtype;
	}


	public WebElement getNoofRoom() {
		return NoofRoom;
	}


	public WebElement getCheckindate() {
		return Checkindate;
	}


	public WebElement getCheckoutdate() {
		return Checkoutdate;
	}


	public WebElement getAdultbyroom() {
		return Adultbyroom;
	}


	public WebElement getChildbyroom() {
		return Childbyroom;
	}


	public WebElement getSearch() {
		return Search;
	}


	@FindBy(id="room_type")
	WebElement Roomtype;
	
	@FindBy(id="room_nos")
	WebElement NoofRoom;
	
	@FindBy(id="datepick_in")
	WebElement Checkindate;
	
	@FindBy(id="datepick_out")
	WebElement Checkoutdate;
	
	@FindBy(id="adult_room")
	WebElement Adultbyroom;
	
	@FindBy(id="child_room")
	WebElement Childbyroom;
	
	@FindBy(id="Submit")
	WebElement Search;
	
	@FindBy(id="location")
	WebElement location;
	
	@FindBy(id="hotels")
	WebElement hotels;
	
	
	
	
	
	
	
	
}
