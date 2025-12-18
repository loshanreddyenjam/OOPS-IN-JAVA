package com.oops.concepts.singletonclass;

class C{
	static C c=null;;
	 private C(){
		System.out.println("it is a constructor");
	}
	 static {
		 c=new C();
	 }
	 static C getInstance() {
		 
		 return c;
	 }
}

public class Test3 {

	public static void main(String[] args) {
		C  c1 =C.getInstance();
		C  c2=C.getInstance();
		C  c3=C.getInstance();
		C  c4 =C.getInstance();
		
		
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		System.out.println(c4);
		

	}

}

