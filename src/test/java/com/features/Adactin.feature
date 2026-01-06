Feature: Booking room in Adactin Hotel application

Scenario: Login Page in Adactin application

Given User launch the browser

When User enters the valid "sivakumargcs2" in username field

And User enter the valid "Siva@123" in password field

Then User clicks the login button 

Scenario: Searching Hotels in Adactin application

When User select the location in location field

And User select the hotel in hotel field

And User select the room type in room type feild

And User select the Number of Rooms in Number of Rooms field

And User select the Check In Date in hotel Check In Date

And User select the Check Out Date in Check Out Date field

And User select the Adults per Room in Adults per Room field

And User select the Children per Room in Children per Room field

Then User clicks the Search button

Scenario: Selecting Hotel in Adactin application

When User select hotel by clicking radio button

Then User clicks the continue button

Scenario: Login Page in Adactin application

When User enters the valid First name in First name field

And User enters the valid Last name in Last name field

And User enters the valid Billing address in valid Billing field

And User enters the valid Credit Card No in Credit Card No field

And User select the Credit Card Type in Credit Card Type field

And User select the Expiry Month in Expiry Month field

And User select the Expiry Year in Expiry Year field

And User enters the valid CVV in CVV field

Then User clicks the Book Now button

Scenario: Logging out in Booking Confirmation

Then User clicks the Log out button in Booking Confirmation