package oops;
class Employee1{
	int salary;
	String name;
	public int getSalary() {
		return salary;
	}
	public String getName() {
		return name;
	}
	public void setName(String n) {
		name=n;
	}
}
public class QueTwo {
public static void main(String[] args) {
	Employee1 shub=new Employee1();
	Employee1 gullu=new Employee1();
	shub.salary=1400;
	System.out.println(shub.getSalary());
	shub.setName("shubham kumar");
	System.out.println(shub.getName());
}
}
