package com.ConntrolFlowStatements;

public class NestedIfExample {

	public static void main(String[] args) {
		
		int a=30;
		int b=20;
		int c=25;
		
		if(a>b)//30>20
		{
			System.out.println("Manual Testing");
			System.out.println("a is greater than b");
		if(b>c)//20<25	
		{
			System.out.println("b is greater than c");
		}
		
		}
	}

}
