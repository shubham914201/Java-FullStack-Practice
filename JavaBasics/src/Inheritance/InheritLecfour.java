package Inheritance;
class Phone{
	public void showTime() {
		System.out.println("time is 8am");
	}
	public void on() {
		System.out.println("Turning on phone");
	}
}
class SmartPhone extends Phone{
	public void music() {
		System.out.println("play music...");
	}
	public void on() {
		System.out.println("Turning on smarphone");
	}
}
public class InheritLecfour {
public static void main(String[] args) {
	Phone obj=new SmartPhone();
//	obj.music();
}
}
