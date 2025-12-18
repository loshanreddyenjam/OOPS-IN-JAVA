package com.oops.concepts.staticContext;
// static context flow of excution 
class D{
	D(){
		System.out.println("it is a constructor");
	}
	// instance variable
	int i=m1();
	int m1() {
		System.out.println("it is instance variable implementation");
		return 10;
	}
	//instance method
	int m11() {
		System.out.println("it is instance method");
		return 20;
		
	}
	// instance block
	{
		System.out.println("it is a instance block");
	}
	
	//static variable
	static int j=m2();
	static int m2() {
		System.out.println("it is static variable  implementation");
		return 20;
	}
	
	//static method
	static void m22() {
		System.out.println(" it is a static method");
	}
	
	//static block
	static {
		System.out.println(" it is a static block");
	}
	
}





public class Test4 {

	public static void main(String[] args) {
		D d = new D();
		d.m11();
	//	D.m11(); ---> error
		
		d.m22();
		D.m22();
		
	}

}


/*
 * in the above program flow of excution, first static varibles and static
 * blocks are executed at the time of loading the respective class byte code to
 * the memory.  * after loading the respective class byte code to the memory,
 * instance variables and instance blocks are executed just before excuting the
 * respective class constructor. * both methods are excuted when we access the
 * them.
 */  
 