package com.oops.concepts.SuperKeywod;



class C{
	void m1() {
		System.out.println("m1-C method");
	}
}
class D extends C{
	void m2() {
		System.out.println("m2-D method");
		super.m1();
		this.m1();
		m1();
	}
	
	void m1() {
		System.out.println("m1-D method");
	}
	
}


public class ReferSuperClassMethod {

	public static void main(String[] args) {
		D d = new D();
		d.m2();
	
	}

}
