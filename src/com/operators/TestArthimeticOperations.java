// Assignment Operators 
// + , - , * , / , %
package com.operators;
import java.util.Scanner;
public class TestArthimeticOperations {
static Scanner sc =  new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("Main method started");
		System.out.println("Enter a value :");
		int a = sc.nextInt();
		System.out.println("Enter b value :");
		int b = sc.nextInt();
		int sum = a+b;
		float subtraction = a-b;
		double multiplication = a*b;
		long division = b/a;
		int modulus = a%b;
		System.out.println("Addition of two numbers :" + sum);
		System.out.println("Subtraction of two numbers :" + subtraction);
		System.out.println("Multiplication of two numbers :" + multiplication);
		System.out.println("Division of two numbers :" + division);
		System.out.println("Modulus of two numbers :" + modulus);
	}
}
