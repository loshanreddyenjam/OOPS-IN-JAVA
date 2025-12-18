package com.oops.concepts.constructors;

class student{
	
	String sid;
	String sname;
	String semail;
	String saddr;
	
	public void setudentDetails(String studentid,String studentname,String studentemail,String studentaddress) {
		
		sid=studentid;
		sname=studentname;
		semail=studentemail;
		saddr=studentaddress;
	}
	
	public void getStudentDetails() {
		System.out.println("STUDENT DETAILS");
		System.out.println("---------------------------");
		System.out.println("STUDENT ID :"+sid);
		System.out.println("STUDENT NAME :"+sname);
		System.out.println("STUDENT EMAIL :"+semail);
		System.out.println("STUDENT ADDRESS:"+saddr);
	}
}



public class Test2 {

	public static void main(String[] args) {
		
		student std = new student();
		  std.setudentDetails("s111", "prabhas", "rebal@gmail.com", "Hyd");
		  std.getStudentDetails();
		
	}

}


/*
 * in the above applications , student object is created with defualt values,
 * like, sid=null 
 * sname=null 
 * semail=null
 *  saddr=null 
 *  when we access the
 * setudentDetails( ) method only , valuse are provided to the obejct
 */
 