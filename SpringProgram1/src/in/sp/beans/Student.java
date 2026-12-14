package in.sp.beans;

public class Student {
      private String name;
      private int rollNo;
      private String email;
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public void display() {
		System.out.println("name: "+name+" rollNo:"+rollNo+" email:"+email);
	}
      
}
