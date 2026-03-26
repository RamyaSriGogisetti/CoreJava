package com.basics;


public class Bank {
	int Accountnumber;
	String AccountHolderName="Ram";
	int Balance=500000;
	
	static String Branch="KARIMNAGAR";
	static String bankname="HDFC Bank"; 
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(Branch);
		System.out.println(bankname);
		
		Bank a=new Bank();
		a.Accountnumber=9854345;
		System.out.println(a.Accountnumber);
		System.out.println(a.AccountHolderName);
		System.out.println(a.Balance);
		
		a.Accountnumber=500000;
		System.out.println(a.Accountnumber);
		
	}

}
