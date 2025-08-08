package com.Constructors;

public class ExplictConstructor {
	
	public int i;

	public static void main(String[] args) {
		
		ExplictConstructor ic=new ExplictConstructor(40);
		System.out.println(ic.i);
	}
	
	
//	public ExplictConstructor()
//	{
//	i=20;
//	System.out.println("The value of i is:"+i);
//	}
	public ExplictConstructor(int a)
	{
		i=a;
		System.out.println("The value of a is:"+a);
		
	}

}
