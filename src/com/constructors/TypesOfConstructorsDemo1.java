package com.constructors;

public class TypesOfConstructorsDemo1 {
	int id;
	String name;
	String course;
	TypesOfConstructorsDemo1(){
		id = 43;
		name = "Lakshya";
		course = "JFS";
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		TypesOfConstructorsDemo1 c = new TypesOfConstructorsDemo1(); 
		c.display();
	}
	void display() {
		System.out.println("Student id is :" + id);
		System.out.println("Student name is :" + name);
		System.out.println("Student course is :" + course);
	}
}
