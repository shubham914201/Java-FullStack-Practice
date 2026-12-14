package HerirechicalInherExample;

public class Watch extends Product{
       String type;
       String time;
	public Watch(Integer pid, String brand, String type, String time) {
		super(pid, brand);
		this.type = type;
		this.time = time;
	}
       
       public void displayTime() {
    	   System.out.println("current time is "+this.time);
       }
       
       public String toString() {
     	  return this.pid+" "+this.brand+" "+this.type+" "+this.time;
       }
}
