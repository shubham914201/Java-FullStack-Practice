package com.rc.annotationconfigbased3;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Hospital {
	
	
   private Doctor doctor;

   
   public Hospital(@Qualifier("cardiologist")Doctor doctor) {
	   this.doctor=doctor;
   }
   
   public Doctor getDoctor() {
	   return this.doctor;
   }
}
