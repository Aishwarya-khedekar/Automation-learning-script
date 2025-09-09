package com.testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
	
	@Test
	public void Flipkart() {
		
		WebDriver w=new ChromeDriver();
		w.get("https://www.flipkart.com/");
		w.findElement(By.name("q")).sendKeys("Mobile",Keys.ENTER);
		
		String exp_title="Mobile- Buy Products Online at Best Price in India - All Categories | Flipkart.com";
		String act_title=w.getTitle();
		
	//	soft assertion
		SoftAssert soft=new SoftAssert();
		soft.assertEquals(act_title, exp_title);
		w.navigate().back();
		String homepage_exptitle="Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!";
		String homepage_acttitle=w.getTitle();
		
		soft.assertEquals(homepage_acttitle, homepage_exptitle);
		soft.assertAll();
		
	}


}
