package com.methods;
import java.util.Scanner;
public class TypesOfMethodsDemoLab {
	int stuid;
	String stuname;
	Double marks;
	static {
		System.out.println("Static block started");
		int count = 0;
		count++;
	}
	public static void main(String[] args) {
		System.out.println("Main method started");
		TypesOfMethodsDemoLab t = new TypesOfMethodsDemoLab();
		t.hello();
		t.setStudentDetails(1,"lucky",100);
		t.getMarks();
		displayCollegeName();
		double result =t.calculateBonusMarks(20);
		System.out.println("Updated marks : "+result);
	}
	void hello() {
		System.out.println("Welcome to Student Management System");
	}
	void setStudentDetails(int stuid, String stuname, double marks) {
		this.stuid=stuid;
		this.stuname=stuname;
		this.marks=marks;
		System.out.println("Student details are:");
		System.out.println("Student id is :" + stuid);
		System.out.println("Student Name is :" + stuname);
		System.out.println("Student marks is :" + marks);
	}
	double getMarks() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter then student marks");
		double marks = sc.nextDouble();
		System.out.println("The student marks are :" + marks);
		return marks;
	}
	static void displayCollegeName() {
		System.out.println("welcome to Aditya College od Engineering and Technology");
	}
	double calculateBonusMarks(int bonus) {
		double updatedmarks = marks+bonus;
		System.out.println("Marks after bonus:" + updatedmarks);
		return updatedmarks;
	}
}
