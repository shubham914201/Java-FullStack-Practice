package HashSetExTwo;

public class Student {
       Integer id;
       String name;
       Long mobile;
	public Student(Integer id, String name, Long mobile) {
		super();
		this.id = id;
		this.name = name;
		this.mobile = mobile;
	}
	
	   @Override
       public boolean equals(Object o) {
    	   if(o instanceof Student) {
    	   Student s=(Student)o;
    	      return this.id.equals(s.id) && this.name.equals(s.name);
    	   }
    	   return false;
       }
       @Override
       public int hashCode() {
    	   return 100;
       }
       public String toString() {
    	   return this.id+" "+this.name+" "+this.mobile;
       }
}
