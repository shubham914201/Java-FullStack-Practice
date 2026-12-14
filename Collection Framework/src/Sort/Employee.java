package Sort;

public class Employee implements Comparable<Employee>{
      Integer id;
      String name;
      Double sal;
	public Employee(Integer id, String name, Double sal) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
	}
   
	public String toString() {
		return this.id+" "+this.name+" "+this.sal;
	}
	
	@Override
	public int compareTo(Employee e) {
		return this.id.compareTo(e.id);
	}
}
