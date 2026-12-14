package com.rc.herarchicalinhrexample1;

public class Developer {
     String projName;
     double sal;
     
     public Developer( String projName,double sal) {
    	 this.projName=projName;
    	 this.sal=sal;
     }
    

	public String toString() {
    	 return ""+this.projName+""+this.sal;
     }
     @Override
     public boolean equals(Object o) {
    	 
    	 
    	 
    	 if(o instanceof Developer) {
    		 Developer d=(Developer)o;
    	 return this.projName.equals(d.projName);
    	 }
    	 return false;
     }
     
     public static void accessObj(Developer d) {
    	 System.out.println("projName: "+d.projName+" sal: "+d.sal);
     }
   
}
