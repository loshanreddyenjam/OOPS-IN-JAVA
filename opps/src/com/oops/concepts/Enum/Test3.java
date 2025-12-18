package com.oops.concepts.Enum;

//it is possible to provide normal variables,methods ,constructors inside the enum;
 
enum Apple{
	A(300) ,B(200), C(100);
	private int price;
	Apple(int price){
		this.price=price;
		
	}
	public int getPrice() {
		return price;
	}
	
}


public class Test3 {

	public static void main(String[] args) {
		
		System.out.println("A-apple :"+Apple.A.getPrice());
		System.out.println("B-apple :"+Apple.B.getPrice());
		System.out.println("C-apple :"+Apple.C.getPrice());
	}

}
