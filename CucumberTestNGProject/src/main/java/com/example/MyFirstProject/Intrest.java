package com.example.MyFirstProject;

import java.util.Scanner;

public class Intrest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter initial amount: ");
		System.out.println("Enter rate of intrest(%): ");
		System.out.println("Enter time: ");
		double initialAmount = scanner.nextDouble();
		double rOI = scanner.nextDouble();
		double time = scanner.nextDouble();
		double simpleInterest = (initialAmount*rOI*time)/100;
		System.out.println(simpleInterest+ " is the simple interest");
		double totalAmount = initialAmount+simpleInterest;
		System.out.println(totalAmount+ " is the total amount");
		double amount = initialAmount* Math.pow(1+rOI/100,time);
		double cI = amount-initialAmount;
		System.out.println(cI+ " is the compound interest");
        scanner.close();
	}

}
