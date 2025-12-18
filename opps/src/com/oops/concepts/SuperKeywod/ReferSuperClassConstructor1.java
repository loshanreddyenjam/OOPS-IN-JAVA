package com.oops.concepts.SuperKeywod;


class S{
	S(){
		System.out.println("0-arg con");
	}
	S(int i){
		System.out.println("int-param con");
	}
	
	S(float f){
		System.out.println("int-param con");
	}
	
}
class T extends S{
	T(){
		super(10);
	//	super(12.22f);  ----->Constructor call must be the first statement in a constructor
		System.out.println("0-arg of T con");
	//	super(10);   ------> super statement must be first statement
	}


void m1() {
	//super(10);----> if we access super class constructor by using super keyword then you provide  inside the subclass constructor only, not possible to provide method
	System.out.println("m1 - method");
}
}

public class ReferSuperClassConstructor1 {

	public static void main(String[] args) {
	T t = new T();
	t.m1();
	}

}
