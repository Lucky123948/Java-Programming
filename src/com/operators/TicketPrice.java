package com.operators;
import java.util.Scanner;
public class TicketPrice {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter movie category");
		char ticket = sc.next().charAt(0);
		switch(ticket) {
		case 'G'-> System.out.println("Ticket price is 150 rupees");
		case 'p'-> System.out.println("Ticket price is 250 rupees");
		case 'v'-> System.out.println("Ticket price is 400 rupees");
		}
	}

}
