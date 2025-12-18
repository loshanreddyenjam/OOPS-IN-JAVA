package com.oops.concepts.inheritance;


//hybridinheritance is not possible in java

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
class C extends B,A{
	void m3() {
	System.out.println();
}


public class HybridInheritance {

	public static void main(String[] args) {
	
	}

}
