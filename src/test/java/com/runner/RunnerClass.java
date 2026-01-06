package com.runner;

import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;

import com.base.BaseClass;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@CucumberOptions(features="src\\test\\java\\com\\features\\Adactin.feature", glue="com.step")

@RunWith(Cucumber.class)

public class RunnerClass {
	
	public static WebDriver driver;
	
	@BeforeClass
	
	public static void StartUp() {
		
		driver=BaseClass.browserlunch();
	}
	
	public static void TearTown() {
		
		driver.close();
	}
	
	
	
}
