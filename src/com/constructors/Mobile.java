package com.constructors;

class Parent{
	String brand;
	String model;
	double cost;
}
class Product extends Parent{
	String brand;
	String model;
	double cost;
	
	Product(){
		System.out.println("Product no arg constructor called");
		brand = "Apple";
		model = "iPhone 17";
		cost = 100000.00;
	}
	
	
	public Product(String brand, String model, double cost) {
		System.out.println("Product 3 arg constructor called");
		this.brand = brand;
		this.model = model;
		this.cost = cost;
	}


	public static void main(String[] args) {
		System.out.println("Main method started from product");
		Product p = new Product();
		p.display1();
	}
	void display1() {
		System.out.println("Brand of the mobile :" +super.brand);
		System.out.println("Model of the mobile :" +super.model);
		System.out.println("Cost of the mobile :" +super.cost);
	}
}

public class Mobile extends Product {
	 String brand = "10R";
	 String model = "One plus";
	 double cost = 40000.00;

	public static void main(String[] args) {
		System.out.println("Main method started from mobile");
		Mobile m = new Mobile();
		m.display();
	}
	void display() {
		System.out.println("Brand of the mobile :" +super.brand);
		System.out.println("Model of the mobile :" +super.model);
		System.out.println("Cost of the mobile :" +super.cost);
	}
}
