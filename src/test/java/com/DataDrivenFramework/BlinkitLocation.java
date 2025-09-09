package com.DataDrivenFramework;

import java.io.FileInputStream;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BlinkitLocation {

	public static void main(String[] args) throws Exception {
 
		WebDriver wd=new ChromeDriver();
		wd.get("https://blinkit.com/");
		wd.manage().window().maximize();
		FileInputStream fis=new FileInputStream("C:\\Users\\Lab-03-06\\Downloads\\location.xlsx");
		XSSFWorkbook work=new XSSFWorkbook(fis);
		XSSFSheet sheet=work.getSheet("Sheet1");
		for (int i = 1; i < 7; i++) {
			XSSFRow row=sheet.getRow(i);
			XSSFCell location=row.getCell(0);
			XSSFCell add = row.getCell(1);
			Thread.sleep(2000);
//			thane ---> con --> toString --> "thane"
			wd.findElement(By.cssSelector("input[placeholder=\"search delivery location\"]")).sendKeys(location.toString());
			try {
				
				Thread.sleep(2000);
			List<WebElement> addresscontainer =	wd.findElements(By.xpath("//*[@class=\"address-container-v1\"]/div"));
			
			for (WebElement address : addresscontainer) {
				
				if (address.getText().contains(add.toString())) {
					Thread.sleep(2000);
					address.click();
					break;
				}
			}
				wd.findElement(By.xpath("//*[@class=\"LocationBar__Container-sc-x8ezho-6 gcLVHe\"]")).click();
				Thread.sleep(2000);
				} catch (Exception e) {
				wd.findElement(By.cssSelector("input[placeholder=\"search delivery location\"]")).clear();
				System.out.println("test fail on "+location.toString());
			}
			}
		
		wd.quit();
		}
}
