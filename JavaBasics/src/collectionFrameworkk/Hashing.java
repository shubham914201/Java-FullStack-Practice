package collectionFrameworkk;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
public class Hashing {
public static void main(String[] args) {
//	HashMap<String,Integer> map=new HashMap<>();
//	
//	//insert
//	map.put("India",120);
//	map.put("US",30);
//	map.put("China",150);
//	
//	System.out.println(map);
//	//update
//	map.put("China", 180);
//	System.out.println(map);
//	
//	//search
//	if(map.containsKey("China")) {
//		System.out.println("key is present in the map");
//	}else {
//		System.out.println("key is not present in the map");
//	}
//	
//	//print value using map.get()
//	System.out.println(map.get("China"));
//	System.out.println(map.get("Indonesia"));
//	
//	for(Map.Entry<String,Integer> e : map.entrySet()) {
////		System.out.println(e);
//		System.out.println(e.getKey());
//		System.out.println(e.getValue());
//	}
//	
//	Set<String> keys=map.keySet();
//	for(String key:keys) {
//		System.out.print(key+" "+map.get(key));
//		System.out.println();
//	}
//	
//	map.remove("China");
//	System.out.println(map);
//	
	Map<String,Integer> map=new TreeMap<>();
	
	map.put("One",1);
	map.put("Two",2);
	map.put("Three",3);
	map.put("Four",4);
	map.put("Five",5);
//	map.put("Two",2);
	System.out.println(map);
	
	System.out.println(map.containsValue(3));
	System.out.println(map.isEmpty());
}
}
