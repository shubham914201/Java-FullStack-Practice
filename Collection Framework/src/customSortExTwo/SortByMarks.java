package customSortExTwo;

import java.util.Comparator;

public class SortByMarks implements Comparator<Student>{
	public int compare(Student s1, Student s2) {
   	 return s1.marks.compareTo(s2.marks);
    }
}
