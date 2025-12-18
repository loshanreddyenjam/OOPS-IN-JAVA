package com.oops.concepts.thisexamples;

// method chaining
class E{
	  
	E m1() {
		System.out.println("M1- METHOD");
		return this;
	}
     
	E m2() {
		System.out.println("M2- METHOD ");
		return this;
	}
}


public class Test7 {

	public static void main(String[] args) {
		E e = new E();
           e.m1().m2();
	}

}
