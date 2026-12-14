package Sort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class Main {
	
	public static void main(String[] args) {
     ArrayList<Employee> a1= new ArrayList<>();
     
            a1.add(new Employee(101, "Ram", 5000.0));
            a1.add(new Employee(102, "Shankar", 5000.0));
            a1.add(new Employee(103, "Ritesh", 5000.0));
            a1.add(new Employee(104, "Suresh", 5000.0));
            
            Collections.sort(a1);
            Iterator<Employee> employees=a1.iterator();
            
            while(employees.hasNext()) {
            	System.out.println(employees.next());
            }
}
}