package com.base;

import org.openqa.selenium.support.ui.Sleeper;
import org.openqa.selenium.support.ui.Wait;

import com.pom.BookHotelPage;
import com.pom.BookingConfirmationPage;
import com.pom.LoginPage;
import com.pom.SearchHotelPage;
import com.pom.SelectHotelPage;

public class TestClass extends BaseClass {
	
	public static void main(String[] args) throws InterruptedException {
		
		browserlunch();
		
		driver.manage().window().maximize();
		
		LoginPage p=new LoginPage(driver);
		
		getur("https://adactinhotelapp.com/index.php");
		sendvalues(p.getUsername(), "sivakumargcs2");
		sendvalues(p.getPassword(), "Siva@123");
		clicking(p.getLoginbutton());
	
		SearchHotelPage s= new SearchHotelPage(driver);
		
		selectbyvisibletext(s.getLocation(), "Paris");
		selectbyindex(s.getHotels(), 2);
		selectbyvisibletext(s.getRoomtype(),"Double");
		selectbyindex(s.getNoofRoom(), 3);
		sendvalues(s.getCheckindate(), "29/12/2025");
		sendvalues(s.getCheckoutdate(), "30/12/2025");
		selectbyvisibletext(s.getAdultbyroom(), "2 - Two");
		selectbyvisibletext(s.getChildbyroom(), "0 - None");
		clicking(s.getSearch());
		
		SelectHotelPage h=new SelectHotelPage(driver);
		
		clicking(h.getSelectbutton());
		clicking(h.getContinuebutton());
		
		BookHotelPage b= new BookHotelPage(driver);
		
		sendvalues(b.getFirstname(), "Siva");
		sendvalues(b.getLastname(), "kumar");
		sendvalues(b.getAddress(), "Erode");
		sendvalues(b.getCreditcard(), "1234567890123451");
		selectbyvisibletext(b.getCCtype(), "VISA");
		selectbyindex(b.getExpmonth(), 2);
		selectbyvisibletext(b.getExpyear(), "2027");
		sendvalues(b.getCvv(), "123");
		clicking(b.getBookbutton());
			
		Thread.sleep(10000);
		
		BookingConfirmationPage c=new BookingConfirmationPage(driver);
		
		clicking(c.getLogoutbutton());
		
	}
}
