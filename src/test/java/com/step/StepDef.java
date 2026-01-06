package com.step;

import java.util.Base64;

import com.base.BaseClass;
import com.pom.BookHotelPage;
import com.pom.BookingConfirmationPage;
import com.pom.LoginPage;
import com.pom.SearchHotelPage;
import com.pom.SelectHotelPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef extends BaseClass {
	
	LoginPage l=new LoginPage(driver);
		
	@Given("User launch the browser")
	public void user_launch_the_browser() {
	    // Write code here that turns the phrase above into concrete actions
	    getur("https://adactinhotelapp.com/index.php");
	}
	@When("User enters the valid {string} in username field")
	public void user_enters_the_valid_in_username_field(String username) {
	    // Write code here that turns the phrase above into concrete actions
	    sendvalues(l.getUsername(), username);
	}
	@When("User enter the valid {string} in password field")
	public void user_enter_the_valid_in_password_field(String password) {
	    // Write code here that turns the phrase above into concrete actions
	    sendvalues(l.getPassword(), password);
	

	}
	@Then("User clicks the login button")
	public void user_clicks_the_login_button() {
	    // Write code here that turns the phrase above into concrete actions
	    clicking(l.getLoginbutton());
	}
	
	SearchHotelPage s=new SearchHotelPage(driver);

	@When("User select the location in location field")
	public void user_select_the_location_in_location_field() {
	    // Write code here that turns the phrase above into concrete actions
	    selectbyvisibletext(s.getLocation(), "London");
	}
	@When("User select the hotel in hotel field")
	public void user_select_the_hotel_in_hotel_field() {
	    // Write code here that turns the phrase above into concrete actions
	  selectbyindex(s.getHotels(), 2);
	}
	@When("User select the room type in room type feild")
	public void user_select_the_room_type_in_room_type_feild() {
	    // Write code here that turns the phrase above into concrete actions
	    selectbyvisibletext(s.getRoomtype(), "Double");
	}
	@When("User select the Number of Rooms in Number of Rooms field")
	public void user_select_the_number_of_rooms_in_number_of_rooms_field() {
	    // Write code here that turns the phrase above into concrete actions
		selectbyindex(s.getNoofRoom(), 2);
	}
	@When("User select the Check In Date in hotel Check In Date")
	public void user_select_the_check_in_date_in_hotel_check_in_date() {
	    // Write code here that turns the phrase above into concrete actions
	   sendvalues(s.getCheckindate(), "03/01/2026");	
	   }
	@When("User select the Check Out Date in Check Out Date field")
	public void user_select_the_check_out_date_in_check_out_date_field() {
	    // Write code here that turns the phrase above into concrete actions
	    sendvalues(s.getCheckoutdate(), "04/01/2026");
	}
	@When("User select the Adults per Room in Adults per Room field")
	public void user_select_the_adults_per_room_in_adults_per_room_field() {
	    // Write code here that turns the phrase above into concrete actions
	    selectbyindex(s.getAdultbyroom(), 2);
	}
	@When("User select the Children per Room in Children per Room field")
	public void user_select_the_children_per_room_in_children_per_room_field() {
	    // Write code here that turns the phrase above into concrete actions
	    selectbyindex(s.getChildbyroom(), 1);
	}
	@Then("User clicks the Search button")
	public void user_clicks_the_search_button() {
	    // Write code here that turns the phrase above into concrete actions
	   clicking(s.getSearch());
	}
	
	SelectHotelPage h=new SelectHotelPage(driver);
	
	@When("User select hotel by clicking radio button")
	public void user_select_hotel_by_clicking_radio_button() {
	    // Write code here that turns the phrase above into concrete actions
	    clicking(h.getSelectbutton());
	}
	@Then("User clicks the continue button")
	public void user_clicks_the_continue_button() {
	    // Write code here that turns the phrase above into concrete actions
	    clicking(h.getContinuebutton());
	}

	BookHotelPage b=new BookHotelPage(driver);
	
	@When("User enters the valid First name in First name field")
	public void user_enters_the_valid_first_name_in_first_name_field() {
	    // Write code here that turns the phrase above into concrete actions
	    sendvalues(b.getFirstname(), "Siva");
	}
	@When("User enters the valid Last name in Last name field")
	public void user_enters_the_valid_last_name_in_last_name_field() {
	    // Write code here that turns the phrase above into concrete actions
	    sendvalues(b.getLastname(),"Kumar");
	}
	@When("User enters the valid Billing address in valid Billing field")
	public void user_enters_the_valid_billing_address_in_valid_billing_field() {
	    // Write code here that turns the phrase above into concrete actions
	    sendvalues(b.getAddress(), "Erode");
	}
	@When("User enters the valid Credit Card No in Credit Card No field")
	public void user_enters_the_valid_credit_card_no_in_credit_card_no_field() {
	    // Write code here that turns the phrase above into concrete actions
	    sendvalues(b.getCreditcard(), "1122334455667788");
	}
	@When("User select the Credit Card Type in Credit Card Type field")
	public void user_select_the_credit_card_type_in_credit_card_type_field() {
	    // Write code here that turns the phrase above into concrete actions
	    selectbyvisibletext(b.getCCtype(), "VISA");
	}
	@When("User select the Expiry Month in Expiry Month field")
	public void user_select_the_expiry_month_in_expiry_month_field() {
	    // Write code here that turns the phrase above into concrete actions
	    selectbyindex(b.getExpmonth(), 2);
	}
	@When("User select the Expiry Year in Expiry Year field")
	public void user_select_the_expiry_year_in_expiry_year_field() {
	    // Write code here that turns the phrase above into concrete actions
	    selectbyvisibletext(b.getExpyear(), "2027");
	}
	
	@When("User enters the valid CVV in CVV field")
	public void user_enters_the_valid_cvv_in_cvv_field() {
	    // Write code here that turns the phrase above into concrete actions
	    sendvalues(b.getCvv(), "123");
	}
	@Then("User clicks the Book Now button")
	public void user_clicks_the_book_now_button() {
	    // Write code here that turns the phrase above into concrete actions
	   clicking(b.getBookbutton());
	}
	
	

	BookingConfirmationPage c=new BookingConfirmationPage(driver);
	
	@Then("User clicks the Log out button in Booking Confirmation")
	public void user_clicks_the_log_out_button_in_booking_confirmation() {
	    // Write code here that turns the phrase above into concrete actions
	    clicking(c.getLogoutbutton());
	}

	
	

}
