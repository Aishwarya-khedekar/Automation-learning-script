package Cucumber;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import com.DataDrivenFramework.TiraRepo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TiraBeauty {
	WebDriver w;
	TiraRepo repo;
	
	@Given("launch chrome browser.")
	public void launch_chrome_browser() { 
		w=new ChromeDriver();
		repo=new TiraRepo(w);
	}

	@Given("navigate to tirabeauty.com site.")
	public void navigate_to_tirabeauty_com_site() { 
		
		w.get("https://www.tirabeauty.com/");
		w.manage().window().maximize();
	}

	@When("search {string} as a product in element.")
	public void search_as_a_product_in_element(String Product) { 
		repo.search(Product);
	}

	@Then("validate the page title {string} vs actUrl.")
	public void validate_the_page_title_vs_act_url(String ExpUrl) throws Exception { 
		
		Thread.sleep(2000);
		Assert.assertEquals(w.getCurrentUrl(), ExpUrl);
		
	}

}
