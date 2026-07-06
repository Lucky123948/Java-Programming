package com.javalanguagefundamentals;

public class Autoboxingunboxing {

	public static void main(String[] args) {
//      Auto-boxing
		int p = 132;
		Integer q = p;
		System.out.println(q);
		System.out.println(p == q);
//      Auto-unboxing 
		Long l = 6281161781l;
		long m = l;
		System.out.println(m);
		System.out.println(l == m);
		byte b = 127;
		System.out.println(b);
		
	}
}