package oops;
class Employee{
     int empId;
     int salary;
     String name;
     public void details() {
    	 System.out.println(empId);
    	 System.out.println(name);
//    	 System.out.println();
     }
	public int getSalary() {
		
		return salary;
	}
}
public class QueOne {
public static void main(String[] args) {
	Employee shubham =new Employee();
	Employee chandu =new Employee();
	
	shubham.empId=12;
	shubham.salary=1000;
	shubham.name="shubham";
	chandu.empId=20;
	chandu.salary=2000;
	chandu.name="chandu";
	int sal=shubham.getSalary();
	shubham.details();
	System.out.println(sal);
	chandu.details();
	
}
}
