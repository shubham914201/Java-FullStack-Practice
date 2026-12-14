package com.rc.annotationconfigbased2;

import org.springframework.stereotype.Component;

@Component
public class Truck {
      Speaker speaker;
      public Truck( Speaker speaker) {
    	  this.speaker=speaker;
      }
      
      public void started() {
    	  System.out.println("truck started");
    	  speaker.listenMusic();
      }
}
