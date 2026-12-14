package com.rc.slc1;

import org.springframework.stereotype.Component;

@Component
public class Engine {
	
	  
      public Engine() {
    	  System.out.println("Engine object is created");
      }
      @PostConstruct
      public void init() {
    	  System.out.println("Engine bean is initialised");
      }
      
      public void startEngine() {
    	  System.out.println("engine started,....");
      }
      
      @PreDestroy
      public void destroy() {
    	  System.out.println("Engine object will destroy soon,....");
      }
}
