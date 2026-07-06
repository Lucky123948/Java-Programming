package com.methods;
import java.util.Scanner;
public class Methodsdemo2 {

	void add() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first number :" );
		int x=sc.nextInt();
		System.out.println("Enter the second number :");
		int y=sc.nextInt();
		int sum = x+y;
		System.out.println("sum of two numbers :" + sum);
	}
	void add1(int x , int y) {
		System.out.println("Sum of two numbers :" + (x+y));
	}
	void add2(int x , int y , int z) {
		System.out.println("Sum of three numbers :" +(x+y+z));
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		Methodsdemo2 m = new Methodsdemo2();
		m.add();
		m.add1(10,20);
		m.add2(15,18,65);
	}
}