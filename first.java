package com.basics;

public class first {
	int rollno;
	String name;
	
	static String clgName;
	static String stateName;
	
	public static void main(String[] args) {
		clgName="Mic";
		stateName="Andhrapradesh";
		System.out.println(clgName);
		System.out.println(stateName);
		first f1=new first();
		f1.rollno=20;
		f1.name="Ramya";
		System.out.println(f1.rollno);
		System.out.println(f1.name);
	}

}
