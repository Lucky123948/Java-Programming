package com.methods;
import java.util.Scanner;
public class TypesOfMethodsDemo3 {
	static Scanner sc = new Scanner(System.in);
	int number = sc.nextInt();
	public static void main(String[] args) {
		System.out.println("Main method started");
		System.out.println("Enter the number");
		TypesOfMethodsDemo3 t2 = new TypesOfMethodsDemo3();
			t2.getNumber();
	}
	int getNumber() {
		System.out.println("The number is :"+ number);
		return number;
	}
}
