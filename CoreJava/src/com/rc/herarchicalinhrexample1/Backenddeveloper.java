package com.rc.herarchicalinhrexample1;

public class Backenddeveloper extends Developer{
	String backendtech;
	public Backenddeveloper(String projName,double sal,String backendtech) {
		super(projName,sal);
		this.backendtech= backendtech;
	}
	public void techStack() {
 	   System.out.println("backend technologies");
    }
	
	public String toString() {
   	 return ""+backendtech+""+this.projName+""+this.sal;
    }
    @Override
    public boolean equals(Object o) {
   	 
    
   	 if(o instanceof Backenddeveloper) {
   		Backenddeveloper bd=(Backenddeveloper)o;
      	 
	      	 return this.projName.equals(bd.projName) &&this.backendtech.equals(bd.backendtech)&& this.sal==bd.sal;
	      	 }
   	 return false;
    }
    public static void accessObj(Backenddeveloper bd) {
     	 System.out.println("backtendtech:"+bd.backendtech+"projName: "+bd.projName+" sal: "+bd.sal);
      }

}
