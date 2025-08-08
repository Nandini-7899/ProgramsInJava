package com.Datatypes;
public class longExample {
static long longvariable;
public static void main(String[] args) {
System.out.println("Default value of long variable is:"+longvariable);
longvariable=456789l;
System.out.println("The actual value of long variable is:"+longvariable);
System.out.println("The size of long variable is:"+Long.SIZE/8+" bytes");	
System.out.println("The minimum value of long variable is:"+Long.MIN_VALUE);	
System.out.println("The maximum value of long variable is:"+Long.MAX_VALUE);		
	}

}
