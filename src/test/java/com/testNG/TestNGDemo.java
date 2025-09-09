package com.testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestNGDemo {
	@Test (invocationCount = 3, enabled = false)//test condition

	public void facebook() {
		WebDriver w=new ChromeDriver();
		w.get("https://www.facebook.com/");
		w.findElement(By.id("email")).sendKeys("aishutester@gmail.com");
				
	}
	
	@Test
	public void google() {
		WebDriver w=new ChromeDriver();
		w.get("https://www.google.com/");
		w.findElement(By.id("APjFqb")).sendKeys("books",Keys.ENTER);
	}
	
}
