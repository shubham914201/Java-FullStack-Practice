package oops;
class TommyViCity{
	public void hit() {
		System.out.println("Hitting the enemy");
	}
	public void run() {
		System.out.println("running from enemy");
	}
	public void fire() {
		System.out.println("firing on the enemy");
	}
}
public class QueSix {
public static void main(String[] args) {
	TommyViCity tvc=new TommyViCity();
	tvc.hit();
	tvc.run();
	tvc.fire();
}
}
