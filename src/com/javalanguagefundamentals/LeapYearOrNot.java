package com.javalanguagefundamentals;

import java.util.Scanner;

public class LeapYearOrNot {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter year");
		int year = sc.nextInt();
		if((year%400==0)||(year%4==0 && year%100!=0)) {
			System.out.println("Entered year is Leap Year");
		}else {
			System.out.println("Entered Year is not a Leap Year");
		}

	}

}
