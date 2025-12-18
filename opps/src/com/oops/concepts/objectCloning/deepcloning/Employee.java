package com.oops.concepts.objectCloning.deepcloning;



public class Employee implements Cloneable {
	private String empid;
	private String empname;
	private String empaddr;
	private String empsal;
	private Account account;
	public Employee(String empid, String empname, String empaddr, String empsal, Account account) {
		
		this.empid = empid;
		this.empname = empname;
		this.empaddr = empaddr;
		this.empsal = empsal;
		this.account = account;
	}
	
	public Account getAccount() {
		return account;
	}
	public void getEmployeeDetails() {
		System.out.println("employee details");
		System.out.println("---------------------");
		System.out.println("employee id : "+empid);
		System.out.println("employee name :"+empname);
		System.out.println("employee address :"+empaddr);
		System.out.println("employee salary :"+empsal);
		System.out.println("Account details");
		System.out.println("---------------------");
		System.out.println("accoun number :"+account.getAccno());
		System.out.println("accounholer name :"+account.getAccholdername());
		System.out.println("accoun type :"+account.getAcctype());
		System.out.println("accoun balance:"+account.getAccbal());
	}
	@Override
	public Object clone() throws CloneNotSupportedException{
		  Account duplicateaccount= new Account(
				  account.getAccno(),
				  account.getAccholdername(),
				  account.getAcctype(),
				  account.getAccbal()
				  );
		  
		  Employee duplicateemployee = new Employee(
				  this.empid,
				  this.empname,
				  this.empaddr,
				  this.empsal,
				  duplicateaccount
				  );
		  return duplicateemployee;
	
	}
	
	
}
