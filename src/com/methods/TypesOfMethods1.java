package com.methods;

public class TypesOfMethods1 {
	void display() {
		
//      addition
		int a = 10;
		int b = 20;
		System.out.println("addition of two numbers:" + (a+b));
		
//      subtraction
		short x = 2;
		short y = 1;
		System.out.println("subtraction of two numbers:" + (x-y));
		
//      multiplication
		float l = 10;
		float m = 20;
		System.out.println("multiplication of two numbers:" + l*m);

//     division
		double p = 25;
		double r = 5;
		System.out.println("division of two numbers:" + p/r);

//     modulus
		long g = 36;
		long h = 6;
		System.out.println("modulus of two numbers:" + g%h);
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		TypesOfMethods1 t1 = new TypesOfMethods1();
		t1.display();
	}
}
