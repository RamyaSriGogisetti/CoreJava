package com.basics;

public class Testdemo {

	public static void main(String[] args) throws ClassNotFoundException{
		
		
		System.out.println("main method started!!");
		Class.forName("com.javaintro.Student");
		Class.forName("java.lang.System");
		Class.forName("java.lang.String");
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("main method ended!!");
				


	}

}
