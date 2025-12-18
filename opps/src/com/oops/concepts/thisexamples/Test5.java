package com.oops.concepts.thisexamples;

//to refer current class object by using "this" keyword

class S{
	
	S ref1() {
		S s = new S();
		return s;
	}
	S ref2() {
		return this;      // its return the current class object
	}
	
}



public class Test5 {

	public static void main(String[] args) {
           S s = new S();
           System.out.println(s);
           System.out.println();
           
           System.out.println(s.ref1());
           
           System.out.println();
           
           System.out.println(s.ref2());

	}

}
