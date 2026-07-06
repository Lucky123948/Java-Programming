package com.javalanguagefundamentals;

import java.util.Scanner;

public class MarriageMatrimony {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your full name");
		String name = sc.next();
		System.out.println("Hello nice to meet you Mr :"+name);
		System.out.println("Tell me about your Assets & Current Package :");
		double assets = sc.nextDouble();
		System.out.println("Enter your salary :");
		double salary = sc.nextDouble();
		
		if(assets >= 50000000.00 && salary >= 2500000.00) {
			System.out.println("Okay good to go");
			
			System.out.println("Enter you age :");
			int age = sc.nextInt();
			
			if(age<=28 && age>=26) {
				System.out.println("Okay nice to meet you");
				
				System.out.println("Enter your height");
				float height = sc.nextFloat();
				
				if(height>=5.6&&height<=6.0) {
					System.out.println("Okay suits me");
					
					System.out.println("Enter your weight");
					double weight = sc.nextDouble();
					
					if(weight >= 65 && weight <= 70) {
						System.out.println("Okay good");
						
						System.out.println("Do you have sibiling");
						boolean sib = sc.nextBoolean();
						
						if(!sib) {
							System.out.println("Okay");
						}else {
							System.out.println("Oo my god!");
						}
					}else {
						System.out.println("Go to gym");
					}
				}else {
					System.out.println("You are too short or too long");
				}
			}else {
				System.out.println("Age is not good");
			}
		}else {
			System.out.println("Okay malli chestham");
		}
		System.out.println("Main method ended");
	}

}
