package com.DataDrivenFramework;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class MyntraRepo {
	WebDriver w;
	public MyntraRepo(WebDriver wd)
	{
		w=wd;
		
	}
	
	//elements
		private By search=By.cssSelector("input[class=\"desktop-searchBar\"]");
		private By product=By.cssSelector("img[class=\"img-responsive\"]");
	 private By addtobag=By.xpath("/html/body/div[2]/div/div[1]/main/div[2]/div[2]/div[2]/div[2]/div/div[1]");
	 private By wishlist=By.cssSelector("div.pdp-add-to-wishlist.pdp-button.pdp-add-to-wishlist.pdp-button.pdp-flex.pdp-center");
	 private By pincodecode=By.cssSelector("input[class=\"pincode-code\"]");
	 private By check=By.cssSelector("input[class=\"pincode-check pincode-button\"]");
	private By eligiblelink=By.cssSelector("a[href=\"https://www.myntra.com/online-fashion-store\"]");	
	private By terms$condition=By.cssSelector("a[href=\"https://www.myntra.com/shop/idfcoffer\"]");
		//actions
		public void enterSearch(String searchData) {
			w.findElement(search).sendKeys(searchData,Keys.ENTER);
		}
		
public void Product() {
	w.findElement(product).click();
			
		}

public void Addtobag() {
	w.findElement(addtobag).click();
			
		}

public void Wishlist() {
	w.findElement(wishlist).click();
			
		}
		
public void PinCode(String pin) {
	w.findElement(pincodecode).sendKeys("415709");
			
		}
public void Pincheck() {
	w.findElement(check).click();;
			
		}

public void Eligiblelink() {
	w.findElement(eligiblelink).click();;
			
		}

public void Terms$Conditions() {
	w.findElement(terms$condition).click();;
			
		}

}


