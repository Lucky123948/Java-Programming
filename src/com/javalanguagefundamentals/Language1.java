package com.javalanguagefundamentals;

public class Language1 {
	byte b = (byte) 257;
	short s = b;
	short s1 = (short) 65535;
	int i = s1;
	int i1 = (int) 2147483648L;
	long l = i;
	long l1 = 9223372036854775807L;
	long l2 = 9223372036854775807L;
	float f = l1;
	float f1 = 5.65676478765465F;
	double d = 5.65676478765465;
	char c = '\u0091';
	boolean boo = false;

	public static void main(String[] args) {
		System.out.println("main method started");
		Language1 t1 = new Language1();
		System.out.println("byte value :" + t1.b);
		System.out.println("short value :" + t1.s);
		System.out.println("short value :" + t1.s1);
		System.out.println("int value :" + t1.i);
		System.out.println("int value :" + t1.i1);
		System.out.println("long value :" + t1.l);
		System.out.println("long value :" + t1.l1);
		System.out.println("long value :" + t1.l2);
		System.out.println("float value :" + t1.f);
		System.out.println("float value :" + t1.f1);
		System.out.println("double value :" + t1.d);
		System.out.println("char value :" + t1.c);
		System.out.println("boolean value :" + t1.boo);

	}

}
