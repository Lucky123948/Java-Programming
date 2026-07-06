package com.javalanguagefundamentals;

import java.util.Scanner;

public class ElectricityBill {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter units");
		int units = sc.nextInt();
		double bill;
		if(units<=100) {
			bill = units*2;
		}else if(units <=200) {
			bill = units * 3;
		}else {
			bill = units * 5;
		}
		System.out.println("Electricity bill = " +bill);
		sc.close();
	}

}
