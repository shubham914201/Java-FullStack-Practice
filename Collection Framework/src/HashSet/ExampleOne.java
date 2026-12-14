package HashSet;

import java.util.HashSet;

public class ExampleOne {
    public static void main(String[] args) {
		HashSet<Integer> hs=new HashSet<Integer>();
		
		hs.add(10);
		hs.add(15);
		hs.add(70);
		hs.add(null);
		hs.add(16);
		hs.add(35);
		hs.add(42);
		hs.add(15);
		hs.add(20);
		System.out.println(hs);
	}
}
