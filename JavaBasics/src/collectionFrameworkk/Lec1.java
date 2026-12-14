package collectionFrameworkk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public class Lec1 {
public static void main(String[] args) {
  /*List<Integer> list=new ArrayList();
	list.add(1);
	list.add(2);
	list.add(3);
	list.add(4);
	list.add(5);
	System.out.println(list);
	list.add(1,50);
	System.out.println(list);
	
	List<Integer> newlist=new ArrayList();
	newlist.add(150);
	newlist.add(160);
	list.addAll(newlist);
	System.out.println(list);
	System.out.println(list.get(1));*/
	
	List<Integer> list=new ArrayList();
	list.add(10);
	list.add(20);
	list.add(30);
	list.add(40);
	list.add(50);
	list.add(60);
	list.add(70);
	list.add(80);
	System.out.println(list);
  /*list.remove(1);
	System.out.println(list);
	list.remove(Integer.valueOf(30));
	System.out.println(list);
	list.clear();
	System.out.println(list);*/
	
  /*list.set(2,1000);
	System.out.println(list);
	System.out.println(list.contains(100));*/
	
	for(int i=0;i<list.size();i++) {
		System.out.println("the ele is: "+list.get(i));
	}
	
	for(Integer ele:list) {  // by foreach loop
		System.out.println("foreach ele is: "+ele);
	}
	
	Iterator<Integer> it=list.iterator();
	while(it.hasNext()) {
		System.out.println("iterator "+it.next());
	}
}
}
