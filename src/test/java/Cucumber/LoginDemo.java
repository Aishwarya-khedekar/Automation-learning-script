package Cucumber;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginDemo {
	WebDriver w;

	@Given("launch chrome")
	public void launch_chrome() {
	     w=new ChromeDriver();
	}

	@Given("navigate to practicetestautomation site.")
	public void navigate_to_practicetestautomation_site() {
		w.get("https://practicetestautomation.com/practice-test-login/");
		w.manage().window().maximize();
		
	    }

	@When("enter username {string} into username field")
	public void enter_username_into_username_field(String username) {
		w.findElement(By.id("username")).sendKeys(username);
	     }

	@When("enter pass {string} into pass field")
	public void enter_pass_into_pass_field(String password) { 
		w.findElement(By.id("password")).sendKeys(password);
	}

	@When("click on submit button")
	public void click_on_submit_button() { 
		w.findElement(By.id("submit")).click();
	}

	@Then("validate {string} present in webelement.")
	public void validate_logged_in_successfully_done(String ExpElement) { 
		Assert.assertEquals(w.findElement(By.cssSelector("h1[class=\"post-title\"]")).getText(), ExpElement);
		
	}
	
	
	@Then("click on logout button")
	public void click_on_logout_button() {
	     w.findElement(By.linkText("Log out")).click();
	}
	

	@Then("close browser")
	public void close_browser() { 
		w.quit();
	}
	
	
}
