package com.javalanguagefundamentals;

import java.util.Scanner;

public class LargestOfTwoNumbers {

	public static void main(String[] args) {
		System.out.println("Main methos started");
		Scanner sc =  new Scanner(System.in);
		System.out.println("Enter a number");
		int a = sc.nextInt();
		System.out.println("Enter b number");
		int b = sc.nextInt();
		
		if(a>b) {
			System.out.println("a number is greater :" + a);
		}else {
			System.out.println("b number is greater :" + b);
		}

	}

}
