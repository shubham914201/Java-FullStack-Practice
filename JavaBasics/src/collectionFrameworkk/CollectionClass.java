package collectionFrameworkk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class CollectionClass {
public static void main(String[] args) {
	List<Student>lst=new ArrayList<>();
	
	lst.add(new Student("Anuj",2));
	lst.add(new Student("Ramesh",4));
	lst.add(new Student("Shivam",3));
	lst.add(new Student("Rohit",1));
	
	Student s1=new Student("Anuj",2);
	Student s2=new Student("Rohit",3);
	
//	System.out.println(s1.compareTo(s2));
	
	System.out.println(lst);
	Collections.sort(lst);
	
	System.out.println(lst);
	
	
	
	
	
//	LinkedList<Integer> lst=new LinkedList<>();
//	            lst.add(10);
//	            lst.add(24);
//	            lst.add(30);
//	            lst.add(54);
//	            lst.add(4);
//	            lst.add(10);
//	            lst.add(10);
//	            
//	            System.out.println("min :"+Collections.min(lst));
//	            System.out.println("max :"+Collections.max(lst));
//	            System.out.println("freq :"+Collections.frequency(lst,10));
//	            
//	       Collections.sort(lst,Comparator.reverseOrder());
//	       System.out.println(lst);
//	       
//	       Collections.sort(lst);
}
}
