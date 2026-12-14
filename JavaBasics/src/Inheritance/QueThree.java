package Inheritance;
class A2
{
   A2(int x)
   {
   	System.out.println("para  Constructor "+x);
   }
  
}
class B2 extends A2
{
	
    B2(int x,int y)
    {
    	super(x);
    	System.out.println("child  Constructor "+y);
    }
}
public class QueThree {
	public static void main(String arg[])
	{
	   
	   //B ob=new B(); error becuase B class parameter constructor
	   B2 obj=new B2(10,20);
	}
}
