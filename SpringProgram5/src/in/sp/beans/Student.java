package in.sp.beans;

public class Student {
        private int rollno;
        private String name;
        private Address address;
		public void setRollNo(int rollno) {
		
			this.rollno = rollno;
		}
		public void setName(String name) {
			
			this.name = name;
		}
		public void setAddress(Address address) {
			
			this.address = address;
		}
        
        public void displayDetails() {
        	System.out.println("rollno: "+rollno);
        	System.out.println("name: "+name);
        	System.out.println("address: "+address);
        	
        }
		
}
