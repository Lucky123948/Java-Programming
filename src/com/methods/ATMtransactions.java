package com.methods;
import java.util.Scanner;
public class ATMtransactions {
	static Scanner sc = new Scanner(System.in);
	double balance = 100000;
    int deposite;
	public static void main(String[] args) {
		System.out.println("main method started");
		ATMtransactions a = new ATMtransactions();
		a.getbalance();
		a.deposite();
		a.withdraw(30000);
	}
	void getbalance() {
		System.out.println("Check balance :" + balance);
	}
	void deposite() {
		System.out.println("Enter the deposite amount :");
		int deposite = sc.nextInt();
		System.out.println("deposited amount :" + deposite );
		balance = balance + deposite;
		System.out.println("Total amount : " +balance);
	}
    void withdraw(double amount) {
    	if (balance < amount) {
    		System.out.println("Insufficient amount  , your current balance is :" + balance);
    	}else {
    		balance = balance - amount;
    		System.out.println("The remaining balance :" + (balance+deposite));
    	}
    }
}
