package com.DataDrivenFramework;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TiraShopping {

	public static void main(String[] args) throws Exception {
 WebDriver w=new ChromeDriver();
 w.get("https://www.tirabeauty.com/");
 w.manage().window().maximize();
 Thread.sleep(2000);
 TiraRepo repo=new TiraRepo(w);
 repo.search("moisturizer");
 Thread.sleep(2000);
 repo.product();
 
		String mainwindow=w.getWindowHandle();
		Set<String>multiwindow=w.getWindowHandles();	
		System.out.println(mainwindow);
	
		for (String mw:multiwindow) {
			if(!mainwindow.equals(mw)) {
				
			w.switchTo().window(mw);
			 Thread.sleep(2000);
			 repo.addtobag();
			 Thread.sleep(2000);
              repo.cart();
			}
			
			
			}
	}

}
