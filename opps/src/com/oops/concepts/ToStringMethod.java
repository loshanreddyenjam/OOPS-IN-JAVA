package com.oops.concepts;

class Employee{
	int eno=111;
	String ename="loshan";
	String eaddr="hyderabad";
	long esal=50000l;
	
	public String toString() {           //-----> it is used to return a string representation of an object. 
		System.out.println("Employee details");
		System.out.println("----------------------");
		System.out.println("Employee Number :"+eno);
		System.out.println("Employee name :"+ename);
		System.out.println("Employee address :"+eaddr);
		System.out.println("Employee salary :"+esal);
		return "   ";
	}
	
}

public class ToStringMethod {

	public static void main(String[] args) {
		
		Employee emp = new Employee();
		System.out.println(emp);
		

	}

}
