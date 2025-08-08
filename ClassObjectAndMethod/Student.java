package com.ClassObjectAndMethod;

public class Student {
	
	//Datatype Variablename=VariableValue;
	//int siname=101;//initialization
	int sid;//Define
	String sname;
	String scourse;
	int sfee;
	public void methodName1()
	{
	System.out.println(sid);
	System.out.println(sname);
	System.out.println(scourse);
	System.out.println(sfee);
	}
	
	
	public static void main(String[] args) {
		Student s=new Student();
		s.sid=101;
		s.sname="nandini";
		s.scourse="Core Java";
		s.sfee=5000;
		s.methodName1();
		s.methodName1();
		s.methodName1();
		s.methodName1();

	}
	

}
