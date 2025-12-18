package com.oops.concepts.constructors;

class student1{
	
	String sid;
	String sname;
	String semail;
	String saddr;
	
	student1(){
		sid="s111";
		sname="salaar";
		semail="deva@gmail.com";
		saddr="khansar";
		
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




public class Test3 {

	public static void main(String[] args) {
		student1 student = new student1();
         student.getStudentDetails();
         
         System.out.println();
         
         student1 student1= new student1();
         student1.getStudentDetails();
	}

}

/*
 * in the above application, student details are provided at the time of
 * creating student object. thats why we have use constructors
 * and also in the above application we have created  multiple objects 
 * but outputdata is provided same data
 * because we have use 0-argument constructor and values are directly  provided inside  the constructor
 */

