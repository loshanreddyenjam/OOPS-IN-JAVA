package com.oops.concepts.finalkeyword;

//final class
 final  class C{
	 void m1() {
		 System.out.println("this is m1 functionality");
	 }
 }
 class D extends C{  // they will not possible to provide subclass for final class
	 
 }


public class Test3 {

	public static void main(String[] args) {
		
	}

}

//in inheritance ,super class never declared as final, but subclass are may or maynot be declared as final