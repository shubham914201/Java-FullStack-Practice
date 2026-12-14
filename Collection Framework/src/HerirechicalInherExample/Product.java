package HerirechicalInherExample;

public class Product implements Comparable<Product>{
      Integer pid;
      String brand;
	public Product(Integer pid, String brand) {
		super();
		this.pid = pid;
		this.brand = brand;
	}
      
	public void buyProduct() {
		System.out.println("buying product w pid: "+this.pid );
	}
	public int compareTo(Product p) {
		return this.pid.compareTo(p.pid);
	}
      public String toString() {
    	  return this.pid+" "+this.brand;
      }
}
