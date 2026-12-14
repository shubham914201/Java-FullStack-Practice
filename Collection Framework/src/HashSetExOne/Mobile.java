package HashSetExOne;

public class Mobile {
       String brand; 
       String color;
       Double price;
	public Mobile(String brand, String color, Double price) {
		super();
		this.brand = brand;
		this.color = color;
		this.price = price;
	}
       
	   public boolean equals(Object o) {
		   if(o instanceof Mobile) {
			    Mobile m=(Mobile)o;
			    
			    return this.brand.equals(m.brand);
		   }
		   
		   return false;
	   }
	   
	   public int hashCode() {
		   return 100;
	   }
       public String toString() {
    	   return this.brand+" "+this.color+" "+this.price;
       }
}
