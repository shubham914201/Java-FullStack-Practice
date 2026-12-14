package Interface;
interface Bicycle{
	void applyBrake(int dec);
	void speedUp(int inc);
}
class AvonCycle implements Bicycle{
	int speed=7;
	public void applyBrake(int dec) {
		speed=speed-dec;
		System.out.println(speed);
	}
	public void speedUp(int inc) {
		speed=speed+inc;
		System.out.println(speed);
	}
}
public class LecOne {
public static void main(String[] args) {
	AvonCycle avon=new AvonCycle();
	avon.applyBrake(4);
	avon.speedUp(4);
}
}
