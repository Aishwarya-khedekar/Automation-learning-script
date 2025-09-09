package com.logger;

import java.util.Set;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import KeywordDrivenFramework.FlipkartRepo;

public class FlipkartTest {
	WebDriver w;
	FlipkartRepo repo;
	String ma;
	Logger log;
	@BeforeSuite
	
	public void launchbrowser() throws Exception {
		log=LogManager.getFormatterLogger();
		w=new ChromeDriver();
		log.info("Chrome has been lunch");
		Thread.sleep(2000);	
	}
	
	@BeforeTest
	public void NavigateFlikart()throws Exception{
		w.get("https://www.flipkart.com/");
		w.manage().window().maximize();
		Thread.sleep(2000);
		log.info("Succssesfully navigate to flipkart");
		
	}
	
	@BeforeClass
	public void product() throws Exception {
		repo=new FlipkartRepo(w);
		repo.search("mobile");
		log.info("Search succssesful");
		repo.product();
		log.info("Product click succssesful");
		Thread.sleep(2000);
		
	}
	
	@BeforeMethod
	public void windowHnadling() {
		String main=w.getWindowHandle();
		ma=main;
		Set<String>multi=w.getWindowHandles();		
		for (String m : multi) {
			if (!m.equals(main)) {
				w.switchTo().window(m);
				
			} 
			
		}
	}
	
	@Test(priority=1)
	
	public void AddtoCart() throws Exception {
		Thread.sleep(2000);
		repo.addtocart();
		log.info("Product succssesfully added to cart");
		Thread.sleep(2000);
			
		
	}
	@Test(priority=2)
	public void BuyNow() throws Exception {
		Thread.sleep(2000);
		repo.BuyNow();
		log.info("Product buy now completed");
		Thread.sleep(2000);
			
		
	}
	
	@AfterMethod
	public void SwitchToMainWindow() throws Exception {
		Thread.sleep(2000);
		w.navigate().back();
		Thread.sleep(2000);
		w.switchTo().window(ma);
		Thread.sleep(2000);
		
	}
	@AfterClass
	public void NavigateToFlipkart() throws Exception {
		Thread.sleep(2000);
		w.navigate().back();
		log.info("succssesfully navigate to back home page");
		Thread.sleep(2000);
		
	}
	
	@AfterTest
	
	public void NavigateToLocalPage() throws Exception {
		Thread.sleep(2000);
		w.navigate().back();
		log.info("succssesfully navigate to local");
		Thread.sleep(2000);
		
	}
	
	@AfterSuite
	public void CloseBrowser() throws Exception {
		Thread.sleep(2000);
		w.quit();
		log.info("Browser has been closed");
		
	}
	

}
