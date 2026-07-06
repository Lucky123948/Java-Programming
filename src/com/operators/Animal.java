package com.operators;
import java.util.Scanner;
public class Animal {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Main Menu");
		System.out.println("Domestic Animals");
		System.out.println("Wild Animals");
		System.out.println("Enter your choice");
		int mainmenu = sc.nextInt();
		switch(mainmenu) {
		case 1:
			System.out.println("Domestic animals");
			System.out.println("Cow");
			System.out.println("Dog");
			System.out.println("Enter your choice");
			int CD = sc.nextInt();
			switch(CD) {
			case 1:
				System.out.println("Your choosed animal is cow");
				break;
			case 2:
				System.out.println("Your choosed animal is dog");
				break;
			}
		case 2:
			System.out.println("Wild animals");
			System.out.println("Lion");
			System.out.println("Tiger");
			System.out.println("Enter your choice");
			int LT = sc.nextInt();
			switch(LT) {
			case 1:
				System.out.println("Your choosed animal is Lion");
				break;
			case 2:
				System.out.println("Your choosed animal is Tiger");
				break;
			}
			sc.close();
		}
		
	}

}
