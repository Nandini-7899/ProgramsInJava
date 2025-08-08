package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {

	public static void main(String[] args) {

		//List<datatype> arrayListname=new ArrayList<>();

		List<Object>arrayList1=new ArrayList<>();
		arrayList1.add(20);
		arrayList1.add(60.5);
		arrayList1.add('A');
		arrayList1.add("Livetech");

		for(int i=0;i<arrayList1.size();i++)
		{
			System.out.println(arrayList1.get(i));

		}
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@");

		for(int i=0;i<=3;i++)
		{
			System.out.println(arrayList1.get(i));
		}
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@");

		for(int i=0;i<4;i++)
		{
			System.out.println(arrayList1.get(i));
		}
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@");

		for(Object index:arrayList1)
		{
			System.out.println(index);
		}
	}

}
