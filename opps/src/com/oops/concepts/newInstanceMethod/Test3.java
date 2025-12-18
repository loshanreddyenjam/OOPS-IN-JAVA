package com.oops.concepts.newInstanceMethod;
//llegalAccessException:

class Account{
	static {
		System.out.println("account class load time");
	}
	   private Account(){
		System.out.println("account object created");
	}
}



public class Test3 {

	public static void main(String[] args) throws Exception{
	Class cls=Class.forName("com.oops.concepts.newInstanceMethod.Account");
		Object obj=cls.newInstance();
	}

}
