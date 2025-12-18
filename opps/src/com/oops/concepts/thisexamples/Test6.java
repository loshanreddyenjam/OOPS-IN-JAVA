package com.oops.concepts.thisexamples;

// constructor chaining
class m{
	m(){
		this(10);
	}
	m(int i){
		this(33.34f);
	}
	m(float f){
		System.out.println("float parameter constructor");
	}
}


public class Test6 {

	public static void main(String[] args) {
		
          m m =new m();
	}

}
