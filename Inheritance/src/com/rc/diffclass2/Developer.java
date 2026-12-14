package com.rc.diffclass2;

public class Developer extends Employee{
     String skill;
     
     Developer(int age, String name,int id, double sal,String skill){
    	 super(age,name,id,sal);
    	 this.skill=skill;
     }
}
