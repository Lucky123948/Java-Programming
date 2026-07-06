package com.javaproject;

public class TestDemo1 {
	static {
		method1();
	}
	
	static void method1() {
	System.out.println("method1 called");
	TestDemo1 t = new TestDemo1();
	t.method2();
	}
	
	void method2() {
	System.out.println("method2 called");
	method3();
	}
	
	void method3() {
	System.out.println("method3 called");
	}

	public static void main(String[] args) {
	}

}
