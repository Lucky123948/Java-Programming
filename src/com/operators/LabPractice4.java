package com.operators;

public class LabPractice4 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		int m = 7;
		int n = m++ + --m + ++m;
		System.out.println("The value of m is :" +m);
		System.out.println("The value of n is :" +n);
		
		
		int x = 3;
		int y = x++ + ++x + x-- + --x;
		System.out.println("The value of x is :" +x);
		System.out.println("The value of y is :" +y);
		
		
		int a=5;
		int b=10;
		int c=++a + ++b + --b + a++ + ++b - --a;
		System.out.println("The value of a is :" +a);
		System.out.println("The value of b is :" +b);
		System.out.println("The value of c is :" +c);
		
	}

}
