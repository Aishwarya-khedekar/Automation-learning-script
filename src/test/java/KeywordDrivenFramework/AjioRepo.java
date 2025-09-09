package KeywordDrivenFramework;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AjioRepo {
	
	WebDriver w;
	public AjioRepo(WebDriver wd){
		PageFactory.initElements(wd, this);
		w = wd;}

		
		
		//Elements
		//@FindBy (css = "div[id=\"closeBtn\"]")
		//private WebDriver Popup;
	
		@FindBy (css = "input[placeholder=\"Search AJIO\"]")
		private  WebElement search;
		
		
		@FindBy(css = "img[class=\"rilrtl-lazy-img  rilrtl-lazy-img-loaded\"]")
		private WebElement Product;
		
		@FindBy(css = "img[class=\"swatch-image swatch-image-selected\"]")
		private WebElement scroll;
		
		@FindBy(css = "div[class=\"circle size-variant-item size-instock selected\"]")
		private WebElement Size;
				
		@FindBy(className ="pdp-addtocart-button")
		private WebElement Addtobag;
		
		@FindBy (className = "btn-cart")
		private WebElement Gotobag;
		
	
		
		//actions
		
//		public void Popup() {
//			Popup.close();
//		}
		
		public void search(String search) {

			this.search.sendKeys(search,Keys.ENTER);
		}
	
		
		public void Clickonproduct() {

			Product.click();
		}
		
		public void ScrollToAddToCart() {
			Actions act = new Actions(w);
			act.scrollToElement(scroll).perform();}

		public void Size () {

			Size.click();
		}
		
		public void Addtobag  () {

			Addtobag.click();
		}
		
		public void  Gotobag  () {

			 Gotobag.click();
		}
		
}
