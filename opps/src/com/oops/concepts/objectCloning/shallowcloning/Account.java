package com.oops.concepts.objectCloning.shallowcloning;

public class Account {
	private String accno;
	private String accholdername;
	private String acctype;
	private String accbal;
	public Account(String accno, String accholdername, String acctype, String accbal) {
		
		this.accno = accno;
		this.accholdername = accholdername;
		this.acctype = acctype;
		this.accbal = accbal;
	}
	public String getAccno() {
		return accno;
	}
	public String getAccholdername() {
		return accholdername;
	}
	public String getAcctype() {
		return acctype;
	}
	public String getAccbal() {
		return accbal;
	}
	
	

}
