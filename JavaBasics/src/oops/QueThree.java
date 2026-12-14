package oops;
class cellPhone1{
	public void callFriend() {
		System.out.println("calling friend ....");
	}
	public void vibrate() {
		System.out.println("vibrating....");
	}
}
public class QueThree {
public static void main(String[] args) {
	cellPhone1 asus=new cellPhone1();
	asus.callFriend();
	asus.vibrate();
}
}
