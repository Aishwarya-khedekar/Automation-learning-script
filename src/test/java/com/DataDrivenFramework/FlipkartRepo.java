package com.DataDrivenFramework;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class FlipkartRepo {

	WebDriver w;
	public FlipkartRepo(WebDriver wd) {
		w=wd;
	}
	
	//elements
	private By search=By.name("q");
	private By product=By.className("rPDeLR");
	private By AddToCart=By.cssSelector("button[class=\"QqFHMw vslbG+ In9uk2\"]");
	private By scrolling = By.cssSelector("img[class=\"xTaogf _3iTqAS\"]");
	
	//set of actions
		public void enterSearch(String searchData) {
			w.findElement(search).sendKeys(searchData,Keys.ENTER);
		}
		public void clearSearchData() {
			w.findElement(search).clear();
				
		}
		public void selectProduct() {
			w.findElement(product).click();
			
		}
		public void AddtoCartBtn() throws Exception {
			WebElement s = w.findElement(AddToCart);
		Actions act = new Actions(w);
		WebElement scroll = w.findElement(scrolling);
		act.scrollToElement(scroll).perform();
		Thread.sleep(2000);
		act.moveToElement(s).click().perform();
				}
}
