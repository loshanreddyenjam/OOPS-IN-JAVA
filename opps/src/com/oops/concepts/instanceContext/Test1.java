package com.oops.concepts.instanceContext;

 /*instance varibles  ---> it is executed just before executing the class constructor*/
   
class A{
	int i=10;
	int m=m1();
	int m1() {
		System.out.println("it is m1");
		return 1;
	}

  A(){
	  System.out.println("A-constructor");
}
}
public class Test1 {
	
	public static void main(String[] args) {
		A a= new A();
		
		System.out.println(a.i);
		
		System.out.println();
		a.i=a.i+20;
		System.out.println(a.i);
		
		System.out.println();
		
		int s=20;                   //if we access the instance variables in same class no need to require reference variable,directly it can be accessed
		System.out.println(s);

	}

}
