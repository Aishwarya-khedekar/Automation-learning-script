package KeywordDrivenFramework;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Set;

import org.apache.poi.ss.formula.atp.Switch;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkartshopping {

	public static void main(String[] args) throws Exception {
 WebDriver w=new ChromeDriver();
 w.get("https://www.flipkart.com/");
		w.manage().window().maximize();
		
		FlipkartRepo repo=new FlipkartRepo(w);
		FileInputStream fis=new FileInputStream("C:\\Users\\Lab-03-06\\Downloads\\FlipkartTestStep.xlsx");
		XSSFWorkbook work=new XSSFWorkbook(fis);
		XSSFSheet sheet=work.getSheet("Sheet1");
		for (int i = 1; i <=3; i++) {
			XSSFRow row=sheet.getRow(i);
			XSSFCell FlipkartTestStep=row.getCell(0);
		switch (FlipkartTestStep.toString()) {
		case "search":
			Thread.sleep(2000);
			repo.search("watch for women");
			break;
			
		case "click on product":
		Thread.sleep(2000);
		repo.product();
		break;
		
		case "add to cart":
			String main=w.getWindowHandle();
			Set<String>multi=w.getWindowHandles();
			for (String m:multi) {
				if(!m.equals(main)) {
					w.switchTo().window(m);
					Thread.sleep(2000);
					repo.ScrollToAddToCart();
					Thread.sleep(2000);
					repo.addtocart();
					Thread.sleep(2000);

					w.close();
					w.switchTo().window(main);
				}
				
			}
			
			break;
			
			default: 
				System.out.println("match not found "+FlipkartTestStep);
			
			break;
			
			
			
		}
			
			
		}
		
		
		
	}

}
