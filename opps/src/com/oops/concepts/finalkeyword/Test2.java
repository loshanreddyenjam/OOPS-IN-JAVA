package com.oops.concepts.finalkeyword;

//final methods
class A{

	final  void m1() {
		System.out.println("super m1- method");
	}
	
}
class B extends A{
	
	 void m1() {

		System.out.println("subclass m1-method");
	}
}


public class Test2 {

	public static void main(String[] args) {
		A a=new B();
		a.m1();
	}

} 

/*In method overriding,
super class method must not be declared as final but we declare the subclass as final
*/