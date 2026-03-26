package com.basics;

public class Salary {
		
	public static void main(String[] args) {
		String empName="Ramya";
		int empId=201;
		double salary=5000;
		double pf=0.03;
		double gst=0.07;
		double allowances=0.05;
		double monthlySalary=salary+allowances-pf-gst;// TODO Auto-generated method stub
		System.out.println(monthlySalary);
		double yearly=monthlySalary*12;
		System.out.println(yearly);

	}

}
