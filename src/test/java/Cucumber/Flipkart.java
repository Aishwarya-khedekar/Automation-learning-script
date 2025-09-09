package Cucumber;

import static org.testng.Assert.assertEquals;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import KeywordDrivenFramework.FlipkartRepo;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Flipkart {
WebDriver w;
FlipkartRepo repo;
	@Given("User should launch chrome browser")
	public void user_should_launch_chrome_browser() {
	    w=new ChromeDriver();
	    repo=new FlipkartRepo(w);
	}

	@Given("User should navigate to flipkart.com")
	public void user_should_navigate_to_flipkart_com() {
		w.get("https://www.flipkart.com/");
	    w.manage().window().maximize();
	}

	@Given("User should search {string} as product")
	public void user_should_search_as_product(String string) {
		repo.search(string);
	}

	@Given("User should click on {string}")
	public void user_should_click_on(String string) {
	      repo.product();
String main=w.getWindowHandle();
Set<String> multi=w.getWindowHandles();
	    for (String m : multi) {
	    	if (!m.equals(main)) {
	    		w.switchTo().window(m);
				
			} 
			
		}
	     
	}

	@When("user click on add to cart")
	public void user_click_on_add_to_cart() {
	    repo.addtocart();
	}

	@Then("user should redirected to viewcart page And validate use has been redirected to the page with pageTitle.")
	public void user_should_redirected_to_viewcart_page_and_validate_use_has_been_redirected_to_the_page_with_page_title() throws Exception {
	  Thread.sleep(1000);
		assertEquals(w.getTitle(), "Shopping Cart | Flipkart.com");
	    w.quit();
	}

	
}
