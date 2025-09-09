package com.testNG;

import java.lang.reflect.Parameter;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Flipkart {
	WebDriver w;
	@Parameters("browser")
	@BeforeClass
	public void launchBrowser(String browser) {
		if (browser.equalsIgnoreCase("Chrome")) {
			w=new ChromeDriver();

			
		} else if (browser.equalsIgnoreCase("Firefox")) {
			w=new FirefoxDriver();
		} 
		else if (browser.equalsIgnoreCase("microsoftedge")) {
			w=new EdgeDriver();
		}
		
	}
	@BeforeMethod
	public void navigettoFlipkart() {
		w.get("https://www.flipkart.com/");
		w.manage().window().maximize();
		
	}

	@Test(dataProviderClass = DataForTestingByDataProvider.class,dataProvider = "search" )
	public void search(String search) throws Exception {
		
		w.findElement(By.name("q")).sendKeys(search,Keys.ENTER);
		Thread.sleep(2000);
		
	}
	@AfterClass 
	public void closeBrowser() {
		w.close();
		
	}
	
}
