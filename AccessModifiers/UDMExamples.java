package com.AccessModifiers;

public class UDMExamples {

	public void methodName1()
	{
		System.out.println("Testing Tools");
		
	}
	public void methodName2()
	{
		System.out.println("Manual");
	}
	
	public static void main(String[] args) {
		UDMExamples u=new UDMExamples();
		u.methodName1();
		u.methodName2();
		u.methodName3();
		u.methodName4();
		u.methodName1();
		u.methodName2();
		u.methodName3();
		u.methodName4();
		u.methodName3();
		u.methodName1();
		AccessModifiersExample e=new AccessModifiersExample();
		e.addition();
		e.division();
		e.multiplication();
		e.substraction();

	}
	public void methodName3()
	{
		System.out.println("Core Java");
	}
	public void methodName4()
	{
		System.out.println("Automation");
	}

}
