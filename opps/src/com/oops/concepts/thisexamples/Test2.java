package com.oops.concepts.thisexamples;

//java bean class
class user{
	
	private String uid;
	private String uname;
	private String uemail;
	private String uaddr;
	
	public void setUid(String uid) {
		this.uid=uid;
	}
	public String getUid() {
		return uid;
	}
	public void setUname(String uname) {
		this.uname=uname;
		
	}
	public String getUname() {
		return uname;
	}
	public void setUemail(String uemail) {
		this.uemail=uemail;
		
	}
	public String getUemail() {
		return uemail;
	}
	public void setUaddr(String uaddr) {
		this.uaddr=uaddr;
		
	}
	public String getUaddr() {
		return uaddr;
	}
	
}

public class Test2 {

	public static void main(String[] args) {
		
  user usr = new user();
  
  usr.setUid("u111");
  usr.setUname("prabhas");
  usr.setUemail("rebal@gmail.com");
  usr.setUaddr("Bheemavaram");
  
  System.out.println("USER DETAILS");
  System.out.println("-------------------");
  System.out.println("USER ID :"+usr.getUid());
  System.out.println("USER  NAME :"+usr.getUname());
  System.out.println("USER EMAIL :"+usr.getUemail());
  System.out.println("USER ADDRESS :"+usr.getUaddr());
  System.out.println("*********************");

	}

}
