package com.oops.concepts.mainMethod;

import java.util.Scanner;

//dynamic input
public class Test1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);  // it is used to read input data from the usr while the proogram is running
		
		System.out.println("enter Fisrt number:");
		int a=sc.nextInt();// to read a integer
		
		System.out.println("enter second number:");
		int b=sc.nextInt();
		
		int result=a+b;
		System.out.println("the result is :"+result);

	}

}
