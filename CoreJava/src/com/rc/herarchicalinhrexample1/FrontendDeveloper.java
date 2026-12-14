package com.rc.herarchicalinhrexample1;

public class FrontendDeveloper extends Developer {
	    String fronttech;
	    
	    public FrontendDeveloper(String projName,double sal,String fronttech) {
	    	super(projName,sal);
	    	this.fronttech=fronttech;
	    }
	

		public String toString() {
	      	 return ""+fronttech+""+this.projName+""+this.sal;
	       }
	       @Override
	       public boolean equals(Object o) {
	      	 
	    	   
	      	 
	      	 if(o instanceof FrontendDeveloper) {
	      		FrontendDeveloper fd=(FrontendDeveloper)o;
	      	 return this.projName.equals(fd.projName) &&this.fronttech.equals(fd.fronttech)&& this.sal==fd.sal;
	      	 }
	      	 return false;
	       }
       public void techStack() {
    	   
    	   System.out.println("frontend technologies");
       }
       
       public static void accessObj(FrontendDeveloper fd) {
      	 System.out.println("frontendtech:"+fd.fronttech+"projName: "+fd.projName+" sal: "+fd.sal);
       }
       
}
