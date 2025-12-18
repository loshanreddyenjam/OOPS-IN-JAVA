package com.opps.containers;

  class employee{
	  int eno=111;
	  String ename="shiva";
	  float esal=50000;
	  String eaddr="hyderabad";
	  
//	  public void displayempdetails() {
	  public void getemployeedetails() {
		  System.out.println("employee details");
		  System.out.println("------------------------");
		  System.out.println("employee number  :"+eno);
		  System.out.println("employee name     :"+ename);
		  System.out.println("employee salary     :"+esal);
		  System.out.println("employee address  :"+eaddr);
	  }
	  
	
}

public class Test {

	public static void main(String[] args) {
		
		employee emp=new employee();
		
//		emp.displayempdetails();
		
		emp.getemployeedetails();
		

	}

}
