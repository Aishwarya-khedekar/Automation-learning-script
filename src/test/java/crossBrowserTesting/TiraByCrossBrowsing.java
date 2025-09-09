package crossBrowserTesting;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.DataDrivenFramework.TiraRepo;

public class TiraByCrossBrowsing {
TiraRepo repo;
WebDriver w;
String ma;
@Parameters ("browser")



@BeforeClass
public void launchBrowser(String browser) throws Exception {
	if (browser.equalsIgnoreCase("Chrome")) {
		w = new ChromeDriver();
		
	} else if (browser.equalsIgnoreCase("Firefox")) {
		w = new FirefoxDriver();
	}
	else if (browser.equalsIgnoreCase("microsoftedge")) {
		w = new EdgeDriver();
	}
	
	repo = new TiraRepo(w);
	w.manage().window().maximize();
	w.get("https://www.tirabeauty.com/");
	repo.search("shampoo");
	Thread.sleep(2000);
}
@BeforeMethod
public void product() throws Exception {
	
	repo.product();
	
	String main=w.getWindowHandle();
	ma=main;
	Set<String>multi=w.getWindowHandles();		
	for (String m : multi) {
		if (!m.equals(main)) {
			w.switchTo().window(m);		
		} 	
	}	
}
@Test(priority = 1)
public void changeLoc() throws Exception {
	Thread.sleep(2000);
	repo.Changepincode();
	Thread.sleep(2000);
	repo.pincode();
	Thread.sleep(2000);
	repo.pincode("400063");
	Thread.sleep(2000);
	repo.check();
	Thread.sleep(2000);
	repo.confirmBtn();	
}

@Test(priority = 2)
public void AddToCart() throws Exception {
	Thread.sleep(2000);
	repo.addtobag();
}

@Test(priority = 3,dependsOnMethods = "AddToCart")
public void increaseQuantity() throws Exception {
	Thread.sleep(2000);
	repo.increase();
}

@Test(priority = 4,dependsOnMethods = "AddToCart")
public void decreaseQuantity() throws Exception {
	Thread.sleep(2000);
	repo.decrease();
}

@Test(priority = 5)
public void share() throws Exception{
	Thread.sleep(2000);
	repo.Share();
}

@Test(priority = 6)
public void wishlist() throws Exception {
	Thread.sleep(2000);
	repo.wishlist();
}

@AfterMethod
public void closeTab() throws Exception {
	Thread.sleep(2000);
	w.close();
	Thread.sleep(2000);
	w.switchTo().window(ma);
	
	
}

@AfterClass
public void QuitBrowser() {
	
	
	w.quit();
}

}