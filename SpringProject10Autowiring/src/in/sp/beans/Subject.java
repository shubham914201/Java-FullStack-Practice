package in.sp.beans;

import java.util.ArrayList;
import java.util.List;

public class Subject {
       List<String> subjects; 
       
       public List<String> getSubjects() {
    	   return subjects;
       }
       
       public void setSubjects(List<String> subjects) {
    	   this.subjects=subjects;
       }
       
       public String toString() {
    	   return subjects.toString();
       }
}
