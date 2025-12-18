package com.oops.concepts.constructors;

class student2{
	
	String sid;
	String sname;
	String semail;
	String saddr;
	
	student2(String s_id,String s_name,String s_email,String s_addr){
		sid=s_id;
		sname=s_name;
		semail=s_email;
		saddr=s_addr;
		
		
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
public class Test4 {

	public static void main(String[] args) {
		student2 std2=new student2("s222","dhoni","msd@gmail.com","chennai");
		std2.getStudentDetails();
		
		System.out.println();
		
		student2 std3=new student2("s333","virat","king@gmail.com","banglore");
		std3.getStudentDetails();
		
		System.out.println();
		
		student2 std4=new student2("s444","rohit","hitman@gmail.com","mumbai");
		std4.getStudentDetails();
	}

}

/*
 * in the above application, we have to use parameterized constructor. it is
 * used for when you create multiple objects,in that situation it is possible to
 * provide at the time of our own data for objects
 * its display the multiple students data
 */