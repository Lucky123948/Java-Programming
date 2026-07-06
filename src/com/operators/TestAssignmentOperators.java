//Assignment operators
// += , -= , *= , /= , %=

package com.operators;
public class TestAssignmentOperators {
	public static void main(String[] args) {
		System.out.println("Main method started");
		double num = 10.0;
		System.out.println(num);
		num += 4.5;
		num -= 5;
		num *= 7;
		num /= 5.5;
		num %= 5;
		System.out.println(num);
	}
}
