package com.loops;

import java.util.Scanner;

//WAP to convert to Decimal to Binary..?
//10 ---> 1010
//45 ---> 101101
//18 ---> 10010
//100 ---> 1100100
public class DecimaltoBinary {

	public static void main(String[] args) {
		System.out.println("Main methos started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		convertDecimalToBinary(n);
	}

	 static void convertDecimalToBinary(int n) {
		int r = 0;
		String bin="";
		
		while(n>0) {
			r = n % 2;
			n = n / 2;
			bin = r+bin;
		}
		System.out.println("binary number from a given number :" +bin);
	}

}
