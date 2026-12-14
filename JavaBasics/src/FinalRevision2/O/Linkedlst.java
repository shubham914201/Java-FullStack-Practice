package FinalRevision2.O;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
public class Linkedlst {
public static void main(String[] args) {
	LinkedList<String> lst=new LinkedList<>(); // this a mordern java syntax in java 7 // <> this called diamond operator 
	
//	List<String> lst1=new LinkedList<>();   Alternate method  -- using list interface
	
	lst.add("Shubham Kumar");
	lst.add("Chandu Kumar");
	lst.add("Gulshan Kumar");
//	System.out.println(lst); 
	
/*	for(String  ele:lst) {
		System.out.print(ele+" ");
	}*/
	
	Iterator<String> it=lst.iterator();
	
	while(it.hasNext()) {
		System.out.print(it.next()+" ");
	}
}
}
