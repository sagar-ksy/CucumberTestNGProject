package com.example.MyFirstProject;

import java.util.Scanner;

public class smallestOfThreeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter first number: ");
		System.out.println("Enter second number: ");
		System.out.println("Enter third number: ");
		int firstNumber = scanner.nextInt();
		int secondNumber = scanner.nextInt();
		int thirdNumber = scanner.nextInt();
		
		if (firstNumber<secondNumber && firstNumber<thirdNumber) {
			System.out.println(firstNumber + " is Smallest");
		}else if (secondNumber<firstNumber && secondNumber<thirdNumber) {
			System.out.println(secondNumber + " is Smallest");
		}else {
			System.out.println(thirdNumber + " is Smallest");

		}
        scanner.close();

	}

}
