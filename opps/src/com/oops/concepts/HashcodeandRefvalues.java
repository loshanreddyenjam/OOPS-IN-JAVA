package com.oops.concepts;


class B{
	
}
public class HashcodeandRefvalues {

	public static void main(String[] args) {
		
		B b = new B();
		int hc=b.hashCode();
		System.out.println("Hashcode value :"+hc);
		
		String ref=b.toString();
		System.out.println("Reference value :" +ref);
		

	}

}
