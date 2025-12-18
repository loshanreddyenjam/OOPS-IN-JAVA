package com.oops.concepts.forNamemethod;

class employee{
	static {
		System.out.println("class is loaded");
	}
	employee(){
		System.out.println("object is created");
	}
}

//class.forName();
public class Test2 {

	public static void main(String[] args) throws Exception {
	  Class cls=Class.forName("com.oops.concepts.forNamemethod.employee");
	  System.out.println("class name :"+cls.getName());
	  System.out.println("super class name:"+cls.getSuperclass().getName());
	  
	}

}

//the main purpose of the class.forName(); is load  to the class bytecode to the memory without creating the object..
