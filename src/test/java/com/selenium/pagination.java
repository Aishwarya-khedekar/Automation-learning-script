package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class pagination {

	public static void main(String[] args) throws Exception {

WebDriver w = new ChromeDriver();
w.manage().window().maximize();
w.get("https://www.flipkart.com/");

w.findElement(By.name("q")).sendKeys("mobile",Keys.ENTER);

int i = 2;

while (true) {
	
	Actions act = new Actions(w);

	WebElement scroll = w.findElement(By.cssSelector("div[class=\"naMJjQ\"]"));

	act.scrollToElement(scroll).perform();
	
	Thread.sleep(2000);

	WebElement next =w.findElement(By.xpath("//*[text()='Next']"));
	
	act.moveToElement(next).click().perform();
}




	}

}
