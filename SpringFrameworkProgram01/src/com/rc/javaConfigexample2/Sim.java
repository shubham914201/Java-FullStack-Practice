package com.rc.javaConfigexample2;

import org.springframework.stereotype.Component;

@Component
public class Sim {
	private long simno;
     public Sim(long simno) {
		this.simno = simno;
	}
     
     
	@Override
	public String toString() {
		return "Sim [simno=" + simno + "]";
	}

	
     
     
}
