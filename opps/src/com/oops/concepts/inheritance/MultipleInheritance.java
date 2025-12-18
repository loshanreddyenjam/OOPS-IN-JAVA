package com.oops.concepts.inheritance;


//multiple inheritance is not posssible in java
class A{
	
	void m1() {
		System.out.println("m1 -A method");
	}
}
class B {
	
	void m2() {
		System.out.println("m2 -B method");
	}
}


  class C extends A,B{
	  void m3() { 
		  System.out.println("m3-c mehod");
	  }
	  }
 



public class MultipleInheritance {

	public static void main(String[] args) {
		
		


	}

}
