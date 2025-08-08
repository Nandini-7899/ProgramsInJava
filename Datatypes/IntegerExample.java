package com.Datatypes;

public class IntegerExample {
	static int intvariable;
	public static void main(String[] args) {
		System.out.println("Default value of byte variable is:"+intvariable);
		intvariable=80;
		System.out.println("The actual value of byte variable is:"+intvariable);
		System.out.println("The size of byte variable is:"+Integer.SIZE/8+" byte");	
		System.out.println("The minimum value of byte variable is:"+Integer.MIN_VALUE);	
		System.out.println("The maximum value of byte variable is:"+Integer.MAX_VALUE);		
	}

}
