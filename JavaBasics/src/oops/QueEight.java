package oops;
class MyEmployee{
	private int Id;
	private String name;
	public int getId() {
		return Id;
	}
	public void setId(int Id) {
		this.Id=Id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
}
public class QueEight {
public static void main(String[] args) {
	MyEmployee shub=new MyEmployee(); 
//	shub.Id=25;
//	shub.name="shubham";
	shub.setId(10);
	System.out.println(shub.getId());
	shub.setName("shubham");
	System.out.println(shub.getName());
  }
}
