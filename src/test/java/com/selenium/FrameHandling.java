package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandling {

	public static void main(String[] args) throws Exception {
		
		WebDriver w=new ChromeDriver();
		w.get("https://docs.oracle.com/javase/8/docs/api/index.html");
		w.manage().window().maximize();
		Thread.sleep(2000);
		w.switchTo().frame(w.findElement(By.name("packageListFrame")));
		Thread.sleep(2000);
		w.findElement(By.linkText("java.awt.color")).click();
		Thread.sleep(2000);
		w.switchTo().parentFrame();
		Thread.sleep(2000);
		w.switchTo().frame(w.findElement(By.name("packageFrame")));
		Thread.sleep(2000);
		w.findElement(By.linkText("ICC_ColorSpace")).click();
		Thread.sleep(2000);
		w.switchTo().parentFrame();

	}

}
