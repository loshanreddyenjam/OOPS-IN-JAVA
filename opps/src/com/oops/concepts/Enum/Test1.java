package com.oops.concepts.Enum;

//java provided convention for constant variable declaration
class A{
	public static final String orange="srh";
	public static final String yellow="csk";
	public static final String blue="mumbai";
	
}



public class Test1 {

	public static void main(String[] args) {
		
		System.out.println(A.orange);
		System.out.println(A.yellow);
		System.out.println(A.blue);
	}

}
//the above convention give some problems,
// 1.to declare public static final  explicitly
// 2.to aollow different datatypes to declare constant variables , it will reduce typedness,
// to overcome this problem java has provide alternative that is enum