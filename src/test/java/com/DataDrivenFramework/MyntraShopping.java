package com.DataDrivenFramework;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyntraShopping {

	public static void main(String[] args) throws Exception {
		WebDriver w=new ChromeDriver();
		w.get("https://www.myntra.com/");
 w.manage().window().maximize();
 MyntraRepo repo = new MyntraRepo(w);
 repo.enterSearch("watch");
 Thread.sleep(2000);
 repo.Product();
 Thread.sleep(2000);
 String parent =w.getWindowHandle();
 Set<String> child=w.getWindowHandles();
 for (String c : child) {
	 if (!c.equals(parent)) {
		 w.switchTo().window(c);
		 repo.Addtobag();
		 Thread.sleep(2000);
		 repo.Wishlist();
		 w.navigate().back();
		 Thread.sleep(2000);
		 repo.PinCode(c);
		 Thread.sleep(2000);
         repo.Pincheck();
         
		 repo.Eligiblelink();
		 
		 repo.Terms$Conditions();
		 		 
	 }
	
}
 
		
	}

}