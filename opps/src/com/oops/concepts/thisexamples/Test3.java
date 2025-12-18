package com.oops.concepts.thisexamples;

//to access the current class methods by using this keyword

class B{
	void m1() {
		System.out.println("m1-method");
		m2();             //to access the  current class methods directly ,without using reference variable
		this.m2();     //to access the method by using this keyword
		
		 
	}
	void m2() {
		System.out.println("m2-method");
	}
}
public class Test3 {

	public static void main(String[] args) {
		B b =new B();
		b.m1();
	}

}
