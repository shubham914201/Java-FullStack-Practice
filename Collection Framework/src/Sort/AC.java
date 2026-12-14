package Sort;

public class AC implements Comparable<AC>{
      String brand;
      String temp;
      Double rating;
	public AC(String brand, String temp, Double rating) {
		super();
		this.brand = brand;
		this.temp = temp;
		this.rating = rating;
	}
      
      public String toString() {
    	  return this.brand+" "+this.temp+" "+this.rating;
      }
      
      public int compareTo(AC ac) {
    	  return this.rating.compareTo(ac.rating);
      }
      
}
