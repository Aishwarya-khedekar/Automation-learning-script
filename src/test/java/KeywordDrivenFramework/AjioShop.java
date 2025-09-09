package KeywordDrivenFramework;

import java.io.FileInputStream;
import java.util.Set;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AjioShop {

	public static void main(String[] args) throws Exception {
		 
		WebDriver w=new ChromeDriver();
		w.get("https://www.ajio.com/");
		w.manage().window().maximize();
		AjioRepo repo=new AjioRepo(w);
 		FileInputStream fis=new FileInputStream("C:\\Users\\Lab-03-06\\Downloads\\AjioTestStep.xlsx");
		XSSFWorkbook work=new XSSFWorkbook(fis);
		XSSFSheet sheet=work.getSheet("Sheet1");
		for (int i = 1; i <=5; i++) {
			XSSFRow row=sheet.getRow(i);
			XSSFCell AjioTestStep=row.getCell(0);
			switch (AjioTestStep.toString()) {
			case "search":
				Thread.sleep(2000);
				repo.search("kurta");
				break;
				
			
			case "click on product":
			Thread.sleep(2000);
			repo.Clickonproduct();
			break;
			
			case"size":
				Thread.sleep(2000);
				String main=w.getWindowHandle();
				Set<String>multi=w.getWindowHandles();
				for (String m:multi) {
					if(!m.equals(main)) {
						w.switchTo().window(m);
						Thread.sleep(2000);
						repo.ScrollToAddToCart();
						Thread.sleep(2000);
						repo.Size();
						Thread.sleep(2000);
						repo.Addtobag();
						Thread.sleep(2000);
		 repo.Gotobag();
			
					}
					
				}
				
				break;
				
				default: 
					System.out.println("match not found "+AjioTestStep);
				
				break;
				
				
				
			}
			
		}



			}

		}

