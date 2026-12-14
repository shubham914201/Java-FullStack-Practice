package oops;
class Cylinder1{
	private int r;
	private int h;
	public Cylinder1(int r,int h){
		this.r=r;
		this.h=h;
	}
	public int getRadius() {
		return r;
	}
	public int getHeight() {
		return h;
	}
	
}
public class PractSetQueThree {
public static void main(String[] args) {
       Cylinder1 cy=new Cylinder1(4,10);
         System.out.println(cy.getRadius());
         System.out.println(cy.getHeight());
}
}
