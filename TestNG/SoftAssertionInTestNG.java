package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionInTestNG {
	
	
	SoftAssert soft=new SoftAssert();
	
	@Test
	public void softAssert()
	{

	
	System.out.println("Soft Assertion test is successfull");
		
		
	}
    @Test
	public void softAssert1()
	{
		Assert.assertEquals(false, "a","b");
		System.out.println("Soft Assertion test1 is successfull");
	}
    @Test
	public void softAssert2()
	{
		System.out.println("Soft Assertion test2 is successfull");
		soft.assertAll();
	}
}
