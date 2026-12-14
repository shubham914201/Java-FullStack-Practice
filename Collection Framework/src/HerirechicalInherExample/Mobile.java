package HerirechicalInherExample;

public class Mobile extends Product{
      Integer ram;
      Integer stg;
	public Mobile(Integer pid, String brand,Integer ram, Integer stg) {
		super(pid, brand);
		this.ram = ram;
		this.stg = stg;
	}
      
     public void call() {
    	 System.out.println("calling with mobile of ram : "+this.ram);
     }
     
     public String toString() {
   	  return this.pid+" "+this.brand+" "+this.ram+" "+this.stg;
     }
}
