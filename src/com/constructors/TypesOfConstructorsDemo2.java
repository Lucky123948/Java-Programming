package com.constructors;

public class TypesOfConstructorsDemo2 {
	String stuname;
	String stuloc;
	char gen;
	double fee;
	
	public TypesOfConstructorsDemo2() {
		System.out.println("No arg Constructor called");
	}

	public TypesOfConstructorsDemo2(String stuname, String stuloc, char gen, double fee) {
		System.out.println("4 arg constructor called");
		this.stuname = stuname;
		this.stuloc = stuloc;
		this.gen = gen;
		this.fee = fee;
	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		TypesOfConstructorsDemo2 c1 = new TypesOfConstructorsDemo2();
		c1.display();
		
		TypesOfConstructorsDemo2 c2 = new TypesOfConstructorsDemo2("Lakshya" , "Hyderabad" , 'F' , 35000.00);
		c2.display();
	}
	void display() {
		System.out.println("Name of the student :" + stuname);
		System.out.println("Location of the student :" + stuloc);
		System.out.println("Gender of the student :" + gen);
		System.out.println("Fees of the student :" + fee);
		System.out.println("**********************************");
	}
}


//package com.constructors;
//
//
////4-Parameterized constructors 
////2-Parameterized constructors 
////No argument constructor 
////Constructor with Different arguments like 2-arg, 4-arg, 1-arg in one class will consider as Constructor Overloading..
//public class TypesOfConstructorsDemo2 {
//
//	String model;
//	String brand;
//	double price;
//	int milage;
//
//	// no arg constructor
//	TypesOfConstructorsDemo2() {
//		System.out.println("No arg constructor called ");
//		model = "unknown";
//		brand = "unknown";
//		price = 10000.00;
//		milage = 100;
//	}
//
////	this is a keyword to invoke 
////	We need to keep this keyword for a Better Readability, Maintenance & Flexibility
//	TypesOfConstructorsDemo2(String model, String brand, double price, int milage) {
//		System.out.println("4 arg Parameterized constructor called ");
//		this.model = model;
//		this.brand = brand;
//		this.price = price;
//		this.milage = milage;
//	}
//
////	Even though if we keep, different names for arguments, it works but its not Better way coding.
////	We should follow coding Ethics.Thats why arguments & instance variables must be same and we need to call with "this"
//	TypesOfConstructorsDemo2(String model, String brand) {
//		System.out.println("2-arg Parameterized constructor called");
//		this.model = model;
//		this.brand = brand;
//	}
//
//	public static void main(String[] args) {
//		System.out.println("main method started ");
//
//		TypesOfConstructorsDemo2 b1 = new TypesOfConstructorsDemo2();
//		b1.bikeInfo();
//
//		TypesOfConstructorsDemo2 b2 = new TypesOfConstructorsDemo2();
//		b2.bikeInfo();
//
//		TypesOfConstructorsDemo2 b3 = new TypesOfConstructorsDemo2("Classic", "RE", 300000.00, 50);
//		b3.bikeInfo();// null null 0.0 0
//
//		TypesOfConstructorsDemo2 b4 = new TypesOfConstructorsDemo2("FZ-S", "Yamaha");
//		b4.bikeInfo();
//
//	}
//
//	void bikeInfo() {
//		System.out.println("Model of the Bike : " + model);
//		System.out.println("Brand of the Bike : " + brand);
//		System.out.println("Price of the Bike : " + price);
//		System.out.println("Milage  of the Bike : " + milage);
//		System.out.println("----------------------------------");
//	}
//
//}