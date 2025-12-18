package com.oops.concepts.polymorphism;

// method overloading (same method names with different parameters list )
class A{
	void m1() {
		System.out.println("m1-method");
	}
	void m1(int i) {
		System.out.println(" single integer method");
	}
	void m1(int i,int j) {
		System.out.println(" double integer method");
	}
}


public class StaticPloymorphism {

	public static void main(String[] args) {
		
     A a = new A();
     a.m1();
     a.m1(10);
     a.m1(10,20);
	}

}
