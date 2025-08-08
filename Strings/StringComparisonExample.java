package com.Strings;

import java.util.Arrays;

public class StringComparisonExample {

	public static void main(String[] args) {


		String s1="Livetech";
		System.out.println(s1);

		String s2="Livetech123@gmail.com";
		System.out.println(s2);

		System.out.println(s1+s2);

		String s3="Hello";
		String s4=new String("Hello");
		String s5="Hello";
		String s6=new String("Hello");

		System.out.println(s3==s4);//false
		System.out.println(s3==s5);//true
		System.out.println(s3==s6);//false
		System.out.println(s4==s6);//false
		System.out.println(s5==s6);//false

		//equals()
		System.out.println(s3.equals(s4));//true
		System.out.println(s3.equals(s5));//true
		System.out.println(s3.equals(s6));//true
		System.out.println(s4.equals(s6));//true
		System.out.println(s5.equals(s6));//true

		String s7="HELLO WORLD";
		String s8="hello world";

		System.out.println(s7.equals(s8));//false
		System.out.println(s7.equalsIgnoreCase(s8));//true

		//contains()
		System.out.println(s7.contains("H"));//true
		System.out.println(s7.contains("p"));//false
		System.out.println(s8.contains("d"));//true
		System.out.println(s8.contains("q"));//false

		//startsWith()
		System.out.println(s1.startsWith("L"));
		System.out.println(s1.startsWith("H"));

		//endsWith()
		System.out.println(s8.endsWith("d"));
		System.out.println(s8.endsWith("h"));

		//length()
		System.out.println(s8.length());
		System.out.println(s2.length());

		//trim()
		String s9="  Livetech Institute  ";
		System.out.println(s9.length());
		System.out.println(s9.trim());
		System.out.println(s9.trim().length());

		//toLowercase()
		System.out.println(s7.toLowerCase());
		System.out.println(s2.toLowerCase());

		//toUppercase()
		System.out.println(s8.toUpperCase());
		System.out.println(s2.toUpperCase());

		//indexOf()
		System.out.println(s8.indexOf("l"));
		System.out.println(s9.indexOf("t"));

		//lastindexOf()
		System.out.println(s8.lastIndexOf("l"));
		System.out.println(s9.lastIndexOf("t"));

		//substring()
		System.out.println(s8.substring(3));
		System.out.println(s8.substring(6));
		System.out.println(s8.substring(3, 11));

		//charAt()
		System.out.println(s9.charAt(5));
		System.out.println(s2.charAt(4));
		System.out.println(s3.charAt(3));

		//split()
		String s10="Th@is i@s my c@la@ss";
		System.out.println(s10.split("\\@"));
		System.out.println(Arrays.toString(s10.split("\\@")));

		//replace()
		System.out.println(s10.replace("@", "#"));
		System.out.println(s10.replace("s", "n"));

		//replaceAll()
		System.out.println(s10.replaceAll("Th@is i@s my c@la@ss", "Myclass"));

		String s11="apple123Mango456";
		System.out.println(s11.replaceAll("[0-9]", ""));

	}

}
