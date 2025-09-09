package com.DataDrivenFramework;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwiggyRepo {
	public SwiggyRepo(WebDriver wd) {
		
		PageFactory.initElements(wd, this);} 
	
	
	
	//elements
	@FindBy(linkText="Search")
	private WebElement search;
	
	@FindBy(css ="input[placeholder=\"Search for restaurants and food\"]")
	private WebElement searchfood;
	
	@FindBy(xpath ="/html/body/div[1]/div[1]/div/div[2]/div/div/div[4]/div[1]/div/div[2]/div/div[2]/div/div/div/div/div/button[2]")
	private WebElement addproduct;
	
	@FindBy(css = "svg[class=\"sc-dcJsrY bExgxb\"]")
	private WebElement check1;
	
	
	@FindBy(css = "button[class=\"sc-koXPp pChtz sc-kExHts gfVtOa\"]")
	private WebElement additemtocart;
	
	@FindBy(className ="custom-checkbox")
	private WebElement checkbx;
	
 @FindBy(css = "button[data-cy=\"customize-footer-add-button\"]")
 private WebElement viewcart;
		
	
	//Set of actions
	
	public void search() {
	this.search.click(); }
	
	
	public void searchfood(String search) {
		this.searchfood.sendKeys(search,Keys.ENTER);
		
	}
	
	public void addproduct() {
		addproduct.click();
		
	}
	
	public void check1() {
		check1.click();
	}
	
	public void additemtocart() {
		additemtocart.click();
		
	}
	
	public void checkbx() {
		checkbx.click();
	}
	
	
	public void viewcart() {
		viewcart.click();
				
	}
	
	}


