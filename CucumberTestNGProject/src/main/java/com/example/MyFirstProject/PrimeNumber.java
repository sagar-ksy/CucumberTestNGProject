package com.example.MyFirstProject;

import java.util.Scanner;

public class PrimeNumber {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter starting number: ");
		int start = scanner.nextInt();
		System.out.println("Enter starting number: ");
		int end = scanner.nextInt();
		
		for (int n = start; n <= end; n++) {
		int count = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                count++;
            }
        }

        if (count == 2) {
            System.out.println(n + " is prime");
        } else {
            System.out.println(n + " is non-prime");
        }

	}
	
	}
}