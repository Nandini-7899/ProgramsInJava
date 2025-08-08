package com.ExceptionHandling;

public class ExceptionExample {

	public static void main(String[] args) {
		
		int a=9;
		int b=0;
		int c=0;
//		c=a/b;
//		System.out.println(c);
		
		try {
			c=a/b;
			
		}
		catch(ArithmeticException ae)
		{
			System.out.println(ae.toString());
		}
		System.out.println(c);
		System.out.println("Program execution");
	}
//		finally {
//			System.out.println("program terminated");
//		}

}
