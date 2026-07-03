package com.tests;

import java.io.IOException;

import org.testng.annotations.Test;

import com.basepage.Basepage;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.pages.Loginpage;
import com.pages.PIMPage;
import com.utils.CommonUtils;
import com.utils.TestngUtils;

public class TestPIMpage extends Basepage {

	Loginpage loginPage = new Loginpage();
	
	PIMPage pimPage = new PIMPage();
	
	//FrameLocator	 pimFrame = CommonUtils.switchToFrameUsingIdOrName(pimPage.getFrame());
	
	@Test(description = "add employee and verify")
	public void addemployeeandverify() throws IOException
	{
		//CommonUtils.loginwithmultrec("Sheet1");
		//CommonUtils.addmultempandverify("Sheet1");
		
		System.out.println("welcome to git");
		System.out.println("welcome to github");
		loginPage.login();
		
		TestngUtils.assertTrue(CommonUtils.getElementtext(loginPage.getWelcomepage()),"Welcome admin");
		
	
		CommonUtils.movetoElement(pimPage.getPim());
		
		CommonUtils.clickElement(pimPage.getaddEmp());
		
		FrameLocator	 pimFrame = CommonUtils.switchToFrameUsingIdOrName(pimPage.getFrame());

		CommonUtils.enterValue(pimFrame, pimPage.getfirstName(), "Rana");
		
		CommonUtils.enterValue(pimFrame, pimPage.getlastName(), "Singh");
		
		CommonUtils.clickElement(pimFrame,pimPage.getsaveButton());
		
		CommonUtils.clickElement(pimFrame,pimPage.geteditButton());
		
		CommonUtils.isElementchecked(pimFrame,pimPage.getchkSmoker());
		
		CommonUtils.isElementchecked(pimFrame,pimPage.getrdoSmoker());
		
		CommonUtils.clickElement(pimFrame,pimPage.getedsaveButton());
		
		CommonUtils.clickElement(pimFrame,pimPage.getbackBtn());
		
		CommonUtils.selectDropdwnvalue(pimFrame, pimPage.getsearchDropdwn(), "Emp. First Name");
		
		CommonUtils.enterValue(pimFrame, pimPage.getsearchFor(),"Rana");
		
		CommonUtils.clickElement(pimFrame,pimPage.getsearchBtn());
		
		TestngUtils.assertTrue(CommonUtils.getElementtext(pimFrame,pimPage.getEmpname()),"Rana Singh");
		
		
	}

	/*
	@Test(description = "verify that an employee can be deleted successfully ")
	public void verifydeleteemployee() {
		loginPage.login();
		
		FrameLocator	 pimFrame = CommonUtils.switchToFrameUsingIdOrName(pimPage.getFrame()); 
		
		String[] names = {"Ajay Rumma"};
		
		for(String name:names) {
		String	xpath = String.format(pimPage.getEmpnamechkbox(),name);
		CommonUtils.isElementchecked(pimFrame,xpath);
		}
		
		
		
		CommonUtils.selectDropdwnvalue(pimFrame, pimPage.getsearchDropdwn(), "Emp. First Name");
		
        CommonUtils.enterValue(pimFrame, pimPage.getsearchFor(),"Sachin");
		
		CommonUtils.clickElement(pimFrame,pimPage.getsearchBtn());
		
		CommonUtils.isElementchecked(pimFrame,pimPage.getEmpnamechkbox());
		
		CommonUtils.clickElement(pimFrame,pimPage.getdeleteButton());
		
       // CommonUtils.selectDropdwnvalue(pimFrame, pimPage.getsearchDropdwn(), "Emp. First Name");
		
       // CommonUtils.enterValue(pimFrame, pimPage.getsearchFor(),"Sachin");
		
	   //CommonUtils.clickElement(pimFrame,pimPage.getsearchBtn());
		
	     Locator	 deletemsg = pimFrame.locator(pimPage.getdltmsg());
	     deletemsg.waitFor();
		
		if(deletemsg.isVisible()) {
			System.out.println("The employee deleted successfully " );
		}else {
			System.out.println("The employee not deleted successfully ");
		}
		
	}
     
*/	
	
}
