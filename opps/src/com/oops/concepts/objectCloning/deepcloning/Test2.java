package com.oops.concepts.objectCloning.deepcloning;


public class Test2 {

	public static void main(String[] args)throws CloneNotSupportedException {
		Account account=new Account("A111","prabhas","savings","500000");
		Employee emp1=new Employee("e111","rebelstar","hyderabad","60000",account);
		System.out.println("employee details of original");
		emp1.getEmployeeDetails();
		System.out.println("original employee ref :"+emp1);
		System.out.println("original account ref :"+emp1.getAccount());
		
		System.out.println();
		
		System.out.println("duplicate employee details");
		 Employee emp2=(Employee)emp1.clone();
		 emp2.getEmployeeDetails();
		 System.out.println("duplicate employee ref :"+emp2);
		 System.out.println("duplicate account ref :"+emp2.getAccount());
	}


	}


