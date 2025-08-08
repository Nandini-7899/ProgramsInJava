package com.Datatypes;
public class FloatExample {
static float floatvariable;
public static void main(String[] args) {
System.out.println("Default value of float variable is:"+floatvariable);
floatvariable=456f;
System.out.println("The actual value of float variable is:"+floatvariable);
System.out.println("The size of float variable is:"+Float.SIZE/8+" bytes");	
System.out.println("The minimum value of float variable is:"+Float.MIN_VALUE);	
System.out.println("The maximum value of float variable is:"+Float.MAX_VALUE);		
	}

}
