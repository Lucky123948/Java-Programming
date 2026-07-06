package com.operators;
import java.util.Scanner;
public class CharacterCheck {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any character");
		char ch = sc.next().charAt(0);
		if(ch>='A'&&ch<='Z') {
			System.out.println("Entered character is uppercase");
		}else if(ch>='a'&&ch<='z') {
			System.out.println("Entered character is lowercase");
		}else if(ch>='0'&&ch<='9') {
			System.out.println("Entered character is digital");
		}else {
			System.out.println("Entered character is special character");
		}
		sc.close();
	}

}
