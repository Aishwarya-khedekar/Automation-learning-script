package KeywordDrivenFramework;


import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ScreenerRepo {
	public ScreenerRepo(WebDriver wd){
		PageFactory.initElements(wd, this);	
		}
	//Elements
	
	@FindBy (css = "input[type=\"search\"]")
	private  List<WebElement> Search;
	
	@FindBy(css = "button[class=\"button-primary \"]")
	private WebElement Follow;
	
	
	@FindBy(linkText = "tcs.com")
	private WebElement TCS;
	
	@FindBy(css = "span[class=\"ink-700 upper\"]")
	private WebElement BSE;

	@FindBy(linkText = "NSE: TCS")
	private WebElement NSE;
	
	@FindBy(id = "quick-ratio-search")
	private WebElement RatioTableSearch;
	
	@FindBy(css = "a[class=\"smaller\"]")
	private WebElement EditRatio;
	
	@FindBy(xpath = "//*[@id=\"company-chart-days\"]/button")
	private List<WebElement> years;
	
	@FindBy(css = "input[class=\"chart-checkbox\"]")
	private WebElement PriceOnNSE;
	
	
	
	public void Search(String search) {

		//this.Search.sendKeys(search,Keys.ENTER);
		
		for (WebElement s : this.Search) {
			try {
				s.sendKeys("TCS");
				Thread.sleep(500);
				s.sendKeys(Keys.ENTER);
				break;
			} catch (Exception e) {
				
			}
		}
	}

	public void Follow() {

		Follow.click();
	}
	
	public void TCSCom() {

		TCS.click();
	}
	
	public void BSE() {

		BSE.click();
	}
	
	public void NSE() {

		NSE.click();
	}
	
	public void Ratio(String ratio) throws Exception {

		this.RatioTableSearch.sendKeys(ratio);
		Thread.sleep(500);
		this.RatioTableSearch.sendKeys(Keys.ENTER);
	}
	
	public void EditRatio() {

		EditRatio.click();
	}
	
	public void MonthAndYear(String monthAndYear) {
		
		for (WebElement y : years) {
			if (y.getText().equalsIgnoreCase(monthAndYear)) {
				y.click();
				break;
			}
		}
		
		
	}
	
	public void PriceOnNSE() {

		PriceOnNSE.click();
		}
	
	
	
}
