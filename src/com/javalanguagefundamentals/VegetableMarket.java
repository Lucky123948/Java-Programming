package com.javalanguagefundamentals;

import java.util.Scanner;

public class VegetableMarket {

    public static void main(String[] args) {

        System.out.println("******** Welcome to Vegetable Market ********");

        Scanner sc = new Scanner(System.in);

        double totalBill = 0;
        String bill = "";

        char choice = 0;

        do {

            System.out.println("\nEnter Category (veg/fru): ");
            String catg = sc.next();

            switch (catg) {

            case "veg" -> {

                System.out.println("\nVegetables Available");
                System.out.println("T  -> Tomato");
                System.out.println("P  -> Potato");
                System.out.println("DS -> DrumStick");
                System.out.println("B  -> Brinjal");
                System.out.println("C  -> Chilli");

                System.out.print("Enter Vegetable Code: ");
                String veg = sc.next();

                double qty;
                double price = 0;
                String item = "";

                switch (veg) {

                case "T" -> {
                    item = "Tomato";
                    price = 50;
                }

                case "P" -> {
                    item = "Potato";
                    price = 40;
                }

                case "DS" -> {
                    item = "DrumStick";
                    price = 60;
                }

                case "B" -> {
                    item = "Brinjal";
                    price = 70;
                }

                case "C" -> {
                    item = "Chilli";
                    price = 90;
                }

                default -> {
                    System.out.println("Item Out of Stock");
                    continue;
                }

                }

                System.out.print("Enter Quantity (Kg): ");
                qty = sc.nextDouble();

                double amount = qty * price;

                totalBill += amount;

                bill += item + "\t" + qty + " Kg\t₹" + amount + "\n";

            }

            case "fru" -> {

                System.out.println("\nFruits Available");
                System.out.println("A  -> Apple");
                System.out.println("PA -> Pineapple");
                System.out.println("M  -> Mango");
                System.out.println("B  -> Banana");
                System.out.println("O  -> Orange");

                System.out.print("Enter Fruit Code: ");
                String fru = sc.next();

                double qty;
                double price = 0;
                String item = "";

                switch (fru) {

                case "A" -> {
                    item = "Apple";
                    price = 150;
                }

                case "PA" -> {
                    item = "Pineapple";
                    price = 50;
                }

                case "M" -> {
                    item = "Mango";
                    price = 200;
                }

                case "B" -> {
                    item = "Banana";
                    price = 70;
                }

                case "O" -> {
                    item = "Orange";
                    price = 90;
                }

                default -> {
                    System.out.println("Item Out of Stock");
                    continue;
                }

                }

                System.out.print("Enter Quantity (Kg/Dozen): ");
                qty = sc.nextDouble();

                double amount = qty * price;

                totalBill += amount;

                bill += item + "\t" + qty + "\t₹" + amount + "\n";

            }

            default -> System.out.println("Invalid Category");

            }

            System.out.print("\nDo you want to buy another item? (Y/N): ");
            choice = sc.next().charAt(0);

        } while (choice == 'Y' || choice == 'y');

        System.out.println("\n======================================");
        System.out.println("          FINAL BILL");
        System.out.println("======================================");
        System.out.println("Item\t\tQuantity\tPrice");
        System.out.println("--------------------------------------");
        System.out.print(bill);
        System.out.println("--------------------------------------");
        System.out.println("Total Bill = ₹" + totalBill);
        System.out.println("======================================");
        System.out.println("Thank You! Visit Again.");

        sc.close();
    }
}