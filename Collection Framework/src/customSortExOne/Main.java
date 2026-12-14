package customSortExOne;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main{
	    public static void main(String[] args) {
			ArrayList<Person> list= new ArrayList<Person>();
			
			list.add(new Employee("gullu", 24, 01, 50000.0));
			list.add(new Employee("abhi", 22, 02, 30000.0));
			list.add(new Student("abc", 22, 23, 75.0));
			list.add(new Student("xyz", 21, 29, 70.0));
			
			MyComparator cm=new MyComparator();
		
			Collections.sort(list,cm);
			
			for(Person p:list) {
				System.out.println(p);
			}
		}
}
