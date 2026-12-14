package HashSetExThree;

public class RedBus extends BookingApp{
          String busType;

		public RedBus(Integer noOfSeats, Integer bookingNo, String busType) {
			super(noOfSeats, bookingNo);
			this.busType = busType;
		}
          
          public String toString() {
        	  return this.noOfSeats+" "+this.bookingNo+" "+this.busType;
          }
}
