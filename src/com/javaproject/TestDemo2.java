package com.javaproject;
public class TestDemo2 {
	static void hello() {
		int id = 501;
		String name = "lakshya";
		int marks = 600;
		System.out.println("hello method called");
		System.out.println(id);
		System.out.println(name);
		System.out.println(marks);
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		hello();
	}
}