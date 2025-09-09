package com.testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionHard {
	
	//1.hard assertion
	//2.soft assertion
	
	@Test
	public void Flipkart() {
//		ThreadLocal<WebDriver> wd = new ThreadLocal<WebDriver>();
//		wd.set(new ChromeDriver());
//		wd.get().get("https://wwww.demo.com");
		
		
		WebDriver w=new ChromeDriver();
		w.get("https://www.flipkart.com/");
		w.findElement(By.name("q")).sendKeys("Mobile",Keys.ENTER);
		
		String exp_title="Mobile- Buy Products Online at Best Price in India - All Categories | Flipkart.com";
		String act_title=w.getTitle();
		
	//	hard assertion
		
		Assert.assertEquals(act_title, exp_title);
		w.navigate().back();
		
		
		String home_page_exptitle="Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!";
		String home_page_acttitle=w.getTitle();
		
		Assert.assertEquals(home_page_acttitle, home_page_exptitle);
		
	}

}
