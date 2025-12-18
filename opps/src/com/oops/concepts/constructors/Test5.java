package com.oops.concepts.constructors;

/*constructor overloading example
   same constructor name with different parameters*/

class student5{
	String sid;
	String sname;
	student5(String studentid){
		sid=studentid;
		
	}
	student5(String studentid,String studentname){
		sid=studentid;
		sname=studentname;
		
	}
	public void getStudentDetails() {
		System.out.println("STUDENT DETAILS");
		System.out.println("---------------------------");
		System.out.println("STUDENT ID :"+sid);
		System.out.println("STUDENT NAME :"+sname);
}
}
public class Test5 {

	public static void main(String[] args) {
		student5 student=new student5("s555");
		student.getStudentDetails();
		
    System.out.println();
    student5 student1=new student5("s666","shiva");
	student1.getStudentDetails();
	
	}

}

