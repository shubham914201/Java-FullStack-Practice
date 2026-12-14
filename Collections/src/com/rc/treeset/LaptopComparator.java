package com.rc.treeset;

import java.util.Comparator;

public class LaptopComparator implements Comparator<Student>{
	 @Override
	    public int compare(Laptop l, Laptop l2) {
	        return Integer.compare(l.sno, l2.sno);
	    }
}

