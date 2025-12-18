package com.oops.concepts.inheritance;



class A{
	
	void m1() {
		System.out.println("m1 -A method");
	}
}
class B extends A{
	
	void m2() {
		System.out.println("m2 -B method");
	}
}

public class SingleInheritance {

	public static void main(String[] args) {
		
		A a = new A();
		a.m1();
		//a.m2();-----> error
		System.out.println();
		
		B b = new B();
		b.m1();
		b.m2();

	}

}
