package com.DataDrivenFramework;

import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Proton_me {

	public static void main(String[] args) throws Exception {
 
		WebDriver wd=new ChromeDriver();
		wd.get("https://proton.me/mail");
		wd.manage().window().maximize();
		wd.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		wd.findElement(By.linkText("Sign in")).click();
		FileInputStream fis=new FileInputStream("C:\\Users\\Lab-03-06\\Downloads\\proton.xlsx");
		XSSFWorkbook work=new XSSFWorkbook(fis);
		XSSFSheet sheet=work.getSheet("Sheet1");
		for (int i=1; i<5;i++) {
			XSSFRow row=sheet.getRow(i);
			XSSFCell email=row.getCell(0);
			XSSFCell pass=row.getCell(1);
			DataFormatter dt=new DataFormatter();
			wd.findElement(By.id("username")).sendKeys(email.toString());
			wd.findElement(By.id("password")).sendKeys(dt.formatCellValue(pass));
			Thread.sleep(2000);
			wd.findElement(By.id("staySignedIn")).click();
			wd.findElement(By.cssSelector("button[type=\"submit\"]")).click();
			Thread.sleep(2000);
try {
	wd.findElement(By.cssSelector("button[data-testid=\"heading:userdropdown\"]")).click();
	Thread.sleep(2000);
wd.findElement(By.xpath("//*[@id=\"dropdown-18\"]/div[2]/div/div[2]/button")).click();
	wd.findElement(By.xpath("/html/body/div[4]/dialog/div/div[3]/div/button[1]")).click();
}
catch(Exception e) {
	wd.findElement(By.id("username")).sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE);
	Thread.sleep(2000);

	wd.findElement(By.id("password")).sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE);	
}
			
		}
			
		
		wd.quit();
		
		
	}

}
