package com.oops.concepts.thisexamples;

//to access the constructors by using the "this" keyword

class A1{
	
	A1(){
		this(10);
		System.out.println("THIS IS A1 CONSTRUCTOR");
	}
	A1(int i){
		this(11.12f);
		System.out.println("THIS IS INT PARAM CONSTRUCTOR");
	}
	A1(float f){
		System.out.println("THIS IS FLOAT PARAM CONSTRUCTOR");
	}
}


public class Test4 {

	public static void main(String[] args) {
	  A1 a = new A1();
	  
	}

}


/*
 * To access the constructors by using the "this" keyword we can follow two
 * conditions inside the constructor this must be first statement "this" is only
 * provide inside the constructor, not the method
 * 
 */