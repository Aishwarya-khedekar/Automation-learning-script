package com.testNG;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScreenerDemo {

	public static void main(String[] args) throws Exception {
		
		WebDriver w = new ChromeDriver();
		
		w.manage().window().maximize();
		w.get("https://www.screener.in/");
		Thread.sleep(2000);
	List<WebElement> search = w.findElements(By.cssSelector("input[type=\"search\"]"));
		
		for (WebElement s : search) {
			try {
				s.sendKeys("TCS");
				Thread.sleep(500);
				s.sendKeys(Keys.ENTER);
				Thread.sleep(500);
				w.findElement(By.cssSelector("button[class=\"button-primary \"]")).click();
				
				break;
			} catch (Exception e) {
				
			}
		}
		
		

	}

}
