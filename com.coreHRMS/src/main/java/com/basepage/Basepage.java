package com.basepage;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.microsoft.playwright.Page;
import com.utils.CommonUtils;
public class Basepage {
	public Page page;
	@BeforeTest
	public void setup()  {
		
		CommonUtils.readPropertiesfile();
		CommonUtils.startbrowser();
		
	}
	
	@AfterTest
	public void tearDown() {
		//page.close();
	
    }
}
