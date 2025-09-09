package KeywordDrivenFramework;

import java.awt.Window;
import java.util.Set;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Product {
	WebDriver w;
	FlipkartRepo repo;
	String ma;
	@BeforeClass//one time
	public void launchbrowser() throws Exception {
		w=new ChromeDriver();
		Thread.sleep(2000);	
		w.get("https://www.flipkart.com/");
		w.manage().window().maximize();
	}

	@BeforeMethod//@test again execute everytime
	public void selectproduct() throws Exception {
		repo=new FlipkartRepo(w);
		repo.search("mobile");
		repo.product();
		Thread.sleep(2000);
		String main=w.getWindowHandle();
		ma=main;
		Set<String>multi=w.getWindowHandles();		
		for (String m : multi) {
			if (!m.equals(main)) {
				w.switchTo().window(m);
				
			} 
			
	
		}
		
		
		
		
	}
	
@Test(priority=1)
	
	public void AddtoCart() throws Exception {
		Thread.sleep(2000);
		repo.addtocart();
		Thread.sleep(2000);
			
		
	}
@Test(priority=2)
public void BuyNow() throws Exception {
	Thread.sleep(2000);
	repo.BuyNow();
	Thread.sleep(2000);
		
	
}

@Test(priority=3)
public void colour2 () throws Exception {
	Thread.sleep(2000);
	repo.Colour2();
	
	
}

@AfterMethod//post condition-->mltiple time after every @test

public void TabCloseAndSwitch() throws Exception {
	Thread.sleep(2000);
w.close();
w.switchTo().window(ma);
w.navigate().back();
	
}

	@AfterClass//post condition--->one time
	public void quit() {
		w.quit();
	}
}
