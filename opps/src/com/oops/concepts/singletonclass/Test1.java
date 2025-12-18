package com.oops.concepts.singletonclass;

//singleton class{ create only one object}
class A{
	
	private A() {
		System.out.println("it is a constructor");
	}
	public static A a=null;
	 public static A getInstance() {
		if(a==null) {
			a=new A();
			return a;
		}else {
			return a;
		}
	}
	
}
public class Test1 {

	public static void main(String[] args) {
		A a1=A.getInstance();
		A a2=A.getInstance();
		A a3=A.getInstance();
		A a4=A.getInstance();
		
		System.out.println(a1);
		System.out.println(a2);
		System.out.println(a3);
		System.out.println(a4);
	}

}

/*
 * TO make class as a singleton class we follow some steps 
 * 1.declare user defined class .
 * 2.declare private constructor .
 * 3.declare static factory method
 * with some rules.
 *  # if check object is available or not
 *   # if object is already
 * exit then return it without creating a new object
 *  # if no object is available
 * then create new obeject and return it
 * 
 * 4.in main method,if we access the static factory method multiple times , if
 * it return same value everytime then it is a singleton class
 */