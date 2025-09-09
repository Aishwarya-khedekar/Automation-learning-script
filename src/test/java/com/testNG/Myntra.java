package com.testNG;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.DataDrivenFramework.MyntraRepo;

public class Myntra {
	
	WebDriver w;
	MyntraRepo repo;
	String ma;
	
	
@BeforeSuite
	
	public void launchbrowser() throws Exception {
		w=new ChromeDriver();
		Thread.sleep(2000);	
	}

@BeforeTest
public void NavigateMyntra()throws Exception{
	w.get("https://www.myntra.com/");
	w.manage().window().maximize();
	Thread.sleep(2000);
	
}
	
@BeforeClass
public void product() throws Exception {
	repo=new MyntraRepo(w);
	repo.enterSearch("watch");
	Thread.sleep(2000);
	repo.Product();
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

public void Addtobag() throws Exception {
	repo.Addtobag();
	 Thread.sleep(2000);
		
	
}

@Test(priority=2)
public void Wishlist() throws Exception {
	 Thread.sleep(2000);
repo.Wishlist();
w.navigate().back(); }

@Test(priority=3)
public void Pincode() throws Exception{
	Thread.sleep(2000);
	Thread.sleep(2000);
	 repo.PinCode("4015709");
	 Thread.sleep(2000);
	    repo.Pincheck();
	 
	 } 

@Test(priority = 4)
public void Eligiblelink() throws Exception{
	Thread.sleep(2000);
	 repo.Eligiblelink();
	 w.navigate().back();
	 
	 } 

@Test(priority = 5)


public void Terms$Conditions() throws Exception{
	Thread.sleep(2000);
	 repo.Terms$Conditions();
	 w.navigate().back();
	 
	 } 

@AfterMethod
public void SwitchToMainWindow() throws Exception {
	Thread.sleep(2000);
	w.switchTo().window(ma);
	Thread.sleep(2000);
	
	
}
@AfterClass
public void NavigateToMyntra() throws Exception {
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
