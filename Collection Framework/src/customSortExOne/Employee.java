package customSortExOne;

public class Employee extends Person{
	 Integer id;
     Double salary;
     public Employee(String name, Integer age, Integer id, Double salary) {
		super(name, age);
		this.id = id;
		this.salary = salary;
	}
	
	public String toString() {
    	 return "name: "+name+" age: "+age+" id: "+id+" salary: "+salary;
     }
}
