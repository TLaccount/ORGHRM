package com.utils;

import org.testng.Assert;

public class TestngUtils {
	
	public static void assertTrue(String actual,String expected) 
	{
		if(actual.equals(expected))
		{
			Assert.assertTrue(actual.equals(expected));
		}
		else {
			Assert.fail(expected + "not present in" + actual);
		}
	}
	
	public static void assertFail(String message) 
	{
	    Assert.fail(message);
	}	

}
