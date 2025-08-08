package com.Datatypes;

public class ByteExample {

	static Byte bytevariable;
	
	public static void main(String[] args) {
		
System.out.println("Default value of byte variable is:"+bytevariable);
bytevariable=40;
System.out.println("The actual value of byte variable is:"+bytevariable);
	
System.out.println("The size of byte variable is:"+Byte.SIZE/8+" byte");	
System.out.println("The minimum value of byte variable is:"+Byte.MIN_VALUE);	
System.out.println("The maximum value of byte variable is:"+Byte.MAX_VALUE);		
	}

}
