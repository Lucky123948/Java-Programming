package com.constructors;

public class Lucky {
	int lid;
	String name;
	int age;
	char gen;
	
	public Lucky() {
		this(100,"Lakshya");
		System.out.println("No arg constructor called");
	}

	public Lucky(int lid, String name) {
		this(lid,name,20);
		System.out.println("2 arg constructor called");
	}

	public Lucky(int lid, String name, int age) {
		this.lid = lid;
		this.name = name;
		this.age = age;
		System.out.println("3 arg constructor called");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Lucky l = new Lucky();
		l.display();
		
		Lucky l1 = new Lucky(101,"Lasya");
		l1.display();
		
		Lucky l2 = new Lucky(102,"Mouli",21);
		l2.display();
	}
	void display() {
		System.out.println("LID :" +lid);
		System.out.println("Name :"+name);
		System.out.println("Age :"+age);
	}
}
