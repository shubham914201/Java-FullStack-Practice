package com.rc.annotationconfigbased4;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class College implements Department{
       Department department;
       
       public College(@Qualifier("JS")Department department) {
    	   this.department=department;
       }
       public void addimission() {
    	   System.out.println("take admission ");
       }
       
       public void inrolCources() {
       	System.out.println("inrol in cs");
       }
   	   public void payFee() {
   		System.out.println("fee is 200000 lacs");
   	   }
}
