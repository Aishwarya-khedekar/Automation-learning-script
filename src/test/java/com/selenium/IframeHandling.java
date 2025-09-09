package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class IframeHandling {

	public static void main(String[] args) throws Exception {
		WebDriver w=new ChromeDriver();
		w.get("https://rahulshettyacademy.com/AutomationPractice/");
		w.manage().window().maximize();
		Thread.sleep(2000);

		w.switchTo().frame(w.findElement(By.id("courses-iframe")));
		Thread.sleep(2000);
		w.findElement(By.linkText("Mentorship")).click();
		Thread.sleep(2000);
		w.switchTo().parentFrame();
		
		w.switchTo().frame(w.findElement(By.id("courses-iframe")));
		Thread.sleep(2000);
		w.findElement(By.cssSelector("button[class=\"btn btn-lg btn-teal btn-mw-150 border-radius-50 mentorshipJoinBtn\"]")).click();
		w.switchTo().parentFrame();

		
	}

}
