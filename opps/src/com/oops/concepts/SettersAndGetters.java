package com.oops.concepts;

class User {
	private String uname;
	private String upwd;

	// setters and getters methods
	public void setuname(String username) {
		uname = username;
	}

	public String getuname() {
		return uname;
	}

	public void setupwd(String userpassword) {
		upwd = userpassword;
	}

	public String getupwd() {
		return upwd;
	}

}

public class SettersAndGetters {

	public static void main(String[] args) {
		User user = new User();

		user.setuname("loshan");
		user.setupwd("reddy");

          System.out.println("USER DETAILS");
		  System.out.println("-----------------------");
		  System.out.println("User name  :"+user.getuname());
		  System.out.println("User password  :"+user.getupwd());
		  
		  System.out.println("===***********========");
		 

	}

}
