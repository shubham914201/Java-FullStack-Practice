package ArrayList;

import java.util.ArrayList;

public class Program3 {
    public static void main(String[] args) {
		ArrayList a1=new ArrayList();
		
		a1.add("tata");
		a1.add("honda");
		a1.add("Benz");
		a1.add("Audi");
		
		ArrayList a2=new ArrayList();
		
		a2.add("Honda");
		a2.add("bmw");
//		a2.addAll(a1);
		
		System.out.println(a1.contains("tata"));
		System.out.println(a1.containsAll(a2));
		System.out.println(a2.containsAll(a1));
	}
}
