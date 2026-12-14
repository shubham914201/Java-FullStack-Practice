package customsort;

import java.util.Comparator;

public class SortByFollower implements Comparator<Instagram>{
       
	public int compare(Instagram i1, Instagram i2) {
		return Integer.compare(i1.followers, i2.followers);
	}
}
