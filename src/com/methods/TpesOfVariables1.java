package com.methods;

public class TpesOfVariables1 {
	
	
// declaration , initialization and accessing of variables
	
	
	static int x;
	int y;
	String name;	
	void display() {
		int a = 85;
		System.out.println(x);
		System.out.println(y);
		System.out.println(name);
		System.out.println(a);	
	}
	public static void main(String[] args) {
	System.out.println("main method started");
	TpesOfVariables1 t = new TpesOfVariables1();
	t.display();
	}
	
	
// print student details
	
	
	int std_id;
	String std_name;
	int age;
	double percentage;
	void display2() {
		System.out.println(std_id);
		System.out.println(std_name);
		System.out.println(age);
		System.out.println(percentage);
	}
	public static void main1(String[] args) {
	TpesOfVariables1 w = new TpesOfVariables1();
	w.display2();
	}

	
//addition of two numbers
	
	
	static int a = 10;
	static int b = 20;
	public static void main2(String[] args) {
		System.out.println("addition of two numbers:" + (a+b));
	}
	
	
//area of rectangle
	
	
	void hello() {
	float length = 10;
	float breadth = 5;
	float area = length*breadth;
	System.out.println("Area="+ area);
	}
	public static void main3(String[] args) {
		TpesOfVariables1 h = new TpesOfVariables1();
		h.hello();
	}
	
	
// perimeter of rectangle
	
	int length = 5;
	int breadth = 6;
	int perimeter = 2*(length+breadth);
	void method() {
		System.out.println(perimeter);
	}
	public static void main4(String[] args) {
		TpesOfVariables1 s = new TpesOfVariables1();
		s.method();
	}
	
	
// area of circle
	
	
	double radius = 7;
	double area = 3.14 * radius * radius;
	static void hi() {
		TpesOfVariables1 t2 = new TpesOfVariables1();
		System.out.println("Area:"+ t2.area);
	}
	public static void main5(String[] args) {
		hi();
	}
	
	
// Swap two numbers
	
	void lucky() {
		int a = 10;
		int b = 20;
		int temp = a;
		a = b;
		b = temp;
		System.out.println(a);
		System.out.println(b);
	}
	public static void main6(String[] args) {
		TpesOfVariables1 g = new TpesOfVariables1();
		g.lucky();
	}
	
	
//  Celsius to Fahrenheit
	
	double celsius = 30;
	double fahrenheit = (celsius * 9/5 + 32);
	void hello1() {
		System.out.println("Fahrenheit :" + fahrenheit);
	}
	public static void main7(String[] args) {
		TpesOfVariables1 t3 = new TpesOfVariables1();
		t3.hello1();
	}
	
	
//  Fahrenheit1 to celsius1
	
	
	double fahrenheit1 = 50;
	double celsius1 = (fahrenheit1 - 32 * 5/9);
	static void bye() {
		TpesOfVariables1 n = new TpesOfVariables1();
		System.out.println("Celsius1 :" + n.celsius1);
		}
	public static void main8(String[] args) {
		bye();
	}
	
	
//  Find simple Interest
	
	
	int p = 100;
	int t = 2;
	int r = 40;
	int SI = ((p*t*r)/100);
	void hi1() {
		System.out.println("Simple Interest :" + SI);
	}
	public static void main9(String[] args) {
		TpesOfVariables1 c = new TpesOfVariables1();
		c.hi1();
	}
}