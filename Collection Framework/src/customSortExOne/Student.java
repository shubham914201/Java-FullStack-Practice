package customSortExOne;

public class Student extends Person{
         Integer rollno;
         Double marks;
		public Student(String name, Integer age, Integer rollno, Double marks) {
			super(name, age);
			this.rollno = rollno;
			this.marks = marks;
		}
         
     public String toString() {
    	 return "name: "+name+" age: "+age+" rollno: "+rollno+" marks:"+marks;
     }
}
