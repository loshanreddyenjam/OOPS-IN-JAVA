package com.oops.concepts.instanceContext;

/*instance context example --->{instance (variables,methods,blocks)}
*/
class sample{
	
	sample(){          //constructor
		System.out.println("it is sample constructor");
	}
	
	int i=m1();      //instance variable
	int m1() {
		System.out.println("it is  instance variable");
		return 10;
	}
	
	void m2(){     // instance method
		System.out.println("it is instance method");
		
	}
	
	{             // instance block
		System.out.println("it is a instance block");
	}
}

public class Test4 {

	public static void main(String[] args) {
		
		sample smp=new sample();
		smp.m2();
	}

}

/*
 * In java applications ,instance variables and instance blocks are executed
 * just before executing the respective class constructor. but instance methods
 * are executed .when we access them.
 */