package com.constructors;

class Motor{
	String model;
	String colour;
	double price;
	
	 Motor(){
		System.out.println("No arg constructor called");
		model = "GT";
		colour = "Silver";
		price = 200000.00;
	}
	
	public Motor(String model, String colour, double price) {
		System.out.println("3 arg constructor called");
		this.model = model;
		this.colour = colour;
		this.price = price;
	}

	public static void main(String[] args) {
		System.out.println("Main method started from Motor class");
		Motor m = new Motor();
		m.display1();
		Motor m1 = new Motor("FZ","Black",100000.00);
		m1.display1();
	}
	void display1() {
		System.out.println("Model of the bike :"+this.model);
		System.out.println("Colour of the bike :"+this.colour);
		System.out.println("Price of the bike :"+this.price);
	}
}
public class Bike extends Motor {
	String model = "Royal Enfiled";
	String colour = "Black";
	double price = 100000.00;

	public static void main(String[] args) {
		System.out.println("Main method started from Bike class");
		Bike b = new Bike();
		b.display();
	}
	void display() {
		System.out.println("Model of the bike :"+ model);
		System.out.println("Colour of the bike :"+ colour);
		System.out.println("Price of the bike :"+ price);
	}
}
