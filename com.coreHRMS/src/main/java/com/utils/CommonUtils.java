package com.utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Properties;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.pages.Loginpage;
import com.pages.PIMPage;

public class CommonUtils {
	public static Page page;
	public static Playwright playwright;
    public static Browser browser;
	public static Properties config;
    public static FileInputStream fis;
    public static BrowserContext context;
    public static Loginpage loginPage = new Loginpage();
    public static PIMPage pimPage = new PIMPage();
    
	
	public static void readPropertiesfile()
	{
		try {

			 fis = new FileInputStream("C:\\Users\\HP\\eclipse-workspace\\com.coreHRMS\\src\\test\\resource\\config.properties");
			
			config = new Properties();
			
			config.load(fis);
			
		}catch(Exception e)
		{
			TestngUtils.assertFail(e.getMessage());
		}
	}

	
	public static void startbrowser()  
	{
	    String browsername = config.getProperty("browser");
	    
	    switch(browsername.toUpperCase())
	    {
	    case "CHROME":
	    	playwright =  Playwright.create();
	        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
	        break;
	        
	    case "FIREFOX":
	    	playwright =  Playwright.create();
	        browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
	        break;
	        
	    case "EDGE":
	    	playwright =  Playwright.create();
	        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
	        break;    
	        
	     default:
	    	 TestngUtils.assertFail("Invalid browser name");
	    	 
	    }
	    //BrowserContext context = browser.newContext();
	   page = browser.newPage();
	   page.navigate(config.getProperty("url"));
	}
	
	
	
	
	
	
	
	public static void enterValue(String selector,String value)
	{
		try {
			
			findElement(selector).clear();
			findElement(selector).fill(value);
			
		}catch(Exception e)
		{
			TestngUtils.assertFail(e.getMessage());
		}
		
	}
	
	
	
	public static Locator findElement(String selector)
	{
		
		Locator element=null;
		try {
			
	        element = page.locator(selector);
			
		}catch(Exception e)
		{
			TestngUtils.assertFail(e.getMessage());
		}
		return element;
	}
	
	
	
	
	public static void clickElement(String selector)
	{
		try {
			
			findElement(selector).click();
			
			
		}catch(Exception e)
		{
			TestngUtils.assertFail(e.getMessage());
		}
		
	}
	
	
	
	public static void clickElement(FrameLocator frame,String selector)
	{
		try {
			
		 frame.locator(selector).click();
			
			
		}catch(Exception e)
		{
			TestngUtils.assertFail(e.getMessage());
		}
		
	}
	
	
	
	
	
	public static String getElementtext(String selector)
	{
		
		String text=null;
		try {
			
			text = findElement(selector).textContent();
			
		}catch(Exception e)
		{
			TestngUtils.assertFail(e.getMessage());
		}
		return text;
	}
	
	
	
	public static String getElementtext(FrameLocator frame,String selector)
	{
		
		String text=null;
		try {
			
			text = frame.locator(selector).innerText();
					
			
		}catch(Exception e)
		{
			TestngUtils.assertFail(e.getMessage());
		}
		return text;
	}
	
	
	
	
	public static void movetoElement (String selector) {

		try {

		findElement(selector).hover();

		} catch (Exception e) {

		TestngUtils.assertFail(e.getMessage());

		}

	}	
	
	
	
	
	
	public static FrameLocator switchToFrameUsingIdOrName (String selector)
    {

	 FrameLocator element=null;

	 try {

	 element = page.frameLocator (selector);

	 }catch(Exception e)

	 {

		TestngUtils.assertFail (e.getMessage());

	 }

	 return element;

	}
	
	
	
	
	
	public static void enterValue (FrameLocator frame, String selector, String value)

	 {

	 try {

	 frame.locator(selector).fill(value);

	 }catch(Exception e)

	 {

	 TestngUtils.assertFail (e.getMessage());

	 }

	}
	
	
	
	public static void selectDropdwnvalue(FrameLocator frame, String selector, String option)
    {

	 try {

	 frame.locator(selector).selectOption(option);

	 }catch(Exception e)

	 {

	 TestngUtils.assertFail (e.getMessage());

	 }

	}
	
	
	
	public static void isElementchecked(FrameLocator frame, String selector)
    {

	 try {

	 frame.locator(selector).click();
	 //frame.locator(selector).isChecked();

	 }catch(Exception e)

	 {

	 TestngUtils.assertFail (e.getMessage());

	 }

	}
	
	
	
