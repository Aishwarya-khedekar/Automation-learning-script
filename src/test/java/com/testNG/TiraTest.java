package com.testNG;

import java.util.Set;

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

import com.DataDrivenFramework.TiraRepo;

import KeywordDrivenFramework.FlipkartRepo;

public class TiraTest {
	WebDriver w;
	TiraRepo repo;
	String ma;
	
@BeforeSuite
	
	public void launchbrowser() throws Exception {
		w=new ChromeDriver();
		Thread.sleep(2000);	
	}
	
@BeforeTest
public void NavigateTira()throws Exception{
	w.get("https://www.tirabeauty.com/");
	w.manage().window().maximize();
	Thread.sleep(2000);
	
}

@BeforeClass
public void product() throws Exception {
	repo=new TiraRepo(w);
	repo.search("Shampoo");
	Thread.sleep(2000);
	repo.product();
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

public void AddtoBag() throws Exception {
	Thread.sleep(2000);
	repo.addtobag();
	Thread.sleep(2000);
		
	
}

@Test(priority=2)
public void wishlist() throws Exception {
	Thread.sleep(2000);
repo.wishlist();

Thread.sleep(2000);
w.navigate().back();
	
}


@Test(priority=3)
public void ViewCart() throws Exception {
	Thread.sleep(2000);
	repo.cart();
	Thread.sleep(2000);
		
}

@Test(priority=4)
public void checkout() throws Exception {
	Thread.sleep(2000);
	repo.checkout();
}

@AfterMethod
public void SwitchToMainWindow() throws Exception {
	Thread.sleep(2000);
	w.switchTo().window(ma);
	Thread.sleep(2000);
	
	
}
@AfterClass
public void NavigateToTira() throws Exception {
	Thread.sleep(2000);
	w.navigate().back();
	Thread.sleep(2000);
	
}
@AfterTest

public void NavigateToLocalPage() throws Exception {
	Thread.sleep(2000);
	w.navigate().back();
	Thread.sleep(2000);
	
}

@AfterSuite
public void CloseBrowser() throws Exception {
	Thread.sleep(2000);
	w.quit();
	
}


}
