package in.sp.beans;

public class Address {
       private int houseNo;
       private String city;
       private int pincode;
	public void setHouseNo(int houseNo) {
	
		this.houseNo = houseNo;
	}
	public void setCity(String city) {
		
		this.city = city;
	}
	public void setPincode(int pincode) {
		
		this.pincode = pincode;
	}
       
    public String toString() {
    	return "houseNo: "+houseNo+"City: "+city+" PinCode: "+pincode;
    }
}
