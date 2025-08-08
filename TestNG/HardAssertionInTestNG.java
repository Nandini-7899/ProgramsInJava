package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionInTestNG {

	@Test
	public void hardAssertion()
	{
		
		System.out.println("Hard Assertion is successfull");
		Assert.assertEquals("a","b");
		System.out.println("Hars Assertion is failure");
	}
}
