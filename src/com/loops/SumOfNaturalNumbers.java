package com.loops;
import java.util.Scanner;
public class SumOfNaturalNumbers {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter number");
		int n=sc.nextInt();
		int sum=0;
		for(int i=1;i<=n;i++) {
			sum+=i;
		}
		System.out.println(sum);
		sc.close();
	}
}