	public static void loginwithmultrec (String sheetname) throws IOException {
		
	 String	excelpath = config.getProperty("excelfilepath");
	
	 FileInputStream fis = new FileInputStream(excelpath);
	 
	 HSSFWorkbook workbook = new HSSFWorkbook(fis);
	 
	 HSSFSheet sheet = workbook.getSheet(sheetname);
	 
	 for(int i=1;i<=sheet.getLastRowNum();i++) {

		 String username = sheet.getRow(i).getCell(1).getStringCellValue().trim();
		 String password = sheet.getRow(i).getCell(2).getStringCellValue().trim();
		 enterValue(loginPage.getUsername(),username);
		 enterValue(loginPage.getPassword(),password);
	     clickElement(loginPage.getLogin());
	     
	     try {
	    	 
	       String welcometext = getElementtext(loginPage.getWelcomepage());
	       
	       if(welcometext.equals("Welcome admin")) {
	    	    sheet.getRow(i).createCell(3).setCellValue("login successful");
	    	    System.out.println("login successful for: " + username);
	    	    clickElement(loginPage.getLogout());
	       }else {
	    	   System.out.println("invalid login  for: " + username);
	       }
	    	 
         }catch(AssertionError e) {
	     sheet.getRow(i).createCell(3).setCellValue("login failed");
 	     System.out.println("login not successful for: " + username);
 	     captureScreenshot(username);
 	    }
	     
	  }
	 FileOutputStream fos = new FileOutputStream(excelpath);
	 workbook.write(fos);
	 fos.close();
	}
	
	
	
	public static void captureScreenshot(String name) {
		try {
	  String	 screenshotpath = config.getProperty("screenshotfilepath");
	  
	   String filename = name+" "+System.currentTimeMillis()+".png";
	   
	  page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(screenshotpath + filename)));
	}catch(Exception e)

		 {

		 TestngUtils.assertFail (e.getMessage());

		 }

	}
	
	
	
	
	public static void addmultempandverify (String sheetname) throws IOException {
		
		String	excelpath = config.getProperty("excelfilepath1");
		
		 FileInputStream fis = new FileInputStream(excelpath);
		 
		 HSSFWorkbook workbook = new HSSFWorkbook(fis);
		 
		 HSSFSheet sheet = workbook.getSheet(sheetname);
		
		 loginPage.login();
			
		TestngUtils.assertTrue(CommonUtils.getElementtext(loginPage.getWelcomepage()),"Welcome admin");
			
		movetoElement(pimPage.getPim());
			
		clickElement(pimPage.getaddEmp());
			
		FrameLocator	 pimFrame = CommonUtils.switchToFrameUsingIdOrName(pimPage.getFrame());
		
		for(int i=1;i<=sheet.getLastRowNum();i++) {

			 String firstname = sheet.getRow(i).getCell(0).getStringCellValue().trim();
			 
			 enterValue(pimFrame, pimPage.getfirstName(), firstname);
			 
			 String lastname = sheet.getRow(i).getCell(1).getStringCellValue().trim();
			 
			enterValue(pimFrame, pimPage.getlastName(), lastname);
			
			clickElement(pimFrame,pimPage.getsaveButton());
			
			clickElement(pimFrame,pimPage.getbackBtn());
			
			selectDropdwnvalue(pimFrame, pimPage.getsearchDropdwn(), "Emp. First Name");
			
			enterValue(pimFrame, pimPage.getsearchFor(),firstname);
			
			clickElement(pimFrame,pimPage.getsearchBtn());
			
			String locator = String.format(pimPage.getEmpname(),firstname);
			
			try {
				
				//String locator = String.format(pimPage.getEmpname(),firstname);
				
				String Elementtext = getElementtext(pimFrame,locator);
				
				if(Elementtext.trim().equals(firstname+" "+lastname))
				{
					sheet.getRow(i).createCell(2).setCellValue("added successfully");
					System.out.println("the emp added and verified successfully for: "+firstname);
					movetoElement(pimPage.getPim());
					clickElement(pimPage.getaddEmp());
				}else {
					System.out.println("invalid addition for: "+firstname);
				}
			}catch(Exception e) {
				sheet.getRow(i).createCell(2).setCellValue("not added successfully");
				System.out.println("the emp not added and verified successfully for: "+firstname);
			}

			
			
			
			//TestngUtils.assertTrue(CommonUtils.getElementtext(pimFrame,pimPage.getEmpname()),firstname+" "+lastname );
		
		}
		FileOutputStream fos = new FileOutputStream(excelpath);
		 workbook.write(fos);
		 fos.close();
	}
	
	
	
	
}







       























