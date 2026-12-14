package ArrayListAssgnQue;

public class Product {
       int pid;
       String pname;
       int qnty;
	public Product(int pid, String pname, int qnty) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.qnty = qnty;
	}
	
	public String toString() {
		return this.pid+" "+pname+" "+qnty;
	}
       
       
}
