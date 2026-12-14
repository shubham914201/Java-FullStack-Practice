package FinalRevision2.O;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public class Arrlist {
public static void main(String[] args) {
	ArrayList<Integer> list=new ArrayList<>();
	
//	List<Integer> list1=new ArrayList<>();   Aternate methpd -- using list interface
	list.add(1);
	list.add(2);
	list.add(3);
	list.add(4);
	list.add(5);
	
/*	System.out.println(list);
	
	for(Integer ele:list) {
		System.out.print(ele+" ");
	}*/
	
	Iterator<Integer> it=list.iterator();
	
	while(it.hasNext()) {
		System.out.print(it.next()+" ");
	}
}
}
