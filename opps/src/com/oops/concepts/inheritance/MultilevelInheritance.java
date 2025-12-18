package com.oops.concepts.inheritance;

// MultilevelInheritance is possible in java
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

class C extends B{
	
	void m3() {
		System.out.println("m3 -c method");
	}
}


public class MultilevelInheritance {

	public static void main(String[] args) {
		A a = new A();
		a.m1();
		//a.m2();-----> error
		System.out.println();
		
		B b = new B();
		b.m1();
		b.m2();
		//b.m3();----->error
		System.out.println();
		C c =new C();
		c.m1();
		c.m2();
		c.m3();
		
	}

}
