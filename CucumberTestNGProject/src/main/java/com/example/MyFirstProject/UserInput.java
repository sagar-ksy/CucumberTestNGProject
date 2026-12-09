package com.example.MyFirstProject;

import java.util.Scanner;

public class UserInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter you Name : ");
		System.out.println("Age: ");
		String name = sc.nextLine();
		String age = sc.nextLine();
		System.out.println("Hello: "+ name);
		System.out.println("Age: "+ age);
		sc.close();
	}

}
