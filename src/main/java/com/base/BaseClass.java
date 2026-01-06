package com.base;

import java.awt.Robot;
import java.util.List;

import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseClass {
	
		
		public static WebDriver driver;
		public static Actions actions;
		public static Robot robot;
		public static WebDriverWait wait;
		public static String parentwindow;
		public static Select select;
								
			
	public static WebDriver browserlunch() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Good Day\\eclipse-workspace\\Maven\\driver\\chromedriver.exe");
		driver=new ChromeDriver();	
		actions =new Actions(driver);
		return driver;
	}	
	
	public static void maximize() {
		driver.manage().window().maximize();
	}
	
	//Get
	
	public static void getur(String url) {
		driver.get(url);
	}
	
	//Sendkeys
	
	
	public static void sendvalues(WebElement e, String value) {
		e.sendKeys(value);
	}
	
	//Click
	
	public static void clicking(WebElement e) {
		e.click();
	}
	
	//Navigate

	public static void redigotorect(String url) {
		driver.navigate().to(url);				
	}
	
	public static void back() {
		driver.navigate().back();
	}
	
	public static void forwar() {
		driver.navigate().forward();
	}
	
	public static void refersh() {
		driver.navigate().refresh();
	}
	
	//Alert
	
	public static void acceptAlert() {		
		driver.switchTo().alert().accept();
	}	
	
	public static void dismisalert() {
		driver.switchTo().alert().dismiss();
	}
	public static void textalert(String text) {
		driver.switchTo().alert().sendKeys(text);
	}
	
	//Actions
	
	public static void mousehover(WebElement element) {
		actions.moveToElement(element).build().perform();

	}
	
	public static void rightclick(WebElement element) {
		actions.contextClick(element).build().perform();
	}
	
	public static void doubleclick(WebElement element) {
		actions.doubleClick(element).build().perform();
	}
	
	public static void dragndrop(WebElement soure, WebElement target) {
		actions.dragAndDrop(soure, target).build().perform();
	}
	
	//frames
	
	public static void framebyindex(int index) {
		driver.switchTo().frame(index);
	}
	
	public static void framebywebelement(WebElement element) {
		driver.switchTo().frame(element);
	}
	
	public static void defaultcontent() {
		driver.switchTo().defaultContent();
	}
	
	
	//Robot
	
	public static void pressenter() {
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}
	public static void presstab() {
		robot.keyPress(KeyEvent.VK_TAB);
		robot.keyRelease(KeyEvent.VK_TAB);
	}
	
	public static void copy() {
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_C);
		robot.keyRelease(KeyEvent.VK_C);
		robot.keyRelease(KeyEvent.VK_CONTROL);
	}	
	
	public static void paste() {
		robot.delay(500);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
	}
	
	public static void selectall() {
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_A);
		robot.keyRelease(KeyEvent.VK_A);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		
	}
	//wait
	
	public static void sleep(int value){
		wait = new WebDriverWait(driver, Duration.ofSeconds(value));

	}
	
	//window handles
	
	public static void newtab(WebElement element) {
		
		actions.keyDown(Keys.CONTROL).click(element).keyUp(Keys.CONTROL).build().perform();		
	}
	
	public static void storeparentwindow() {
		parentwindow= driver.getWindowHandle();
	}
	
	public static void switchtonewwindow() {
		
		for (String string : driver.getWindowHandles()) {
			if (!string.equals(parentwindow)) {
			driver.switchTo().window(string);
			break;
			}		
		}

	}
	
	public static void close() {
		driver.close();
	}
	
	public static void ogwindow() {
		driver.switchTo().window(parentwindow);
	}
	
		public static void gettitle() {
		System.out.println("Title:" + driver.getTitle());
	}
	
	public static void geturl() {
		System.out.println("Url:" + driver.getCurrentUrl());
	}
	
	public static  void gettext(WebElement element) {
		System.out.println("Text:"+element.getText());
	}
	
	public static void quit() {
		driver.quit();
	}
	
	//Drop down
	
	public static  void multiple(WebElement element) {
		select=new Select(element);			
		boolean multiple = select. isMultiple();
		System.out.println("Multiple:"+ multiple);
	}
	
	public static void Options(WebElement element) {
		select=new Select(element);		
		List<WebElement> options = select.getOptions();
		for (WebElement e: options) {
			System.out.println("options:"+ e.getText());
			}
	}
	public static void getalloptions(WebElement element) {
		select=new Select(element);		
		List<WebElement> Alloptions = select.getAllSelectedOptions();
		for (WebElement e: Alloptions) {
			System.out.println("options:"+ e.getText());
			}
	}
	
	public static void getfirstselected(WebElement element) {
		select=new Select(element);	
		WebElement a=select.getFirstSelectedOption();
		System.out.println("FirstSelectedOption:"+a.getText());
	}
	public static void selectbyindex(WebElement element, int index) {
		select=new Select(element);		
		select.selectByIndex(index);
			
	}
	
	public static  void selectbyvisibletext(WebElement element, String text) {
		select=new Select(element);
		select.selectByVisibleText(text);
		
	}
	
	
	

}
