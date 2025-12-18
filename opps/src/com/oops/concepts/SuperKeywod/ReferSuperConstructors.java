package com.oops.concepts.SuperKeywod;


class X{
	X(){
		System.out.println("X-con");
	}
}

class Y extends X{
	Y(){
		System.out.println("Y- con");
	}
}


public class ReferSuperConstructors {

	public static void main(String[] args) {
		Y y = new Y();
		
	}

}
// before executing the sub class constructor, jvm must execute the super class 0-argument constructor
