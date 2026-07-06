package com.operators;

public class TestDemoOperators3 {

	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		System.out.println("Before Swapping");
		System.out.println(a);
		System.out.println(b);
		System.out.println("Addition of two numbers :"+(a+b));
		
		int  temp = a;
		a = b ;
		b = temp;
		
		System.out.println("After Swapping");
		System.out.println(a);
		System.out.println(b);
		System.out.println("Addition of two numbers :"+(a+b) );

	}

}
