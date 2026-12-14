package ArrayListAssgnQue;

public class Tablet extends Product{
	int screensize;
	public Tablet(int pid, String pname, int qnty, int screensize) {
		super(pid, pname, qnty);
		this.screensize = screensize;
	}
}
