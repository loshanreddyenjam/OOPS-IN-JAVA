package com.oops.concepts.instanceContext;

/*instance method*/
class B{
	int a=10;                    
	 static int b=20;
	 
	 void m1() {
		 System.out.println("it is m1 method");
		 System.out.println(a);
		 System.out.println(b);
	 }

   B(){
	   System.out.println("B- constructor");
	
}
}

public class Test2 {

	public static void main(String[] args) {
		B b = new B();
		b.m1();
		
	}

}
/*
 * in java ,instance variables are executed just before executing the class
 * constructor. but instance methods are executed .when we access them. and also
 * instance methods can able to operate both instance and static variables
 */