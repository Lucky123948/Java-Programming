package com.methods;
import java.util.Scanner;
public class TypesOfMethodsDemo2 {
	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		System.out.println("Enter the length :");
		double length = sc.nextDouble();
		System.out.println("Enter the breadth :");
		double breadth = sc.nextDouble();
		System.out.println("enter the student name :");
		String name = sc.next();
		System.out.println("enter the student age :");
		int age = sc.nextInt();
		System.out.println("Enter the value a :");
		int a = sc.nextInt();
		System.out.println("Enter the value b :");
		int b = sc.nextInt();
		TypesOfMethodsDemo2 t1 = new TypesOfMethodsDemo2();
		t1.square(n);
		greet("Lakshya");
		t1.rectangle(length , breadth);
		t1.student(name, age);
		t1.multiplication(a,b);
	}
	static void greet(String name) {
		System.out.println("Name is :" + name);
	}
	void square(int n) {
		int square = n * n;
		System.out.println("Square of a number :" + square);
	}
	void rectangle(double length , double breadth) {
		double recarea = length * breadth;
		System.out.println("Area of rectangle is :" + recarea);
	}
	void student(String name , int age) {
		System.out.println("Student name is :" + name);
		System.out.println("Studentt age is : " +age);
	}
	void multiplication(int a , int b) {
		int multipliedvalue = a*b;
		System.out.println("The multipliedvalue is :" +multipliedvalue);
	}
}
