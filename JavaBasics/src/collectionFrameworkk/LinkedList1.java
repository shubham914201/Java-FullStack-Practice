package collectionFrameworkk;
import java.util.*;
public class LinkedList1 {
public static void main(String[] args) {
	LinkedList<String> ll=new LinkedList();
	ll.add("Gulshan");
	ll.add("Chandu");
	ll.add("Shubham Kumar");
	System.out.println(ll);
	
	Iterator<String> it=ll.iterator();
	while(it.hasNext()) {
		System.out.println(it.next());
	}
}
}
