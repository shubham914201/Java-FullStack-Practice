package com.rc.wrapper;

public class WrapperEx4 {
public static void main(String[] args) {
	Student x=new Student();
	x.id=1;
	
	fun(x);
	System.out.println(x.id);
}

public static void fun(Student a) {
	a.id=2;
	/*
	Student x=new Student();
	x.id=2;
	System.out.println(x.id);
	
	*/
}
}

class Student{
	 int id;
}
