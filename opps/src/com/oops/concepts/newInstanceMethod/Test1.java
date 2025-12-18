package com.oops.concepts.newInstanceMethod;
//new instance method
class Student{
	
	static {
		System.out.println("student class load time");
	}
	Student(){
		System.out.println("student object created");
	}
}


public class Test1 {

	public static void main(String[] args) throws Exception{
	Class cls= Class.forName("com.oops.concepts.newInstanceMethod.Student");
	Object obj=cls.newInstance();
     
	}

}
