package com.oops.concepts.forNamemethod;

class A{
	
	static {
		System.out.println("when class load time");
	}
	A(){
		System.out.println("when object created time");
	}
}



public class Test1 {

	public static void main(String[] args) {
		
		A a = new A();
	}

}
