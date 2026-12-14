package collectionFrameworkk;

import java.util.LinkedHashSet;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

/*In set duplicate elements are not allowed.Becoz here the concept of hashing is used.Each element has a unique 'Has' value.
 * Like for 32 -- 'Has' value may be like asuiio
 * Order is not maintained*/
public class LearnSet {
public static void main(String[] args) {
	
	Set<Integer> set=new HashSet<>();    /*In hasset order is not maintained.  T.C -  O(1)*/
//	Set<Integer> set=new LinkedHashSet<>();  /*In Linkedset order is maintained.  T.C -  O(1)*/
//	Set<Integer> set=new TreeSet<>();       /*In Treeset , elements are in sorted order  T.C -  O(log(n))*/
	set.add(32);
	set.add(2);
	set.add(54);
	set.add(21);
	set.add(65);
	
	
	System.out.println(set);
	set.remove(54);
	System.out.println(set);
	System.out.println(set.contains(65));
	System.out.println(set.isEmpty());
	System.out.println(set.size());
	set.clear();
	System.out.println(set);
	
	
/*	Set<Student> StudentSet=new HashSet<>();
	StudentSet.add(new Student("Anuj",1));
	StudentSet.add(new Student("Ramesh",2));
	StudentSet.add(new Student("Shivam",3));
	StudentSet.add(new Student("Rohit",2));
	StudentSet.add(new Student("Anuj",2));
	
	
	Student s1=new Student("Anuj",2);
	Student s2=new Student("Shivam",2);
	System.out.println(s1.equals(s2));
//	System.out.println(s1==s2);*/
	
//	System.out.println(StudentSet);
}
}
