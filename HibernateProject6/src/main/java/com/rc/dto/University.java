package com.rc.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity

public class University {
	@Id
	private int uid;
    private String name;
    private double fees;
}
