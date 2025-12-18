package com.oops.concepts.polymorphism;


class C{
	void m1() {
		System.out.println("m1-C method");
	}
}
class D extends C{
	void m1() {
		System.out.println("m1-D method");
	}
}
public class DynamicPolymorphism {

	public static void main(String[] args) {
		//C c = new C();
		//c.m1();          ----> methodoveriding is not happends because it needs sub class object
	
		System.out.println();
		
	//	D d = new D();
		//d.m1();       ------->methodoveriding is happends but to prove method overriding we access superclass method not subclass method
		
		System.out.println();
		
		C c= new D();
		c.m1();           //methodoveriding is happends and prove
	}

}
