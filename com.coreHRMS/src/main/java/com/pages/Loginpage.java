package com.pages;

import com.utils.CommonUtils;
import com.utils.TestngUtils;

public class Loginpage {
	
	private String byusername = "[name='txtUserName']";
    private String bypassword = "[name='txtPassword']";
    private String bylogin = "[name='Submit']";
    private String bywelcomepage = "xpath=//*[text()='Welcome admin']";
    private String bylogout = "xpath=//*[text()='Logout']";
    
    public void login() {
    	 try {
    		 
    		 
    		 CommonUtils.enterValue(getUsername(),"admin");
    		 CommonUtils.enterValue(getPassword(),"admin123");
    		 CommonUtils.clickElement(getLogin());
    		 
    		 
    	 }catch(Exception e) {
    		 TestngUtils.assertFail(e.getMessage());
    	 }
    }
    
    
    public String getUsername() {
    	return byusername;
    }
    
    public String getPassword() {
    	return  bypassword;
    }
    
    public String getLogin() {
    	return bylogin;
    }
    
    public String getWelcomepage() {
    	return bywelcomepage;
    }
    
    public String getLogout() {
    	return bylogout;
    }
    
}

