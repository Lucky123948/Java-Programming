package com.loops;

public class LowerVowels {

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("Lowercase Vowels:");

        for(char ch = 'a'; ch <= 'z'; ch++) {

            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                System.out.print(ch + " ");
            }
        }
	}

}
