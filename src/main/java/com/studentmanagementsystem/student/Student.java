package com.studentmanagementsystem.student;

public class Student {
	private int sid;        
    private String sname;   
    private int sage;       
    private String sclass; 
    private double smark;
	
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public int getSage() {
		return sage;
	}
	public void setSage(int sage) {
		this.sage = sage;
	}
	public String getSclass() {
		return sclass;
	}
	public void setSclass(String sclass) {
		this.sclass = sclass;
	}
	public double getSmark() {
		return smark;
	}
	public void setSmark(double smark) {
		this.smark = smark;
	}
	public Student(int sid, String sname, int sage, String sclass, double smark) {

		this.sname = sname;
		this.sage = sage;
		this.sclass = sclass;
		this.smark = smark;
	}
	public Student() {
		
	}
    
    
}
