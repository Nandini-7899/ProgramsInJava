package com.JumpingStatements;

public class ReturnExample {

	//public static void main(String[] args) {
		
//          int sum=mul(10,20);
//          System.out.println(sum);
//          
//
//	}
//	
//	public static int mul(int a, int b)
//  	{
//  		
//  		int sum=a*b;
//  		return sum;
//  		
//  	}
		public static void checkEvenOdd(int num) {
			if(num % 2 == 0) {
			System.out.println(num + " is Even");
			return;
			      }
			else {
			System.out.println(num + " is Odd");
			    }}
			public static void main(String[] args) {
			        checkEvenOdd(7);
			        checkEvenOdd(10);
			}
}
