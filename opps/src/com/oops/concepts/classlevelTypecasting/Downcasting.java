package com.oops.concepts.classlevelTypecasting;

class C {
	void m1() {
		System.out.println("m1-method");
	}
}

class D extends C {
	void m2() {
		System.out.println("m2-method");
	}
}

public class Downcasting {

	public static void main(String[] args) {
		/*
		 * C c = new C(); 
		 * D d =c;           --->compilation error
		 */
		
		/*
		 * C c = new C();
		 *  D d=( D)c;           ---->no error but java.lang.ClassCastException
		 */
		
		C c = new D();
		D d =( D) c;
		d.m1();
		d.m2();
		
	}

}
