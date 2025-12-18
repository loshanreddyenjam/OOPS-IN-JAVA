package com.oops.concepts.SuperKeywod;


class A{
	int i=1;
	int j=2;
	
}
class B extends A{
	int i=10;
	int j=20;
	B(int i,int j){
		System.out.println("local variables :"+i+" "+j);
		System.out.println("classlevel variables :"+this.i+" "+this.j);
		System.out.println("superclass variables :"+super.i+" "+super.j);
	}
}

public class ReferSuperClassvariables {

	public static void main(String[] args) {
	
B b = new B(100,200);

	}

}
