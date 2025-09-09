package com.DataDrivenFramework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwiggyOrderFood {

	public static void main(String[] args) throws Exception {
 WebDriver w=new ChromeDriver();
 w.get("https://www.swiggy.com/restaurants");
 w.manage().window().maximize();
 Thread.sleep(2000);
 SwiggyRepo repo=new SwiggyRepo(w);
 repo.search();
  Thread.sleep(2000);
  
 repo.searchfood("biryani");
 Thread.sleep(2000);
 
 repo.addproduct();
 Thread.sleep(2000);
 
// repo.radio();
// Thread.sleep(2000);

//repo.();
Thread.sleep(2000);

repo.checkbx();
Thread.sleep(2000);


 repo.viewcart();
 Thread.sleep(2000);

	
	
	}

}
