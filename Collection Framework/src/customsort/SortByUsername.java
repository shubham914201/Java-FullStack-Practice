package customsort;

import java.util.Comparator;

public class SortByUsername implements Comparator<Instagram>{
	
	public int compare(Instagram i1, Instagram i2) {
		return i1.username.compareTo(i2.username);
	}
}
