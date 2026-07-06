package com.operators;
import java.util.Scanner;
public class EvenOrOdd {

	public static void main(String[] args) {
		System.out.println("main methos started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int a = sc.nextInt();
		if(a%2==0) {
			System.out.println("Entered number is even :"+a);
		}else {
			System.out.println("Entered number is odd :" +a);
		}
	}

}
