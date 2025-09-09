package com.Grid;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import KeywordDrivenFramework.FlipkartRepo;

public class Annotations {
	ThreadLocal<RemoteWebDriver>  w;
	FlipkartRepo repo;
	@BeforeMethod//pre codition //@test
	public void opensite() {
		DesiredCapabilities dc =  new DesiredCapabilities();
		dc.setPlatform(Platform.WINDOWS);
		dc.setBrowserName("chrome");
		w = new ThreadLocal<RemoteWebDriver>();
		RemoteWebDriver wd = new RemoteWebDriver(dc);
		w.set(wd);  // setter --> set desired cap
		
		
		repo=new FlipkartRepo(w.get()/* getter data */ );
		w.get().get("https://www.flipkart.com/");
		w.get().manage().window().maximize();
		
		
		
	}
	@Test (priority=1) //test condition
public void search() throws Exception {
		w.get().navigate().refresh();
		Thread.sleep(2000);
		repo.search("mobile");
	}
	
	@Test (priority=2, enabled=true) //test condition
	public void product() throws Exception {
		w.get().navigate().refresh();
		Thread.sleep(2000);
		repo.search("mobile");
		Thread.sleep(2000);
		repo.product();
		Thread.sleep(2000);
		
	}
	@AfterMethod
	public void closeBrowswer() throws Exception {
		Thread.sleep(2000);
		w.get().quit();
		
	}
}
