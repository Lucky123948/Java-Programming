package com.javaproject;

public class PracticeDemo1 {
	static int count = 0;
	{
		count = count+1;
	}
	public static void main(String[] args) {
		PracticeDemo1 t1 = new PracticeDemo1();
		PracticeDemo1 t2 = new PracticeDemo1();
		System.out.println(count);
	}

}
