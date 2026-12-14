package oops;
class Sphere{
	int r;
	public Sphere(int r) {
		this.r=r;
	}
	public int getRadius() {
		return r;
	}
}
public class practSetQueFive {
public static void main(String[] args) {
	Sphere sph=new Sphere(8);
	System.out.println(sph.getRadius());
}
}
