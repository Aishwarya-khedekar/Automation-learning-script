package com.DataDrivenFramework;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class SnapdealRepo {
	WebDriver w;
	public SnapdealRepo(WebDriver wd)
	{
		w=wd;
		
	}
	//elements
	private By search=By.id("inputValEnter");
	private By product=By.cssSelector("a[class=\"dp-widget-link hashAdded\"]");
	private By AddToCart=By.id("add-cart-button-id");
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
	public void AddtoCartBtn() {
		w.findElement(AddToCart).click();
			}
	
	
}
