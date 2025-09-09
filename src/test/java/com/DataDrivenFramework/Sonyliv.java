package com.DataDrivenFramework;

import java.io.FileInputStream;
import java.util.Set;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sonyliv {

	public static void main(String[] args) throws Exception{

		WebDriver wd=new ChromeDriver();
		wd.get("https://www.sonyliv.com");
		wd.manage().window().maximize();
				FileInputStream fis=new FileInputStream("C:\\Users\\Lab-03-06\\Downloads\\Sonyliv.xlsx");
		XSSFWorkbook work=new XSSFWorkbook(fis);
		XSSFSheet sheet=work.getSheet("Sheet1");
		for (int i = 1; i <7; i++) {
			XSSFRow row=sheet.getRow(i);
			XSSFCell movies=row.getCell(0);
			
			
		
			SonylivRepo repo = new SonylivRepo(wd);
			Thread.sleep(2000);
			repo.Searchbtn();
			Thread.sleep(2000);
			
			repo.enterSearch(movies.toString());
			Thread.sleep(2000);
			repo.playbutton();
			Thread.sleep(2000);
			repo.confirmPlay();
			
			
			
			 
		}
	}
}
			 
			 
			 
	
