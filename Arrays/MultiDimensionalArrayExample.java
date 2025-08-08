package com.Arrays;

public class MultiDimensionalArrayExample {

	public static void main(String[] args) {
		// datatype araryname[rows][columns]=new datatype[size][size];
		
		String array1[][]=new String[2][2];
		array1[0][0]="Hyderabad";
		array1[0][1]="Ameerpet";
		array1[1][0]="Livetech";
		array1[1][1]="Testing Tools";
		
		System.out.println(array1[0][0]);
		System.out.println(array1[0][1]);
		System.out.println(array1[1][0]);
		System.out.println(	array1[1][1]);
		
//0, 1, 2 - {00, 01, 10, 11, 20, 02,22, 21, 12}
//0, 1, 2, 3 - {00,01,10,11,20,02,21, 12, 22, 30,31,13,33, 32, 23,03}
	
	System.out.println("###########################");
	for(int i=0;i<2;i++)//0,1,2
	{
		for(int j=0;j<2;j++)
		{
			System.out.println(array1[i][j]);
		}
	}
	
	}

}
