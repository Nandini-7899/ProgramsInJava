package com.AccessModifiers;

public class AccessModifiersExample {
	
	public void addition()
	{
		int a=10;
		int b=20;
		int c=a+b;
		System.out.println("5"+"3");
		
		System.out.println("The value of c after addition is:"+c);
	}
	public void substraction() {
		int a=20;
		int b=10;
		int c=a-b;
		System.out.println("The value of c after substraction  is:"+c);
	}

	public static void main(String[] args) {
		
		AccessModifiersExample a=new AccessModifiersExample();
		a.addition();
		a.substraction();
		a.multiplication();
		a.division();
		}
	
	protected void multiplication()
	{
		int a=10;
		int b=20;
		int c=a*b;
		System.out.println("The value of c after multiplication is:"+c);
	}
	void division()
	{
		int a=10;
		int b=20;
		int c=a/b;
		System.out.println("The value of c after division is:"+c); 
		
	}

}
