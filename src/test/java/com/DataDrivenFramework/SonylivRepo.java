package com.DataDrivenFramework;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class SonylivRepo {

	WebDriver w;
	public SonylivRepo(WebDriver wd)
	{
		w=wd;
		
	}
	//elements
	private By searchbtn = By.cssSelector("img[title=\"Search Icon\"]");
	private By search=By.id("searchInputBoxMob") ;
	private By play=By.cssSelector("button[class=\"cursor-pointer play-btn\"]");
	private By confirmPlay = By.cssSelector("button[class=\"revamp-watchFree center\"]");
	private By research=(By.cssSelector("img[class=\"searchIconHeader\"]"));
	//set of actions
	
	public void Searchbtn() {
		WebElement S = w.findElement(searchbtn);
		Actions act = new Actions(w);
		act.moveToElement(S).click().perform();
		
	}
	
	public void enterSearch(String searchData) {
		w.findElement(search).sendKeys(searchData,Keys.ENTER);
	}
	
	public void playbutton() throws Exception {
		Thread.sleep(2000);
		w.findElement(play).click();

	}
	
	public void confirmPlay() {
		w.findElement(confirmPlay).click();
	}
	
	
	public void reSearch(String searchData) {
		w.findElement(research).click();
	}
	
		
	}

