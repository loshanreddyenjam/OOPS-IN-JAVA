package com.oops.concepts.staticContext;
// static methods
class B{
	int i=10;
	static int j=20;
	
	static void m1() {
		System.out.println("it is a static method");
	//	System.out.println(B.i);error
		System.out.println(B.j);
     //	System.out.println(i);//it is not allow the instance members directly. if we can access  instance variables in static method by creating object of class
		B b =new B();
		System.out.println(b.i);
		System.out.println(j);
		
	//	System.out.println(this.i);  static methods are not allowed "this" keyword
	}
	
}


public class Test2 {

	public static void main(String[] args) {
B b =new B();
  b.m1();

	}

}
