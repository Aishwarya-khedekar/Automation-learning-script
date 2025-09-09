package KeywordDrivenFramework;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FlipkartRepo {
	WebDriver w;
	public FlipkartRepo(WebDriver wd){
		PageFactory.initElements(wd, this);
		w = wd;

	}
	//Elements

	@FindBy (name="q")
	private WebElement search;

	@FindBy(className ="rPDeLR")
	private WebElement watchforwomen;

	@FindBy(className ="CGtC98")
	private WebElement smartphone;

	@FindBy(className ="rPDeLR")
	private WebElement smartwatch;

	@FindBy(css = "button[class=\"QqFHMw vslbG+ In9uk2\"]")
	private  WebElement addtocart;

	@FindBy(className = "AJr9O1")
	private WebElement scroll;
	
	@FindBy(css = "button[class=\"QqFHMw vslbG+ _3Yl67G _7Pd1Fp\"]")
	private  WebElement BuyNow;
	
	@FindBy(xpath = "//*[@class=\"OYP50x\"]/div[1]/div[1]/div[1]/ul/li[2]/a")
	private WebElement colour2;
	//set of actions

	public void search(String search) {

		this.search.sendKeys(search,Keys.ENTER);
	}

	public void search() {
		search.sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE);
	}


	public void product(){
		try {
			watchforwomen.click();

		} catch (Exception e) {
			try {
				smartphone.click();
			} catch (Exception e2) {
				smartwatch.click();

			}
		}

	}
	public void addtocart() {
		addtocart.click();
	}

	public void ScrollToAddToCart() {
		Actions act = new Actions(w);
		act.scrollToElement(scroll).perform();

	}
	
	public void BuyNow() {
		BuyNow.click();
	}

	
	
	public void Colour2() {
		colour2.click();
	}
	

}

