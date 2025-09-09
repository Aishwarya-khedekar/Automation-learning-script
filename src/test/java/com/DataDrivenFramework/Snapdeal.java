package com.DataDrivenFramework;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Snapdeal {

	public static void main(String[] args) throws Exception
	{
		WebDriver w=new ChromeDriver();
		w.get("https://www.snapdeal.com/");
 w.manage().window().maximize();
 SnapdealRepo repo = new SnapdealRepo(w);
 repo.enterSearch("kitchen product");
 Thread.sleep(2000);
 repo.clearSearchData();
 repo.selectProduct();
 String parent =w.getWindowHandle();
 Set<String> child=w.getWindowHandles();
 for (String c : child) {
	 if (!c.equals(parent)) {
		 w.switchTo().window(c);
		 repo.AddtoCartBtn();
	 }
	
}
 
		
	}

}
