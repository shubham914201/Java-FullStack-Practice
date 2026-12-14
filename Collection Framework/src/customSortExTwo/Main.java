package customSortExTwo;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
      public static void main(String[] args) {
		ArrayList<Student> list=new ArrayList<Student>();
		
		list.add(new Student(101," shuhani", 92.0));
		list.add(new Student(103,"gulgulli",85.0));
		list.add(new Student(102,"anushka", 90.0));
		
		SortById sort=new SortById();
		Collections.sort(list,sort);
		
//		SortByName sort=new SortByName();
//		Collections.sort(list,sort);
		
//		SortByMarks sort =new SortByMarks();
//		Collections.sort(list, sort);
//		
		for(Student s:list) {
			System.out.println(s);
		}
	}
}
