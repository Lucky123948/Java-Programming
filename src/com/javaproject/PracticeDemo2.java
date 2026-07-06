package com.javaproject;

public class PracticeDemo2 {
	PracticeDemo2 i;
	String name="Vcube";
	
	@Override
	protected void finalize(){
		System.out.println("finalize method called");
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		PracticeDemo2 t1 = new PracticeDemo2();
		PracticeDemo2 t2 = new PracticeDemo2();
		PracticeDemo2 t3 = new PracticeDemo2();
		PracticeDemo2 t4 = new PracticeDemo2();
		PracticeDemo2 t5 = new PracticeDemo2();
		PracticeDemo2 t6 = new PracticeDemo2();
		t1 = null;
		t2 = t3;
		 t4.i=t5;
		 t5.i=t6;
		 t6.i=t4;
		 t4=null;
		 t5=null;
		 t6=null;	
		System.gc();	
	}

}
