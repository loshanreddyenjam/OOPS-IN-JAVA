package com.oops.concepts;

public class ImmutableAndMutableObjects {

	public static void main(String[] args) {
		
		//immutable objects     ---------> it  does not allows to modifications/ changes  in their data.
		String str=new String("Enjam");
		String str1=str.concat("Loshan");
		String str2=str1.concat("Reddy");
		
		System.out.println(str);
		System.out.println(str1);
		System.out.println(str2);
		
		 System.out.println();
		 
		System.out.println(str==str1);
		System.out.println(str1==str2);
		System.out.println(str2==str);

		System.out.println();

//mutable objects  ---------> it allows  to modifications/ changes  in their data.
		StringBuffer sbr=new StringBuffer("Enjam");
		StringBuffer sbr1=sbr.append("Loshan");
		StringBuffer sbr2=sbr1.append("Reddy");
		
		System.out.println(sbr);
		System.out.println(sbr1);
		System.out.println(sbr2);
		
     System.out.println();
     
		System.out.println(sbr==sbr1);
		System.out.println(sbr1==sbr2);
		System.out.println(sbr2==sbr);

	}

}
