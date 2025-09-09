package com.Grid;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionHard {
	
	//1.hard assertion
	//2.soft assertion
	ThreadLocal<RemoteWebDriver>  w;  // thread safe
	@Test()
	public void Flipkart() {
		
		DesiredCapabilities dc =  new DesiredCapabilities();
		dc.setPlatform(Platform.WINDOWS);
		dc.setBrowserName("chrome");
		w = new ThreadLocal<RemoteWebDriver>();
		 
		w.set(new RemoteWebDriver(dc));
		w.get().get("https://www.flipkart.com/");
		w.get().findElement(By.name("q")).sendKeys("Mobile",Keys.ENTER);
		
		String exp_title="Mobile- Buy Products Online at Best Price in India - All Categories | Flipkart.com";
		String act_title=w.get().getTitle();
		
	//	hard assertion
		
		Assert.assertEquals(act_title, exp_title);
		w.get().navigate().back();
		
		
		String home_page_exptitle="Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!";
		String home_page_acttitle=w.get().getTitle();
		
		Assert.assertEquals(home_page_acttitle, home_page_exptitle);
		
		w.get().quit();
		
	}

}
