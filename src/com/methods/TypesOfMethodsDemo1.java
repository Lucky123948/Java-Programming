package com.methods;

public class TypesOfMethodsDemo1 {
	String name = "Lakshya";
	int age = 20;
	String branch = "CSE";

	public static void main(String[] args) {
		System.out.println("Main method started");
		TypesOfMethodsDemo1 t = new TypesOfMethodsDemo1();
		t.greeting();
		t.college();
		t.table();
		t.biodata();
	}
	void greeting() {
		System.out.println("Hello java");
		welcome();
	}
	static void welcome() {
		System.out.println("Lakshya");
	}
	void college() {
		System.out.println("Aditya College of Engineering and Technology");
	}
	void table() {
		System.out.println("5 * 1 = 5");
		System.out.println("5 * 2 = 10");
		System.out.println("5 * 3 = 15");
		System.out.println("5 * 4 = 20");
		System.out.println("5 * 5 = 25");
		System.out.println("5 * 6 = 30");
		System.out.println("5 * 7 = 35");
		System.out.println("5 * 8 = 40");
		System.out.println("5 * 9 = 45");
		System.out.println("5 * 10 = 50");
	}
	void biodata() {
		System.out.println("My details are :");
		System.out.println("Name :" + name);
		System.out.println("Age :" + age);
		System.out.println("Branch :" + branch);
	}
}
