package com.TestNG;

import org.testng.annotations.Test;

public class TestNGEnabled {

	@Test(enabled=false)
	public void addEmploye()
	{
		System.out.println("Add Employe");
	}
	@Test
	public void deleteEmploye()
	{
		System.out.println("Delete Employe");
	}
	@Test(enabled=false)
	public void updateEmploye()
	{
		System.out.println("Update Employe");
	}
	@Test
	public void selectEmploye()
	{
		System.out.println("Select Employe");
	}
	@Test(enabled=false)
	public void editEmploye()
	{
		System.out.println("Edit Employe");
	}
	
}
