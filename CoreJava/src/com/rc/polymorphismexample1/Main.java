package com.rc.polymorphismexample1;

public class Main {
    public static void main(String[] args) {
		Employee e;
		e=new Developer();
	    e.work();
		e=new TestEngineer();
		e.work();
		e=new AutomationEngineer();
	    e.work();
	}
}
