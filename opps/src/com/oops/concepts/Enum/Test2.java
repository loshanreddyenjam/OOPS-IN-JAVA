package com.oops.concepts.Enum;


//enum

enum player{
	abhishek,klassen,head;
}
public class Test2 {

	public static void main(String[] args) {
		System.out.println(player.abhishek);
		System.out.println(player.klassen);
		System.out.println(player.head);
	}

}

//inside the enum,
//by default,  all constant variables are public static final,no need to declare explicitly
// by default,all constant variables are same enum type, no need to declare datatype  explicitly
//every enum must be subclass of java.lang.enum
//when you compile the enum, compiler will convert the enum into final class
