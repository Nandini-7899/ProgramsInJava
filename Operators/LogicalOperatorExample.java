package com.Operators;

public class LogicalOperatorExample {

	public static void main(String[] args) {
		
int a=20;
int b=10;
int c=50;
System.out.println((a>b)&&(a<b));//T && F = F
System.out.println((a>b)&&(c>b));//T && T = System.out.println((a>b)||(a<b));//T || F = T
System.out.println((a<b)||(c<b));//F || F = F
System.out.println(a!=b);

	}

}
