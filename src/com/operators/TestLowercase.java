package com.operators;

public class TestLowercase {

    public static void main(String[] args) {

        char ch = 'M';

        if(ch >= 'a' && ch <= 'z') {
            System.out.println(ch + " is a lowercase alphabet");
        }
        else {
            System.out.println(ch + " is not a lowercase alphabet");
        }
    }
}