package HashSetExTwo;

import java.util.HashSet;
import java.util.Iterator;

public class Main {
      public static void main(String[] args) {
		HashSet<Student> hs=new HashSet<Student>();
		        hs.add(new Student(101,"gullu", 9087659807l));
		        hs.add(new Student(102,"abhi", 9087659808l));
		        hs.add(new Student(101,"gullu", 9087659807l));
		        hs.add(new Student(102,"abhi", 9087659808l));
		        hs.add(new Student(103,"ravi", 9062823490l));
		        hs.add(new Student(103,"ravi", 9062823490l));
		        
		        Iterator<Student> itr=hs.iterator();
		        
		        while(itr.hasNext()) {
		        	System.out.println(itr.next());
		        }
		        
	}
}
