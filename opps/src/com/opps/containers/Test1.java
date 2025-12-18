package com.opps.containers;
class student{
	int sid=120;
	String sname="salaar";
	String saddr="atp";
	String smobile="9988776655";
	
	public  void getstudentdetails() {
		System.out.println("STUDENT DETAILS");
		System.out.println("-------------------------");
		System.out.println("student id   :"+sid);
		System.out.println("student name  :"+sname);
		System.out.println("student address :"+saddr);
		System.out.println("student mobile  :"+smobile);
		
		
	}
}

 class customer{
	String cid="111";
	String cname="deva";
	String caddr="tdm";
	String cmobile="1122334455";
	
	
	public void getcustomerdetails() {
		System.out.println("CUSTOMER DETAILS");
		System.out.println("-----------------------------");
		System.out.println("customer id   :"+cid);
		System.out.println("customer name :"+cname);
		System.out.println("customer address  :"+caddr);
		System.out.println("customer mobile  :"+cmobile);
		
	}
	
}


public class Test1 {

	public static void main(String[] args) {
		
		student std=new student();
		std.getstudentdetails();
		System.out.println();
		System.out.println();
		
		customer cst=new customer();
		cst.getcustomerdetails();
	}

}
