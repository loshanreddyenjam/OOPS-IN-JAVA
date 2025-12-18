package com.oops.concepts;


class A{
	void add(int i,int j) {
		System.out.println(i+j);
	}
	void m1(int i,float f) {
		System.out.println(i+f);
		
	}
	void m2(int i, float...f) {      //---->in var- arg  method,  always the var arg parameter  must be last parameter.
		System.out.println("var- Arg Method");
	}
}

public class VarArgMethods {

	public static void main(String[] args) {
		A a= new A();
		//a.add(10);-----error
		a.add(10,20);
	//	a.add(10,20,30);  ----error   // if we access the normal java method,you can pass the same n  number of parameters. 
		
		System.out.println();
		
		a.m1(10,10);
		a.m1(10, 20.0f);
		
		System.out.println();
		
		a.m2(10);                //in var-arg method, it is possible to provide the any number of parameters  to access .
		a.m2(10,20,20);
		a.m2(10,20.0f,46.5f);
		a.m2(10,10,10,10,10);

	}

}
