package com.testNG;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.DataDrivenFramework.TiraRepo;

public class TiraProductTest {
	TiraRepo repo;
	WebDriver w;
	String ma;
	@BeforeClass
	public void launchBrowser() throws Exception {
		w = new ChromeDriver();
		repo = new TiraRepo(w);
		w.manage().window().maximize();
		w.get("https://www.tirabeauty.com/");
		repo.search("shampoo");
		Thread.sleep(2000);
	}
	@BeforeMethod
	public void product() throws Exception {
		
		repo.product();
		
		String main=w.getWindowHandle();
		ma=main;
		Set<String>multi=w.getWindowHandles();		
		for (String m : multi) {
			if (!m.equals(main)) {
				w.switchTo().window(m);		
			} 	
		}	
	}
	@Test(priority = 1)
	public void changeLoc() throws Exception {
		Thread.sleep(2000);
		repo.Changepincode();
		Thread.sleep(2000);
		repo.pincode();
		Thread.sleep(2000);
		repo.pincode("400063");
		Thread.sleep(2000);
		repo.check();
		Thread.sleep(2000);
		repo.confirmBtn();	
	}
	
	@Test(priority = 2)
	public void AddToCart() throws Exception {
		Thread.sleep(2000);
		repo.addtobag();
	}
	
	@Test(priority = 3,dependsOnMethods = "AddToCart")
	public void increaseQuantity() throws Exception {
		Thread.sleep(2000);
		repo.increase();
	}
	
	@Test(priority = 4,dependsOnMethods = "AddToCart")
	public void decreaseQuantity() throws Exception {
		Thread.sleep(2000);
		repo.decrease();
	}
	
	@Test(priority = 5)
	public void share() throws Exception{
		Thread.sleep(2000);
		repo.Share();
	}
	
	@Test(priority = 6)
	public void wishlist() throws Exception {
		Thread.sleep(2000);
		repo.wishlist();
	}
	
	@AfterMethod
	public void closeTab() throws Exception {
		Thread.sleep(2000);
		w.close();
		Thread.sleep(2000);
		w.switchTo().window(ma);
		
		
	}
	
	@AfterClass
	public void QuitBrowser() {
		
		
		w.quit();
	}

}
