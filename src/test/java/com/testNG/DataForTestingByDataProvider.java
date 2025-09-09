package com.testNG;

import org.testng.annotations.DataProvider;

public class DataForTestingByDataProvider {
	@DataProvider
	public String[] search() {
		
		String[] data=new String[6];
		
		
		data[0]="mobile";
		data[1]="ac";
		data[2]="smartwatch";
		data[3]="tv";
		data[4]="sunglasses";
		data[5]="hometheater";
		
		
		return data;
		
	}
	

}
