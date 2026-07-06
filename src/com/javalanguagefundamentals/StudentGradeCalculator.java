package com.javalanguagefundamentals;

import java.util.Scanner;

public class StudentGradeCalculator {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc =  new Scanner(System.in);
		System.out.println("Enter student marks");
		int marks = sc.nextInt();
		if(marks>=90 && marks<=100) {
			System.out.println("Student secure A grade");
		}else if(marks>=75 && marks<=89) {
			System.out.println("Student secure B grade");
		}
		else if(marks>=60 && marks<=74) {
			System.out.println("Student secure C grade");
		}
		else if(marks>=35 && marks<=59) {
			System.out.println("Student secure D grade");
		} else if (marks>=0 && marks<=35) {
			System.out.println("Student got failed");
		}else {
			System.out.println("Invalid Marks");
		}
		System.out.println("Main method ended");
	}
}
