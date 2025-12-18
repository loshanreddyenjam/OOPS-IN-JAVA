package com.oops.concepts.constructors;

/*create a normal constructor
 * 
class C{
C(){     
	System.out.println("C- CONSTRUCTOR");
}
}
*/

/*class C1{
	B2() {               ------->   //    it is a error, because constructor name must be same as the respective class name
	
	      System.out.println("B2 CONSTRUCTOR") ;
}                                  
}*/

class C2{
	void C2(){               // constructors do not have return types, incase if you provide returntype then it is treat as normal java method
		System.out.println("C2-CONSTRUCTOR");
		
	}
}



public class Test1 {

	public static void main(String[] args) {
		
    //   C c =new C();
		
      //  C1 c1 = new C1();
	
		
		  C2 c2 = new C2(); 
		  c2.C2();
		 
	 
        
	}

}

