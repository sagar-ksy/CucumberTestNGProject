package com.example.MyFirstProject;

import java.util.Scanner;

public class FactorialNumber {
	static int factorial(int n) {
		if (n==0 || n==1) {
			return 1;
		}
		return n*factorial(n-1);
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int n = factorial(num);
		System.out.println(num + " Factorial is: "+ n);
	}
}