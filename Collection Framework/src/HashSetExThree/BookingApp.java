package HashSetExThree;

import java.awt.print.Book;

import HashSetExTwo.Student;

public class BookingApp {
      Integer noOfSeats;
      Integer bookingNo;
	public BookingApp(Integer noOfSeats, Integer bookingNo) {
		super();
		this.noOfSeats = noOfSeats;
		this.bookingNo = bookingNo;
	}
      
	 @Override
     public boolean equals(Object o) {
  	       if(o instanceof BookingApp) {
  	    	   BookingApp b=(BookingApp)o;
  	      return this.bookingNo.equals(b.bookingNo);
  	   }
  	   return false;
     }
     @Override
     public int hashCode() {
  	   return 100;
     }
     
      public String toString() {
    	  return this.noOfSeats+" "+this.bookingNo;
      }
}
