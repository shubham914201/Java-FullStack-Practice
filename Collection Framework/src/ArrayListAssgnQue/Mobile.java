package ArrayListAssgnQue;

public class Mobile extends Product{
        String color;
        String brand;
		public Mobile(int pid, String pname, int qnty, String color, String brand) {
			super(pid, pname, qnty);
			this.color = color;
			this.brand = brand;
		}
        
		public String toString() {
			return this.pid+" "+pname+" "+qnty;
		}
        
}
