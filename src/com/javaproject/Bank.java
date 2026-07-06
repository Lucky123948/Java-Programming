package com.javaproject;

public class Bank {
	int accno;
	String name = "Lakshya";
	float balance = 0;
	long mobile = 6281161781L;
	static int serialno = 1235760;
	{
		serialno++;
	}
	{
		accno = serialno;
	}
	void display() {
		System.out.println(serialno);
		System.out.println(accno);
		System.out.println(name);
		System.out.println(balance);
		System.out.println(mobile);
	}
	public static void main(String[] args) {
		Bank t = new Bank();
		t.display();
	}

}
