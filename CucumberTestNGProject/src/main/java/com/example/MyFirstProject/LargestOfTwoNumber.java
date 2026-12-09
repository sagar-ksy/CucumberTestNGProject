package com.example.MyFirstProject;

public class LargestOfTwoNumber {
	public static void main(String[]args) {
		int a=10,b=9, c=15;
		if (a>b && a>c) {
			System.out.println(a + " a is greater");
		}else if(b>a && b>c){
			System.out.println(b + " b is greater");
		}else{
		System.out.println(c + " c is greater");
		}
	}
}
