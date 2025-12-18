package com.opps.containers;

abstract class A{
	
	//concreate method
	void m1() {                                  //---method declaraion
		System.out.println("m1-A");         //--method implementation
	}
	//abstract method
	abstract void m2();   //--only method declaration without method implimentation.
	abstract void m3();
}

class B extends A{
	void m2() {
		System.out.println("m2-A");
		
	}
	void m3() {
		System.out.println("m3-A");
	}
	void m4() {
		System.out.println("m4-B");
	}

	
}


public class Test2 {

	public static void main(String[] args) {
		A a =new B();
		a.m1();
		a.m2();
		a.m3();
	//	a.m4(); // it not possible to access subclass own members by using the superclass reference variable.
		
		
		System.out.println();
		
		B b=new B();
		b.m1();
		b.m2();
		b.m3();
		b.m4();   //if we use the subclass reference variable ,it can access both super and sub class own members..
		
		

	}

}
