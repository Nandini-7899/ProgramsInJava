package com.ConntrolFlowStatements;

public class SwitchStatementsExample {

	public static void main(String[] args) {
		
		int weekday=5;
		switch(weekday)
		{
		case 1:
			System.out.println("Monday");
			break;
		case 2:
			System.out.println("Tuesday");
			break;
		case 3:
			System.out.println("wednesday");
			break;
		case 4:
			System.out.println("Thursday");
			break;
		case 5:
			System.out.println("Friday");
			break;
		case 6:
			System.out.println("saturday");
			break;
		case 7:
			System.out.println("sunday");
			break;
		default:
			System.out.println("The above is not matching the condition");
			
			}
		
		
		
	}
}
