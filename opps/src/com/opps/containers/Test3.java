package com.opps.containers;

 interface I {
	int x=10;//by default all variables are( public static final) inside the interface
	void m1() ;
	void m2();//by default all methods are (public abstract) inside the interface
	
}
	class C implements I{
	 public void m1() {
			System.out.println("m1-I");
		}
	public	void m2() {
			System.out.println("m2-I");
		}
	  public void m3() {
		System.out.println("m3-C");
		}
		
	}
		

public class Test3 {

	public static void main(String[] args) {
		
         I i =new C();
         i.m1();
         i.m2();
        // i.m3(); // it is not possible to access the  implimentation class own members  by using the  interface reference variable
         
         System.out.println();
         C c = new C();
         c.m1();
         c.m2();
         c.m3();  // it is possible to access the both interface and  implimentation class  own members by using the implimentation class reference variable.
         
         System.out.println();
         
         System.out.println(I.x);  // static variables are accessed by class names and interface names also
         System.out.println(i.x);
         
         System.out.println(C.x);
         System.out.println(c.x);
         
         
	}

}
