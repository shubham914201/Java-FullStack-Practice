package oops;
class MyMainEmployee{
	private int id;
	private String name;
	
	public MyMainEmployee(){
		id=10;
		name="Shubham Kumar";
	}
	public MyMainEmployee(String name){
		id=1;
		this.name=name;
	}
	public MyMainEmployee(int id,String name){
		this.id=id;
		this.name=name;
	}
	public int getId() {
		return id;
	}
//	public void setId(int id) {
//		this.id = id;
//	}
	public String getName() {
		return name;
	}
//	public void setName(String name) {
//		this.name = name;
//	}
	
}
public class constructors {
public static void main(String[] args) {
	MyMainEmployee shub=new MyMainEmployee(30,"Gullu");
	System.out.println(shub.getId());
    System.out.println(shub.getName());
}
}
