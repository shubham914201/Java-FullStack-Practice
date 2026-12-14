package customSortExOne;

import java.util.Comparator;

public class MyComparator implements Comparator<Person>{
        
	public int compare(Person p1, Person p2) {
		if(p1 instanceof Student && p2 instanceof Employee) {
			Student s1=(Student)p1;
			Employee e1=(Employee)p2;
			return s1.marks.compareTo(e1.salary);
		}
		return 0;
	}
}
