package com.javalanguagefundamentals;

import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc =  new Scanner(System.in);
		System.out.println("Enter a number");
		int a = sc.nextInt();
		
		if(a >= 0) {
			System.out.println("Entered number is positive");
		}else {
			System.out.println("Entered number is Negative");
		}
		if(a%2==0) {
			System.out.println("The number is even");
		}else {
			System.out.println("The number is odd");
		}
	}

}
