package com.oops.concepts.newInstanceMethod;


//InstantationException

class Customer{
	static {
		System.out.println("customer class load time");
	}
	  Customer(int i){
		System.out.println("customer object created");
	}
}
public class Test2 {

	public static void main(String[] args) throws InstantationException {
		Class cls=Class.forName("com.oops.concepts.newInstanceMethod.Customer");
		Object obj=cls.newInstance();
	}

}
