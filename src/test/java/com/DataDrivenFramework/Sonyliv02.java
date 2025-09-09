package com.DataDrivenFramework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sonyliv02 {

	public static void main(String[] args) throws Exception {
 
		WebDriver wd=new ChromeDriver();
		wd.get("https://www.sonyliv.com/search");
		wd.manage().window().maximize();
		wd.findElement(By.id("searchInputBoxMob")).sendKeys("Shrimad Ramayan");
		Thread.sleep(2000);
		wd.findElement(By.cssSelector("button[class=\"cursor-pointer play-btn\"]")).click();
		Thread.sleep(2000);
		wd.findElement(By.cssSelector("img[class=\"searchIconHeader\"]")).click();
		Thread.sleep(2000);

		wd.findElement(By.id("searchInputBoxMob")).sendKeys("Veer Hanuman - Bolo Bajrang Bali Ki Jai");
		Thread.sleep(2000);
		wd.findElement(By.cssSelector("button[class=\"cursor-pointer play-btn\"]")).click();
		wd.findElement(By.cssSelector("img[class=\"searchIconHeader\"]")).click();
		Thread.sleep(2000);

		
		wd.findElement(By.id("searchInputBoxMob")).sendKeys("Bahubali 2 - The Conclusion");
		Thread.sleep(2000);
		wd.findElement(By.cssSelector("button[class=\"cursor-pointer play-btn\"]")).click();
		Thread.sleep(2000);
		wd.findElement(By.id("searchInputBoxMob")).clear();
		Thread.sleep(2000);
		
		wd.findElement(By.id("searchInputBoxMob")).sendKeys("Taarak Mehta Ka Ooltah Chashmah");
		Thread.sleep(2000);
		wd.findElement(By.cssSelector("button[class=\"cursor-pointer play-btn\"]")).click();
		Thread.sleep(2000);
		wd.findElement(By.id("searchInputBoxMob")).clear();
		Thread.sleep(2000);
		
		
	}

}
