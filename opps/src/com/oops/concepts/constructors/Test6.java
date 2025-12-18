package com.oops.concepts.constructors;

/*provide initializations through the constructor and method
*/
class employee{
	
	String eid="e-111";
	String ename="salaar";
	String esal="60000";
	String eaddr="khansar";
	
	
	employee(){
		eid="e-222";
		ename="varadha";
		esal="50000";
		eaddr="khansar";
	}
	
	public void setEmployeeDetails() {
		eid="e-333";
		ename="prabhas";
		esal="70000";
		eaddr="hyderabad";
	}
	
	public void getEmployeeDetails() {
		System.out.println("EMPLOYEE DETAILS");
		System.out.println("--------------------------");
		System.out.println("EMPLOYEE ID :"+eid);
		System.out.println("EMPLOYEE NAME :"+ename);
		System.out.println("EMPLOYEE SALARY:"+esal);
		System.out.println("EMPLOYEE address:"+eaddr);
	}
	
}

public class Test6 {

	public static void main(String[] args) {
		
		employee emp=new employee();
		emp.setEmployeeDetails();
		emp.getEmployeeDetails();
		
	

	}

}

/*In the above program,
at the time of creating the object, jvm will take the constructor data can  be provided to the object.
But,when we access the method ,that time jvm will override the constructor data through the method data*/