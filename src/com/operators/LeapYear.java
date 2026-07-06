package com.operators;
import java.util.Scanner;
public class LeapYear {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a year");
		int year = sc.nextInt();
		if((year%400==0)||(year%4==0&&year%100!=0)){
			System.out.println("Entered year is leap year");
		}else {
			System.out.println("Entered is not a leap year");
		}
	}

}
