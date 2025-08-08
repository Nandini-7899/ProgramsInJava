package com.ConntrolFlowStatements;

public class IfElseIfExample {

	public static void main(String[] args) {
		
		int a=20;
		int b=10;
		int c=15;
		
		if((a<b)&&(a<c))//20>10&&20>15
		{
			System.out.println("a value is greater than b and c values");
		}
		else
			if(b>c)//10<15
			{
				System.out.println("b value is greater than a and c values");
			}
			else
				if(b>c)//10<15
				{
					System.out.println("b value is greater than a and c values");
				}
			else
			{
				System.out.println("c value is greater than a and b values");
			}
		

	}

}
