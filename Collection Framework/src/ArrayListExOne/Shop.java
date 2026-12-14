package ArrayListExOne;

public class Shop {
     Integer id;
     String name;
     String products;
	public Shop(Integer id, String name, String products) {
		super();
		this.id = id;
		this.name = name;
		this.products = products;
	}
     

	public String toString() {
    	 return this.id+" "+this.name+" "+this.products;
     }
}
