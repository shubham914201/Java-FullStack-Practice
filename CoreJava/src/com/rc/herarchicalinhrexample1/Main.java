package com.rc.herarchicalinhrexample1;

public class Main {
     public static void main(String[] args) { 
 	      
    	 Developer.accessObj(new Developer("webApp", 100000.0));
    	 Developer.accessObj(new Developer("webApp1", 150000.0));
    	 
    	 FrontendDeveloper fd1 =
    		        new FrontendDeveloper(
    		                "webtech1",
    		                100000.0,
    		                "html, css, javascript"
    		        );

    		FrontendDeveloper fd2 =
    		        new FrontendDeveloper(
    		                "webtech2",
    		                100000.0,
    		                "html, css, javascript, react"
    		        );


    		Backenddeveloper bd1 =
    		        new Backenddeveloper(
    		                "webtech3",
    		                200000.0,
    		                "java, jdbc, springboot"
    		        );

    		Backenddeveloper bd2 =
    		        new Backenddeveloper(
    		                "webtech4",
    		                200000.0,
    		                "java, jdbc, springboot, spring security"
    		        );
    	 FrontendDeveloper.accessObj(fd1);
    	 Backenddeveloper.accessObj(bd1);
    	 FrontendDeveloper.accessObj(fd2);
    	 Backenddeveloper.accessObj(bd2);
    	 
    	 System.out.println(bd1.equals(bd2));
    	 
 		
	}
}
