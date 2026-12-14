package com.rc.treeset;

public class Student implements Comparable<Student>{
	String sname;
    int sid;
    String sadd;
    public Student(String sname, int sid, String sadd) {
		super();
		this.sname = sname;
		this.sid = sid;
		this.sadd = sadd;
	}
	
    @Override
    public int compareTo(Student s) {
    	return this.sid-s.sid;
    }
	@Override
	public String toString() {
		return "Student [sname=" + sname + ", sid=" + sid + ", sadd=" + sadd + "]";
	}
	
}
