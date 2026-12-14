package in.sp.beans;

public class Address {
        private String city;
        private int houseno;
        private int pincode;
        
        public void setCity(String city) {
        	this.city=city;
        }
        
        public void setHouseNo(int houseno) {
        	this.houseno=houseno;
        }
        
        public void setPinCode(int pincode) {
        	this.pincode=pincode;
        }
        
        public String toString() {
        	return "city: "+city+" houseno: "+houseno+" pincode: "+pincode;
        }

		
}
