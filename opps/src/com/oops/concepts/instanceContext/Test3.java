package com.oops.concepts.instanceContext;

//instance blocks example
class I{
	
	I(){
		System.out.println("IT IS A CONSTRUCTOR");
	}
	
	{         
		System.out.println("IT IS A INSTANCE BLOCK");
	}
	
	
	
}



public class Test3 {

	public static void main(String[] args) {
		
		I i = new I();
		
	}

}
/*----->instance block{it is executed, just before executing the class constructor}*/
