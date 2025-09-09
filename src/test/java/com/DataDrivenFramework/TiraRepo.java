package com.DataDrivenFramework;

import java.awt.RenderingHints.Key;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TiraRepo {

	public TiraRepo(WebDriver wd) {
		PageFactory.initElements(wd, this);} 
	
	//element
	@FindBy(id="search")
	private WebElement search;
	@FindBy(css="a[class=\"product-wrap\"]")
	private WebElement product;
	@FindBy(css="button[class=\"custom-btn primary lg no-tap-highlight\"]")
	private WebElement addtobag;
	
	@FindBy(css="button[class=\"custom-btn secondary lg no-tap-highlight\"]")
	private WebElement wishlist;
	
	@FindBy(css="img[title=\"Cart\"]")
	private WebElement cart;
	
	@FindBy(css = "button[class=\"custom-btn checkout-button primary lg no-tap-highlight\"]")
	private WebElement checkout;
	
	@FindBy(css = "div[class=\"change-pincode\"]")
	private WebElement change;
	
	@FindBy(css = "input[class=\"common-input pincode-input\"]")
	private WebElement pincode;
	
	@FindBy(css = "button[class=\"custom-btn button bold-sm primary lg no-tap-highlight\"]")
	private WebElement check;
	
	@FindBy(css = "button[class=\"custom-btn confirm-button primary lg no-tap-highlight\"]")
	private WebElement confirm;
	
	@FindBy(xpath = "//*[@class=\"qty-control\"]/button[2]")
	private WebElement increase;
	
	@FindBy(xpath = "//*[@class=\"qty-control\"]/button[1]")
	private WebElement decrease;
	
	@FindBy(xpath = "//*[@class=\"product-share-fav-container\"]/div")
	private WebElement share;
	
	//Set of actions
	
	public void search(String search) {

		this.search.sendKeys(search,Keys.ENTER);
	}
//	public void searchfood() {
//		search.clear();
//		
//	}
	
	public void product() {
		product.click();
	}
	public void addtobag() {
		addtobag.click();
		
}
	
	public void wishlist() {
		wishlist.click();
		
	}
	
	public void cart() {
		cart.click();
		
}
	
	public void checkout() {
		checkout.click();
		
	}
	
	public void Changepincode() {
		change.click();
	}
	
	public void pincode() {
		pincode.clear();
	}
	
	public void pincode(String pincode) {
		this.pincode.sendKeys(pincode);
	}
	
	public void check() {
		check.click();
	}
	
	public void confirmBtn() {
		confirm.click();
	}
	
	public void increase() {
		increase.click();
	}
	public void decrease() {
		decrease.click();
	}
	public void Share() {
		share.click();
	}
	
}
