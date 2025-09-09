package com.testNG;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.DataDrivenFramework.MyntraRepo;

import KeywordDrivenFramework.ScreenerRepo;



public class Screener {
	
	WebDriver w;
	ScreenerRepo repo ;
	String ma;
	

@BeforeClass
public void NavigateScreener()throws Exception{
	w=new ChromeDriver();
	Thread.sleep(2000);	
	w.get("https://www.screener.in/");
	w.manage().window().maximize();
	Thread.sleep(2000);
	 repo=new ScreenerRepo(w);
	repo.Search("TCS");
	Thread.sleep(2000);

	
}
@Test(priority = 1)
public void TCSpage() throws Exception {
	Thread.sleep(2000);
	repo.Follow();
	Thread.sleep(2000);
	w.navigate().back();
	Thread.sleep(2000);
	repo.TCSCom();
	Thread.sleep(2000);
	String main=w.getWindowHandle();
	ma=main;
	Set<String>multi=w.getWindowHandles();		
	for (String m : multi) {
		if (!m.equals(main)) {
			w.switchTo().window(m);
			
		} 
		
	}
	w.close();
	w.switchTo().window(main);
}


@Test(priority=2)

public void Bse() throws Exception {
	repo.BSE();
	 Thread.sleep(2000);
	 String main=w.getWindowHandle();
		ma=main;
		Set<String>multi=w.getWindowHandles();		
		for (String m : multi) {
			if (!m.equals(main)) {
				w.switchTo().window(m);
				
				
			} 
			
		}
		w.close();
		w.switchTo().window(main);

	
}
@Test(priority=3)

public void Nse() throws Exception {
	repo.NSE();
	 Thread.sleep(2000);
	 
	 String main=w.getWindowHandle();
		ma=main;
		Set<String>multi=w.getWindowHandles();		
		for (String m : multi) {
			if (!m.equals(main)) {
				w.switchTo().window(m);
				
			} 
			
		}
		w.close();
		w.switchTo().window(main);

	
}
@Test(priority=4)

public void Ratiotbl() throws Exception {
	repo.Ratio("profit growth");

	 Thread.sleep(2000);
	 w.navigate().back();
	 Thread.sleep(2000);
	 repo.EditRatio();
	 Thread.sleep(2000);
	 w.navigate().back();
	 Thread.sleep(2000);
	repo.MonthAndYear("1M");
	 Thread.sleep(2000);
	 repo.MonthAndYear("6M");
	 Thread.sleep(2000);
	 repo.MonthAndYear("1Yr");
	 Thread.sleep(2000);
	 repo.MonthAndYear("3Yr");
	 Thread.sleep(2000);
	 repo.MonthAndYear("5Yr");
	 Thread.sleep(2000);
	 repo.MonthAndYear("10Yr");
	 Thread.sleep(2000);
	 repo.MonthAndYear("Max");
	
	 Thread.sleep(2000);
	 repo.PriceOnNSE();
	 Thread.sleep(2000);

	
}
@AfterClass

public void close() {
	w.quit();
}

}
