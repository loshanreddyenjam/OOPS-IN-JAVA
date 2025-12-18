package com.oops.concepts.classlevelTypecasting;

class A{
	void m1() {
		System.out.println("m1-method");
	}
}
class B extends A{
    
	void m2() {
		System.out.println("m2-method");
	}
}


public class Upcasting {

	public static void main(String[] args) {
		B b = new B();
		A a= b;
		a.m1();
		
	}

}
