package collectionFrameworkk;
import java.util.Iterator;
import java.util.Vector;

public class Vector_Lec {
public static void main(String[] args) {
	Vector<String> v=new Vector<>();
	
	v.add("Shubham Kumar");
	v.add("Chandu Kumar");
	v.add("Gulshan Kumar");
	
//	System.out.println(v);
	
	Iterator<String> it=v.iterator();
	
	while(it.hasNext()) {
		System.out.print(it.next()+" ");
	}
}
}
