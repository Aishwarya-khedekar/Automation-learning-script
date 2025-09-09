package com.testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import KeywordDrivenFramework.FlipkartRepo;

public class Annotations {
	WebDriver w;
	FlipkartRepo repo;
	@BeforeClass
	public void launchbrowser() {
		w=new ChromeDriver();
				
	}
	
	
	@BeforeMethod//pre codition //@test
	public void opensite() {
		repo=new FlipkartRepo(w);
		w.get("https://www.flipkart.com/");
		w.manage().window().maximize();
		
	}
	@Test (priority=1) //test condition
public void search() {
		repo.search("mobile");
	}
	
	@Test (priority=2, enabled=true) //test condition
	public void product() throws Exception {
		repo.search("mobile");
		Thread.sleep(2000);
		repo.product();
		Thread.sleep(2000);
		
	}
	@AfterClass
	public void closeBrowswer() {
		w.quit();
		
	}
}
