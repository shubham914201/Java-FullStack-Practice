package customsort;

import java.util.Comparator;

public class SortByFollowing implements Comparator<Instagram>{

	public int compare(Instagram i1, Instagram i2) {
	//	return i1.following.compareTo(i2.following);
	 return Integer.compare(i1.following, i2.following);
	}
}
