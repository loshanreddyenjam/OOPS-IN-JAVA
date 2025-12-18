package com.oops.concepts.singletonclass;


class B{
	static B b=new B();
	 private B(){
		System.out.println("it is a constructor");
	}
	 static B getInstance() {
		 
		 return b;
	 }
}

public class Test2 {

	public static void main(String[] args) {
		B b1 =B.getInstance();
		B b2 =B.getInstance();
		B b3 =B.getInstance();
		B b4 =B.getInstance();
		
		System.out.println(b1);
		System.out.println(b2);
		System.out.println(b3);
		System.out.println(b4);
		

	}

}
