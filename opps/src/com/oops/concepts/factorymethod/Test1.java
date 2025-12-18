package com.oops.concepts.factorymethod;

class A{
	A(){
		System.out.println("A-constructor");
	}
	void m1() {
		System.out.println("m1- method");
	}
	
	static A getInstance() {   // static factory method
		
		  A a=new A();
		  return a;
		 
		
		
	}
	
}

public class Test1 {

	public static void main(String[] args) {
  A	a=	A.getInstance();
		a.m1();
	}

}
