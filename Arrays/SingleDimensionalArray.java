package com.Arrays;

public class SingleDimensionalArray {

	public static void main(String[] args) {
		
		//datatype arrayname[]=new datatype[size];
		
		int array1[]=new int[4]; 
		array1[0]=20;
		array1[1]=40;
		array1[2]=60;
		array1[3]=80;
		//array1[4]=100;
		
		System.out.println(array1[0]);
		System.out.println(array1[1]);
		System.out.println(array1[2]);
		System.out.println(array1[3]);
		//System.out.println(array1[4]);
		
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@");
		
		for(int i=0;i<4;i++)
		{
			System.out.println(array1[i]);
		}

	}

}
