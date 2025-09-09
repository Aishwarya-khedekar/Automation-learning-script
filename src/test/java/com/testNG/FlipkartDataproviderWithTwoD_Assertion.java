package com.testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FlipkartDataproviderWithTwoD_Assertion {
	WebDriver w;
	@BeforeClass
	public void launchBrowser() {
		w=new ChromeDriver();
			
	}
	
	@BeforeMethod
	public void navigettoFlipkart() {
		w.get("https://www.flipkart.com/");
		w.manage().window().maximize();
		
	} 
	
	@Test(dataProviderClass = twoD_DataProvider.class,dataProvider = "search" )
	public void search(String search, String home_page_exptitle) throws Exception {
		
		w.findElement(By.name("q")).sendKeys(search,Keys.ENTER);
		Thread.sleep(2000);
		Assert.assertEquals(w.getTitle(), home_page_exptitle);
	}
	
	@AfterClass 
	public void closeBrowser() {
		w.close();
		
	}

}
