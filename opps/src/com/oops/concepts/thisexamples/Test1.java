package com.oops.concepts.thisexamples;
// to refer the current class variables by using this;
class A{
	
	int i=10;
	int j =20;
	A(int i,int j){
		System.out.println("constructor values: "+i+"  "+j);
		System.out.println("class level values:  "+this.i+"   "+this.j);
		
	}
}


public class Test1 {

	public static void main(String[] args) {
		A a = new A(30,40);
		

	}

}
