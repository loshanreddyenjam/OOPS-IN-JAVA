package com.oops.concepts.staticContext;

// static blocks
class C{
	int x=10;
  static int y=20;
	static {
		System.out.println(" it is a static block");
		//System.out.println(x);//it is not allow the instance members directly.if we can access  instance variables in static block by creating object of class
      System.out.println(y);
		C c = new C();
      System.out.println(c.x);
     // System.out.println(this.y);   static blocks are not allowed "this" keyword in their body
	 
	}
	
}
public class Test3 {

	public static void main(String[] args) {
		C c = new C();
	//	System.out.println(C.x);  -->error
		System.out.println(C.y);
		
	}

}
