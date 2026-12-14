package customSortExTwo;

public class Student {
       Integer id;
       String name;
       Double marks;
	public Student(Integer id, String name, Double marks) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	}

	public String toString() {
    	   return "id: "+this.id+" name: "+this.name+" marks: "+this.marks;
       }
}
