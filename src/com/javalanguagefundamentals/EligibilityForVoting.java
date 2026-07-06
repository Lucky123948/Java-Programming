package com.javalanguagefundamentals;

import java.util.Scanner;

public class EligibilityForVoting {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age");
		int age = sc.nextInt();
		
		if(age>18) {
			System.out.println("Eligible for voting & Driving");
		}else {
			System.out.println("Not eligible for voting");
		}
		System.out.println("Main method ended");
	}

}
