package com.oops.concepts.finalkeyword;

//final variables

public class Test1 {

	public static void main(String[] args) {
	//	final int i=0;
	//	i=i+1; ----> error
		
		for(final int i=0;i<10;i++) {    // loop variable must not be declared as final
			System.out.println(i);
		}
		
	}

}
