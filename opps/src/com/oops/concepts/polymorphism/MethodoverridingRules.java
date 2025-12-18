package com.oops.concepts.polymorphism;


//in methdo overriding superclass method must not be declared as private and final
// sub class method have same return type of superclass method or wider than super method
//don't provide subclass and superclass as static 
class X{
	private  void m1() {
		System.out.println("m1-method");
	}
	
}
class Y extends X{
   void m1() {
		System.out.println("m2-method");
	}
}
public class MethodoverridingRules {

	public static void main(String[] args) {
		X x= new Y();
		x.m1();

	}

}
