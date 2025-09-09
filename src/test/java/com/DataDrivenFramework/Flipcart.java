package com.DataDrivenFramework;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Set;

import org.apache.poi.xssf.binary.XSSFBCommentsTable;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Flipcart {

	public static void main(String[] args) throws Exception {
 
		WebDriver wd=new ChromeDriver();
		wd.get("https://www.flipkart.com/");
		FileInputStream fis=new FileInputStream("C:\\Users\\Lab-03-06\\Downloads\\spreadsheet.xlsx");
	XSSFWorkbook work=new XSSFWorkbook(fis);
	XSSFSheet sheet=work.getSheet("Sheet1");
	for(int i=1; i<=5;i++) {
		XSSFRow row=sheet.getRow(i);
				XSSFCell product=row.getCell(0);
				wd.findElement(By.name("q")).sendKeys(product.toString(),Keys.ENTER);
				wd.navigate().refresh();
				try {
					Thread.sleep(5000);
					wd.findElement(By.className("CGtC98")).click();
				}
				catch(Exception e) {
					Thread.sleep(5000);
wd.findElement(By.className("VJA3rP")).click();
				}
				String parent =wd.getWindowHandle();
				Set<String> child=wd.getWindowHandles();
				for(String c : child) {
					if(!c.equalsIgnoreCase(parent)) {
						wd.switchTo().window(c);
						wd.navigate().refresh();
						WebElement addtocart=wd.findElement(By.cssSelector("button[class=\"QqFHMw vslbG+ In9uk2\"]"));
						Actions act=new Actions(wd);
						act.moveToElement(addtocart).click().perform();
						Thread.sleep(5000);
wd.close();
wd.switchTo().window(parent);

					}
					
					
				}
					wd.findElement(By.name("q")).sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE);
					Thread.sleep(5000);
wd.findElement(By.name("q")).sendKeys(Keys.BACK_SPACE);

				}
					
				}
		
	
		
		
	}


