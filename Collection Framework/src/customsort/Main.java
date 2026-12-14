package customsort;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
      public static void main(String[] args) {
		ArrayList<Instagram> list=new ArrayList<>();
		
		list.add(new Instagram("gullu",12,12));
		list.add(new Instagram("abhi",10,10));
		list.add(new Instagram("akhil",5,5));
		
//		SortByUsername sort1 =new SortByUsername();
//		Collections.sort(list,sort1);
//		SortByFollower sort2 =new SortByFollower();
//		Collections.sort(list,sort2);
		
		SortByFollowing sort3 =new SortByFollowing();
		Collections.sort(list,sort3);
		
		for(Instagram i:list) {
			System.out.println(i);
		}
	}
}
