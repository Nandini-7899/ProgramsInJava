package com.TestNG;

import static org.testng.Assert.assertFalse;

import org.testng.annotations.Test;

import graphql.Assert;

public class DependsOnMethodInTestNG {

	@Test
	public void test1()
	{
		
		System.out.println("Test1 is successfull");
		Assert.assertFalse(true);
	}
	
	@Test(dependsOnMethods="test1")
	public void test2()
	{
		System.out.println("Test2 is successfull");
	}
	@Test(dependsOnMethods="test2")
	public void test3()
	{
		System.out.println("Test3 is successfull");
	}
}
