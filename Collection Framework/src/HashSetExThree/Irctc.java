package HashSetExThree;

public class Irctc extends BookingApp {
	String coachType;

	public Irctc(Integer noOfSeats, Integer bookingNo, String coachType) {
		super( noOfSeats,  bookingNo);
		this.coachType = coachType;
	}

	public String toString() {
		return this.noOfSeats+" "+this.bookingNo+" "+this.coachType;
	}
}
