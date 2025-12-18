package com.oops.concepts.staticContext;

//static variables

class A{
	int a=10;
	 static int b=10;
	
}

public class Test1 {

	public static void main(String[] args) {
	     A a1 = new A();
	     System.out.println(a1.a+"    "+a1.b);//10 10
	    // System.out.println(A.a);---> error
	     System.out.println(A.b);
	     a1.a=a1.a+1;   //11
	     a1.b=a1.b+1;  //11
	     	     System.out.println(a1.a+"    "+a1.b);//11 11
	     	     
	     	     System.out.println();
	     	     System.out.println();
	     	     
	     	     A a2= new A();
	     	   	     	    System.out.println(a2.a+"    "+a2.b);   //10  11
	     	   	     	 a2.a=a2.a+1;   //11
	     	   	     a2.b=a2.b+1;  //12
	     	   	   System.out.println(a2.a+"    "+a2.b); //11 12
	     	   	 System.out.println(a1.a+"    "+a1.b);//11 12
	     	   	 
	     	   	   System.out.println();
	     	   	   
	     	      A a3= new A();
	   	     	    System.out.println(a3.a+"    "+a3.b);   //10   12
					
					  a3.a=a3.a+1; //11
					  a3.b=a3.b+1; //13
					  System.out.println(a3.a+"    "+a3.b); // 11 13
					  System.out.println(a2.a+"    "+a2.b); //11 13
					 
	     	   	     	    
	     	   	     	    
	}

}

/*
 *   *static variables are loaded only once when at the time of loading the
 * respective class bytecode to the memory .  *  a single copy of static variable data
 * will provide for all the objects. * if you provide any changes in static
 * varaibles, the provided changes will apply for all the objects of respective
 * class.
 *   * if we access the static variables by using the respective class name also.
 *   * static variables are stored in method area.
 */